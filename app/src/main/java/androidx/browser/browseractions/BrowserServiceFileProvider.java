package androidx.browser.browseractions;

import android.content.ClipData;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.core.content.FileProvider;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class BrowserServiceFileProvider extends FileProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Object f1570a = new Object();

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ContentResolver f1571a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Uri f1572b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ androidx.concurrent.futures.b f1573c;

        public a(ContentResolver contentResolver, Uri uri, androidx.concurrent.futures.b bVar) {
            this.f1571a = contentResolver;
            this.f1572b = uri;
            this.f1573c = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = this.f1571a.openFileDescriptor(this.f1572b, "r");
                if (parcelFileDescriptorOpenFileDescriptor == null) {
                    this.f1573c.setException(new FileNotFoundException());
                    return;
                }
                Bitmap bitmapDecodeFileDescriptor = BitmapFactory.decodeFileDescriptor(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                parcelFileDescriptorOpenFileDescriptor.close();
                if (bitmapDecodeFileDescriptor == null) {
                    this.f1573c.setException(new IOException("File could not be decoded."));
                } else {
                    this.f1573c.set(bitmapDecodeFileDescriptor);
                }
            } catch (IOException e10) {
                this.f1573c.setException(e10);
            }
        }
    }

    public static class b extends AsyncTask {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final long f1574b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final long f1575c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final long f1576d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f1577a;

        static {
            TimeUnit timeUnit = TimeUnit.DAYS;
            f1574b = timeUnit.toMillis(7L);
            f1575c = timeUnit.toMillis(7L);
            f1576d = timeUnit.toMillis(1L);
        }

        public b(Context context) {
            this.f1577a = context.getApplicationContext();
        }

        public static boolean a(File file) {
            return file.getName().endsWith("..png");
        }

        public static boolean b(SharedPreferences sharedPreferences) {
            return System.currentTimeMillis() > sharedPreferences.getLong("last_cleanup_time", System.currentTimeMillis()) + f1575c;
        }

        @Override // android.os.AsyncTask
        public Void doInBackground(Void... voidArr) {
            SharedPreferences sharedPreferences = this.f1577a.getSharedPreferences(this.f1577a.getPackageName() + ".image_provider", 0);
            if (!b(sharedPreferences)) {
                return null;
            }
            synchronized (BrowserServiceFileProvider.f1570a) {
                try {
                    File file = new File(this.f1577a.getFilesDir(), "image_provider");
                    if (!file.exists()) {
                        return null;
                    }
                    File[] fileArrListFiles = file.listFiles();
                    long jCurrentTimeMillis = System.currentTimeMillis() - f1574b;
                    boolean z10 = true;
                    for (File file2 : fileArrListFiles) {
                        if (a(file2) && file2.lastModified() < jCurrentTimeMillis && !file2.delete()) {
                            Log.e("BrowserServiceFP", "Fail to delete image: " + file2.getAbsoluteFile());
                            z10 = false;
                        }
                    }
                    long jCurrentTimeMillis2 = z10 ? System.currentTimeMillis() : (System.currentTimeMillis() - f1575c) + f1576d;
                    SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                    editorEdit.putLong("last_cleanup_time", jCurrentTimeMillis2);
                    editorEdit.apply();
                    return null;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public static class c extends AsyncTask {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f1578a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f1579b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Bitmap f1580c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Uri f1581d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final androidx.concurrent.futures.b f1582e;

        public c(Context context, String str, Bitmap bitmap, Uri uri, androidx.concurrent.futures.b bVar) {
            this.f1578a = context.getApplicationContext();
            this.f1579b = str;
            this.f1580c = bitmap;
            this.f1581d = uri;
            this.f1582e = bVar;
        }

        public final void a(File file) {
            FileOutputStream fileOutputStreamStartWrite;
            androidx.core.util.a aVar = new androidx.core.util.a(file);
            try {
                fileOutputStreamStartWrite = aVar.startWrite();
            } catch (IOException e10) {
                e = e10;
                fileOutputStreamStartWrite = null;
            }
            try {
                this.f1580c.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStreamStartWrite);
                fileOutputStreamStartWrite.close();
                aVar.finishWrite(fileOutputStreamStartWrite);
                this.f1582e.set(this.f1581d);
            } catch (IOException e11) {
                e = e11;
                aVar.failWrite(fileOutputStreamStartWrite);
                this.f1582e.setException(e);
            }
        }

        public final void b() {
            File file = new File(this.f1578a.getFilesDir(), "image_provider");
            synchronized (BrowserServiceFileProvider.f1570a) {
                try {
                    if (!file.exists() && !file.mkdir()) {
                        this.f1582e.setException(new IOException("Could not create file directory."));
                        return;
                    }
                    File file2 = new File(file, this.f1579b + ".png");
                    if (file2.exists()) {
                        this.f1582e.set(this.f1581d);
                    } else {
                        a(file2);
                    }
                    file2.setLastModified(System.currentTimeMillis());
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // android.os.AsyncTask
        public Void doInBackground(String... strArr) {
            b();
            return null;
        }

        @Override // android.os.AsyncTask
        public void onPostExecute(Void r32) {
            new b(this.f1578a).executeOnExecutor(AsyncTask.SERIAL_EXECUTOR, new Void[0]);
        }
    }

    public static void grantReadPermission(@NonNull Intent intent, List<Uri> list, @NonNull Context context) {
        if (list == null || list.size() == 0) {
            return;
        }
        ContentResolver contentResolver = context.getContentResolver();
        intent.addFlags(1);
        ClipData clipDataNewUri = ClipData.newUri(contentResolver, "image_provider_uris", list.get(0));
        for (int i10 = 1; i10 < list.size(); i10++) {
            clipDataNewUri.addItem(new ClipData.Item(list.get(i10)));
        }
        intent.setClipData(clipDataNewUri);
    }

    public static Uri i(Context context, String str) {
        return new Uri.Builder().scheme(FirebaseAnalytics.Param.CONTENT).authority(context.getPackageName() + ".image_provider").path("image_provider_images/" + str + ".png").build();
    }

    @NonNull
    public static ListenableFuture<Bitmap> loadBitmap(@NonNull ContentResolver contentResolver, @NonNull Uri uri) {
        androidx.concurrent.futures.b bVarCreate = androidx.concurrent.futures.b.create();
        AsyncTask.THREAD_POOL_EXECUTOR.execute(new a(contentResolver, uri, bVarCreate));
        return bVarCreate;
    }

    @NonNull
    public static androidx.concurrent.futures.b saveBitmap(@NonNull Context context, @NonNull Bitmap bitmap, @NonNull String str, int i10) {
        String str2 = str + "_" + Integer.toString(i10);
        Uri uriI = i(context, str2);
        androidx.concurrent.futures.b bVarCreate = androidx.concurrent.futures.b.create();
        new c(context, str2, bitmap, uriI, bVarCreate).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new String[0]);
        return bVarCreate;
    }
}
