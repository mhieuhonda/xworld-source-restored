package com.sharp.photopicker.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.LruCache;
import android.widget.ImageView;
import io.DiskLruCache;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.Semaphore;

/* JADX INFO: loaded from: classes3.dex */
public class ImageLoader {
    public static final int DEFAULT_COMPRESS_QUALITY = 100;
    private static final int THREAD_POOL_SIZE = 10;
    private static ImageLoader mInstance;
    private Context mContext;
    private Handler mHandler;
    private LruCache<String, Bitmap> mMemoryCache;
    private volatile Semaphore mPoolSemaphore;
    private Thread mPoolThread;
    private Handler mPoolThreadHander;
    private LinkedList<BitmapLoadTask> mTaskQueue;
    private int mWidth;
    private static final Executor BITMAP_LOAD_EXECUTOR = Executors.newFixedThreadPool(10);
    private static final Executor BITMAP_CACHE_EXECUTOR = Executors.newFixedThreadPool(10);
    public static final Bitmap.CompressFormat DEFAULT_COMPRESS_FORMAT = Bitmap.CompressFormat.PNG;
    DiskLruCache mDiskLruCache = null;
    private volatile Semaphore mSemaphore = new Semaphore(0);

    public class BitmapLoadTask extends AsyncTask<Integer, Object, Bitmap> {
        private final WeakReference<ImageView> containerReference;
        private final String path;

        public BitmapLoadTask(String str, ImageView imageView) {
            if (imageView == null || str == null) {
                throw new IllegalArgumentException("args may not be null");
            }
            this.path = str;
            this.containerReference = new WeakReference<>(imageView);
        }

        @Override // android.os.AsyncTask
        public void onCancelled(Bitmap bitmap) {
        }

        @Override // android.os.AsyncTask
        public Bitmap doInBackground(Integer... numArr) throws Throwable {
            Bitmap bitmapTryLoadFromDiskCache = ImageLoader.this.tryLoadFromDiskCache(this.path);
            if (bitmapTryLoadFromDiskCache == null) {
                Bitmap bitmapDecodeSampledBitmapFromFile = ImageLoader.this.decodeSampledBitmapFromFile(this.path, numArr[0].intValue(), numArr[1].intValue());
                if (bitmapDecodeSampledBitmapFromFile != null) {
                    try {
                        Bitmap bitmapModifyOrientation = OtherUtils.modifyOrientation(bitmapDecodeSampledBitmapFromFile, this.path);
                        if (bitmapModifyOrientation != null) {
                            bitmapDecodeSampledBitmapFromFile = bitmapModifyOrientation;
                        }
                    } catch (IOException unused) {
                    }
                }
                bitmapTryLoadFromDiskCache = bitmapDecodeSampledBitmapFromFile;
                ImageLoader.BITMAP_CACHE_EXECUTOR.execute(ImageLoader.this.new DiskCacheThread(this.path, bitmapTryLoadFromDiskCache));
            }
            ImageLoader.this.mPoolSemaphore.release();
            ImageLoader.this.addBitmapToMemoryCache(this.path, bitmapTryLoadFromDiskCache);
            return ImageLoader.this.getBitmapFromMemoryCache(this.path);
        }

        @Override // android.os.AsyncTask
        public void onPostExecute(Bitmap bitmap) {
            ImageHolder imageHolder = new ImageHolder();
            imageHolder.bitmap = bitmap;
            imageHolder.imageView = this.containerReference.get();
            imageHolder.path = this.path;
            Message messageObtain = Message.obtain();
            messageObtain.obj = imageHolder;
            ImageLoader.this.mHandler.sendMessage(messageObtain);
        }
    }

    public class DiskCacheThread extends Thread {
        Bitmap bitmap;
        String path;

        public DiskCacheThread(String str, Bitmap bitmap) {
            this.path = str;
            this.bitmap = bitmap;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            OutputStream outputStreamNewOutputStream;
            if (ImageLoader.this.mDiskLruCache == null) {
                return;
            }
            try {
                DiskLruCache.Editor editorEdit = ImageLoader.this.mDiskLruCache.edit(OtherUtils.hashKeyForDisk(this.path));
                if (editorEdit != null) {
                    outputStreamNewOutputStream = editorEdit.newOutputStream(0);
                    if (ImageLoader.this.cacheBitmap2Disk(this.bitmap, outputStreamNewOutputStream)) {
                        editorEdit.commit();
                    } else {
                        editorEdit.abort();
                    }
                } else {
                    outputStreamNewOutputStream = null;
                }
                ImageLoader.this.mDiskLruCache.flush();
                if (outputStreamNewOutputStream != null) {
                    outputStreamNewOutputStream.close();
                }
            } catch (IOException e10) {
                e10.printStackTrace();
            }
        }
    }

    public class ImageHolder {
        Bitmap bitmap;
        ImageView imageView;
        String path;

        private ImageHolder() {
        }
    }

    private ImageLoader(Context context) {
        this.mContext = context;
        init();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addBitmapToMemoryCache(String str, Bitmap bitmap) {
        if (TextUtils.isEmpty(str) || bitmap == null) {
            return;
        }
        this.mMemoryCache.put(str, bitmap);
    }

    private synchronized void addTask(BitmapLoadTask bitmapLoadTask) {
        try {
            if (this.mPoolThreadHander == null) {
                this.mSemaphore.acquire();
            }
        } catch (InterruptedException unused) {
        }
        this.mTaskQueue.add(bitmapLoadTask);
        this.mPoolThreadHander.sendEmptyMessage(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean cacheBitmap2Disk(Bitmap bitmap, OutputStream outputStream) {
        if (bitmap == null) {
            return false;
        }
        bitmap.compress(DEFAULT_COMPRESS_FORMAT, 100, outputStream);
        return true;
    }

    private int calculateInSampleSize(BitmapFactory.Options options, int i10, int i11) {
        int i12 = options.outWidth;
        int i13 = options.outHeight;
        if (i12 > i10 || i13 > i11) {
            return Math.max(Math.round((i12 * 1.0f) / i10), Math.round((i13 * 1.0f) / i11));
        }
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Bitmap decodeSampledBitmapFromFile(String str, int i10, int i11) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(str, options);
        options.inSampleSize = calculateInSampleSize(options, i10, i11);
        options.inJustDecodeBounds = false;
        return BitmapFactory.decodeFile(str, options);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Bitmap getBitmapFromMemoryCache(String str) {
        return this.mMemoryCache.get(str);
    }

    public static synchronized ImageLoader getInstance(Context context) {
        try {
            if (mInstance == null) {
                mInstance = new ImageLoader(context);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return mInstance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized BitmapLoadTask getTask() {
        if (this.mTaskQueue.isEmpty()) {
            return null;
        }
        return this.mTaskQueue.removeLast();
    }

    private void init() {
        initMemoryCache();
        initDiskCache();
        this.mHandler = new Handler() { // from class: com.sharp.photopicker.utils.ImageLoader.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                ImageHolder imageHolder = (ImageHolder) message.obj;
                String str = imageHolder.path;
                ImageView imageView = imageHolder.imageView;
                Bitmap bitmap = imageHolder.bitmap;
                if (imageView == null || bitmap == null || TextUtils.isEmpty(str) || !str.equals(imageView.getTag().toString())) {
                    return;
                }
                imageView.setImageBitmap(bitmap);
            }
        };
        Thread thread = new Thread() { // from class: com.sharp.photopicker.utils.ImageLoader.2
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                Looper.prepare();
                ImageLoader.this.mPoolThreadHander = new Handler() { // from class: com.sharp.photopicker.utils.ImageLoader.2.1
                    @Override // android.os.Handler
                    public void handleMessage(Message message) {
                        try {
                            ImageLoader.this.mPoolSemaphore.acquire();
                        } catch (InterruptedException unused) {
                        }
                        BitmapLoadTask task = ImageLoader.this.getTask();
                        if (task != null) {
                            task.executeOnExecutor(ImageLoader.BITMAP_LOAD_EXECUTOR, Integer.valueOf(ImageLoader.this.mWidth), Integer.valueOf(ImageLoader.this.mWidth));
                        }
                    }
                };
                ImageLoader.this.mSemaphore.release();
                Looper.loop();
            }
        };
        this.mPoolThread = thread;
        thread.start();
        this.mTaskQueue = new LinkedList<>();
        this.mPoolSemaphore = new Semaphore(10);
    }

    private void initDiskCache() {
        try {
            File diskCacheDir = OtherUtils.getDiskCacheDir(this.mContext, "images");
            if (diskCacheDir == null) {
                return;
            }
            if (!diskCacheDir.exists()) {
                diskCacheDir.mkdirs();
            }
            this.mDiskLruCache = DiskLruCache.open(diskCacheDir, OtherUtils.getAppVersion(this.mContext), 1, 15728640L);
        } catch (IOException e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Bitmap tryLoadFromDiskCache(String str) throws Throwable {
        if (this.mDiskLruCache == null) {
            return null;
        }
        try {
            DiskLruCache.Snapshot snapshot = this.mDiskLruCache.get(OtherUtils.hashKeyForDisk(str));
            if (snapshot != null) {
                return BitmapFactory.decodeStream(snapshot.getInputStream(0));
            }
            return null;
        } catch (IOException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public void clearMemoryCache() {
        LruCache<String, Bitmap> lruCache = this.mMemoryCache;
        if (lruCache != null) {
            lruCache.evictAll();
        }
    }

    public void destroy() {
        clearMemoryCache();
        this.mTaskQueue.clear();
    }

    public void display(String str, ImageView imageView, int i10, int i11) {
        if (TextUtils.isEmpty(str) || imageView == null) {
            throw new IllegalArgumentException("args may not be null");
        }
        this.mWidth = i10;
        imageView.setTag(str);
        Bitmap bitmapFromMemoryCache = getBitmapFromMemoryCache(str);
        if (bitmapFromMemoryCache == null) {
            addTask(new BitmapLoadTask(str, imageView));
        } else {
            imageView.setImageBitmap(bitmapFromMemoryCache);
        }
    }

    public void initMemoryCache() {
        if (this.mMemoryCache != null) {
            try {
                clearMemoryCache();
            } catch (Throwable unused) {
            }
        }
        this.mMemoryCache = new LruCache<String, Bitmap>(((int) Runtime.getRuntime().maxMemory()) / 8) { // from class: com.sharp.photopicker.utils.ImageLoader.3
            @Override // android.util.LruCache
            public int sizeOf(String str, Bitmap bitmap) {
                if (bitmap == null) {
                    return 0;
                }
                return bitmap.getRowBytes() * bitmap.getHeight();
            }
        };
    }
}
