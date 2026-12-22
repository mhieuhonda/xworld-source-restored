package yd;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Bundle;
import android.os.Environment;
import android.os.Looper;
import android.os.Process;
import android.os.StatFs;
import android.os.storage.StorageManager;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.app.d0;
import androidx.core.view.n0;
import com.bumptech.glide.Registry;
import com.facebook.internal.AnalyticsEvents;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.net.URLEncoder;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import net.mikaelzero.mojito.view.sketch.core.Sketch;
import net.mikaelzero.mojito.view.sketch.core.decode.ImageType;
import net.mikaelzero.mojito.view.sketch.core.decode.h;
import net.mikaelzero.mojito.view.sketch.core.decode.j;
import org.slf4j.Marker;
import xd.p;

/* JADX INFO: loaded from: classes7.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float[] f47929a = new float[9];

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f47930a;

        static {
            int[] iArr = new int[Bitmap.Config.values().length];
            f47930a = iArr;
            try {
                iArr[Bitmap.Config.ALPHA_8.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f47930a[Bitmap.Config.RGB_565.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f47930a[Bitmap.Config.ARGB_4444.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f47930a[Bitmap.Config.ARGB_8888.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static int a() {
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        int[] iArr = new int[2];
        EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1);
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        EGL14.eglChooseConfig(eGLDisplayEglGetDisplay, new int[]{12351, 12430, 12329, 0, 12352, 4, 12339, 1, 12344}, 0, eGLConfigArr, 0, 1, new int[1], 0);
        EGLConfig eGLConfig = eGLConfigArr[0];
        EGLSurface eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplayEglGetDisplay, eGLConfig, new int[]{12375, 64, 12374, 64, 12344}, 0);
        EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(eGLDisplayEglGetDisplay, eGLConfig, EGL14.EGL_NO_CONTEXT, new int[]{12440, 2, 12344}, 0);
        EGL14.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurfaceEglCreatePbufferSurface, eGLSurfaceEglCreatePbufferSurface, eGLContextEglCreateContext);
        int[] iArr2 = new int[1];
        GLES20.glGetIntegerv(3379, iArr2, 0);
        EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
        EGL14.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
        EGL14.eglDestroySurface(eGLDisplayEglGetDisplay, eGLSurfaceEglCreatePbufferSurface);
        EGL14.eglDestroyContext(eGLDisplayEglGetDisplay, eGLContextEglCreateContext);
        EGL14.eglTerminate(eGLDisplayEglGetDisplay);
        return iArr2[0];
    }

    @NonNull
    public static String appendProcessName(@NonNull Context context, @NonNull String str) {
        String simpleProcessName = getSimpleProcessName(context);
        if (simpleProcessName != null) {
            try {
                return str + URLEncoder.encode(simpleProcessName, "UTF-8");
            } catch (UnsupportedEncodingException e10) {
                e10.printStackTrace();
            }
        }
        return str;
    }

    @NonNull
    public static Bitmap.CompressFormat bitmapConfigToCompressFormat(Bitmap.Config config) {
        return config == Bitmap.Config.RGB_565 ? Bitmap.CompressFormat.JPEG : Bitmap.CompressFormat.PNG;
    }

    public static String blockListToString(List<be.a> list) {
        if (list == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("[");
        for (be.a aVar : list) {
            if (sb2.length() > 1) {
                sb2.append(",");
            }
            sb2.append("\"");
            sb2.append(aVar.drawRect.left);
            sb2.append(",");
            sb2.append(aVar.drawRect.top);
            sb2.append(",");
            sb2.append(aVar.drawRect.right);
            sb2.append(",");
            sb2.append(aVar.drawRect.bottom);
            sb2.append("\"");
        }
        sb2.append("]");
        return sb2.toString();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:18|(1:20)(1:21)|22|(1:(1:27))(5:28|(0)(1:66)|32|69|68)|33|(3:(1:36)|37|(3:61|39|65))|57|40|67|(2:62|42)(4:43|32|69|68)) */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0124, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0125, code lost:
    
        r0.printStackTrace();
        r10 = r10 + 1;
        r0 = new net.mikaelzero.mojito.view.sketch.core.util.UnableCreateFileException(r0.getClass().getSimpleName() + ": " + r0.getMessage());
     */
    @androidx.annotation.NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.io.File buildCacheDir(@androidx.annotation.NonNull android.content.Context r14, @androidx.annotation.NonNull java.lang.String r15, boolean r16, long r17, boolean r19, boolean r20, int r21) throws net.mikaelzero.mojito.view.sketch.core.util.UnableCreateDirException, net.mikaelzero.mojito.view.sketch.core.util.NoSpaceException, net.mikaelzero.mojito.view.sketch.core.util.UnableCreateFileException {
        /*
            Method dump skipped, instruction units count: 376
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: yd.f.buildCacheDir(android.content.Context, java.lang.String, boolean, long, boolean, boolean, int):java.io.File");
    }

    public static int calculateSamplingSize(int i10, int i11) {
        return (int) Math.ceil(i10 / i11);
    }

    public static int calculateSamplingSizeForRegion(int i10, int i11) {
        return (int) Math.floor(i10 / i11);
    }

    public static boolean checkSuffix(String str, @NonNull String str2) {
        int iLastIndexOf;
        if (str != null && (iLastIndexOf = str.lastIndexOf(v8.a.JWT_DELIMITER)) > -1) {
            return str2.equalsIgnoreCase(str.substring(iLastIndexOf));
        }
        return false;
    }

    public static boolean cleanDir(File file) {
        File[] fileArrListFiles;
        boolean zDelete = true;
        if (file != null && file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    zDelete &= cleanDir(file2);
                }
                zDelete &= file2.delete();
            }
        }
        return zDelete;
    }

    public static void close(Closeable closeable) {
        if (closeable == null) {
            return;
        }
        if (closeable instanceof OutputStream) {
            try {
                ((OutputStream) closeable).flush();
            } catch (IOException e10) {
                e10.printStackTrace();
            }
        }
        try {
            closeable.close();
        } catch (IOException e11) {
            e11.printStackTrace();
        }
    }

    public static int computeByteCount(int i10, int i11, Bitmap.Config config) {
        return i10 * i11 * getBytesPerPixel(config);
    }

    @NonNull
    public static String createFileUriDiskCacheKey(@NonNull String str, @NonNull String str2) {
        File file = new File(str2);
        if (!file.exists()) {
            return str;
        }
        return str + v8.a.JWT_DELIMITER + file.lastModified();
    }

    public static boolean deleteFile(File file) {
        if (file == null || !file.exists()) {
            return true;
        }
        if (file.isDirectory()) {
            cleanDir(file);
        }
        return file.delete();
    }

    public static int dp2px(@NonNull Context context, int i10) {
        return (int) (((double) (i10 * context.getResources().getDisplayMetrics().density)) + 0.5d);
    }

    public static Bitmap drawableToBitmap(Drawable drawable, boolean z10, od.a aVar) {
        if (drawable == null || drawable.getIntrinsicWidth() <= 0 || drawable.getIntrinsicHeight() <= 0) {
            return null;
        }
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        Bitmap.Config config = z10 ? Bitmap.Config.ARGB_4444 : Bitmap.Config.ARGB_8888;
        Bitmap orMake = aVar != null ? aVar.getOrMake(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), config) : Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), config);
        drawable.draw(new Canvas(orMake));
        return orMake;
    }

    public static net.mikaelzero.mojito.view.sketch.core.request.f findDisplayRequest(nd.f fVar) {
        if (fVar == null) {
            return null;
        }
        Drawable drawable = fVar.getDrawable();
        if (drawable instanceof net.mikaelzero.mojito.view.sketch.core.drawable.g) {
            return ((net.mikaelzero.mojito.view.sketch.core.drawable.g) drawable).getRequest();
        }
        return null;
    }

    public static nd.c findInitializer(@NonNull Context context) {
        String next;
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            Bundle bundle = applicationInfo.metaData;
            if (bundle != null) {
                Iterator<String> it = bundle.keySet().iterator();
                while (it.hasNext()) {
                    next = it.next();
                    if (Sketch.META_DATA_KEY_INITIALIZER.equals(applicationInfo.metaData.get(next))) {
                        break;
                    }
                }
                next = null;
            } else {
                next = null;
            }
            if (TextUtils.isEmpty(next)) {
                return null;
            }
            try {
                Class<?> cls = Class.forName(next);
                if (!nd.c.class.isAssignableFrom(cls)) {
                    nd.e.e("findInitializer", next + " must be implements Initializer");
                    return null;
                }
                try {
                    d0.a(cls.newInstance());
                    return null;
                } catch (IllegalAccessException e10) {
                    e10.printStackTrace();
                    return null;
                } catch (InstantiationException e11) {
                    e11.printStackTrace();
                    return null;
                }
            } catch (ClassNotFoundException e12) {
                e12.printStackTrace();
                return null;
            }
        } catch (PackageManager.NameNotFoundException e13) {
            e13.printStackTrace();
            return null;
        }
    }

    public static float formatFloat(float f10, int i10) {
        return new BigDecimal(f10).setScale(i10, 4).floatValue();
    }

    public static boolean formatSupportBitmapRegionDecoder(ImageType imageType) {
        return imageType == ImageType.JPEG || imageType == ImageType.PNG || imageType == ImageType.WEBP;
    }

    public static String generatorTempFileName(@NonNull qd.d dVar, @NonNull String str) {
        String str2;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        try {
            h.decodeBitmap(dVar, options);
        } catch (Throwable th2) {
            th2.printStackTrace();
            options = null;
        }
        String strMd5 = e.md5(str);
        return (options == null || (str2 = options.outMimeType) == null || !str2.startsWith("image/")) ? strMd5 : String.format("%s.%s", strMd5, options.outMimeType.replace("image/", ""));
    }

    public static String[] getAllAvailableSdcardPath(@NonNull Context context) {
        try {
            Method method = StorageManager.class.getMethod("getVolumePaths", null);
            StorageManager storageManager = (StorageManager) context.getSystemService("storage");
            try {
                String[] strArr = (String[]) method.invoke(storageManager, null);
                if (strArr == null || strArr.length == 0) {
                    return null;
                }
                LinkedList linkedList = new LinkedList();
                Collections.addAll(linkedList, strArr);
                Iterator it = linkedList.iterator();
                Method method2 = null;
                while (it.hasNext()) {
                    String str = (String) it.next();
                    if (method2 == null) {
                        try {
                            method2 = StorageManager.class.getMethod("getVolumeState", String.class);
                        } catch (NoSuchMethodException e10) {
                            e10.printStackTrace();
                            return null;
                        }
                    }
                    try {
                        String str2 = (String) method2.invoke(storageManager, str);
                        if (!"mounted".equals(str2) && !"mounted_ro".equals(str2)) {
                            it.remove();
                        }
                    } catch (Exception e11) {
                        e11.printStackTrace();
                        it.remove();
                    }
                }
                return (String[]) linkedList.toArray(new String[0]);
            } catch (IllegalAccessException e12) {
                e12.printStackTrace();
                return null;
            } catch (InvocationTargetException e13) {
                e13.printStackTrace();
                return null;
            }
        } catch (NoSuchMethodException unused) {
            nd.e.e("getAllAvailableSdcardPath", "not found StorageManager.getVolumePaths() method");
            if ("mounted".equals(Environment.getExternalStorageState())) {
                return new String[]{Environment.getExternalStorageDirectory().getPath()};
            }
            return null;
        }
    }

    public static File getAppCacheDir(@NonNull Context context) {
        File externalCacheDir = "mounted".equals(Environment.getExternalStorageState()) ? context.getExternalCacheDir() : null;
        return externalCacheDir == null ? context.getCacheDir() : externalCacheDir;
    }

    public static long getAvailableBytes(@NonNull File file) {
        if (!file.exists() && !file.mkdirs()) {
            return 0L;
        }
        try {
            return new StatFs(file.getPath()).getAvailableBytes();
        } catch (IllegalArgumentException e10) {
            e10.printStackTrace();
            return 0L;
        }
    }

    public static int getByteCount(Bitmap bitmap) {
        if (bitmap == null || bitmap.isRecycled()) {
            return 0;
        }
        return bitmap.getAllocationByteCount();
    }

    public static int getBytesPerPixel(Bitmap.Config config) {
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        int i10 = a.f47930a[config.ordinal()];
        int i11 = 1;
        if (i10 != 1) {
            i11 = 2;
            if (i10 != 2 && i10 != 3) {
                return 4;
            }
        }
        return i11;
    }

    @NonNull
    public static File getDefaultSketchCacheDir(@NonNull Context context, @NonNull String str, boolean z10) {
        File appCacheDir = getAppCacheDir(context);
        if (z10) {
            str = appendProcessName(context, str);
        }
        return new File(appCacheDir, str);
    }

    public static Drawable getLastDrawable(Drawable drawable) {
        if (drawable == null) {
            return null;
        }
        if (!(drawable instanceof LayerDrawable)) {
            return drawable;
        }
        LayerDrawable layerDrawable = (LayerDrawable) drawable;
        int numberOfLayers = layerDrawable.getNumberOfLayers();
        if (numberOfLayers <= 0) {
            return null;
        }
        return getLastDrawable(layerDrawable.getDrawable(numberOfLayers - 1));
    }

    public static int getMatrixRotateDegrees(@NonNull Matrix matrix) {
        float[] fArr = f47929a;
        synchronized (fArr) {
            try {
                matrix.getValues(fArr);
                int iRound = (int) Math.round(Math.atan2(fArr[1], fArr[0]) * 57.29577951308232d);
                if (iRound < 0) {
                    return Math.abs(iRound);
                }
                if (iRound <= 0) {
                    return 0;
                }
                return 360 - iRound;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static float getMatrixScale(@NonNull Matrix matrix) {
        float fSqrt;
        float[] fArr = f47929a;
        synchronized (fArr) {
            matrix.getValues(fArr);
            fSqrt = (float) Math.sqrt(((float) Math.pow(fArr[0], 2.0d)) + ((float) Math.pow(fArr[3], 2.0d)));
        }
        return fSqrt;
    }

    public static void getMatrixTranslation(@NonNull Matrix matrix, @NonNull PointF pointF) {
        float[] fArr = f47929a;
        synchronized (fArr) {
            matrix.getValues(fArr);
            pointF.x = fArr[2];
            pointF.y = fArr[5];
        }
    }

    public static float getMatrixValue(@NonNull Matrix matrix, int i10) {
        float f10;
        float[] fArr = f47929a;
        synchronized (fArr) {
            matrix.getValues(fArr);
            f10 = fArr[i10];
        }
        return f10;
    }

    public static int getOpenGLMaxTextureSize() {
        int iA;
        try {
            iA = a();
        } catch (Exception e10) {
            e10.printStackTrace();
            iA = 0;
        }
        if (iA == 0) {
            return 4096;
        }
        return iA;
    }

    @NonNull
    public static String getOpenGLVersion(@NonNull Context context) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        return activityManager != null ? activityManager.getDeviceConfigurationInfo().getGlEsVersion() : "";
    }

    public static int getPointerIndex(int i10) {
        return (i10 & n0.ACTION_POINTER_INDEX_MASK) >> 8;
    }

    public static String getProcessName(Context context) {
        int iMyPid = Process.myPid();
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager != null ? activityManager.getRunningAppProcesses() : null;
        if (runningAppProcesses == null) {
            return null;
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.pid == iMyPid) {
                return runningAppProcessInfo.processName;
            }
        }
        return null;
    }

    public static String getSimpleProcessName(@NonNull Context context) {
        String packageName;
        int iLastIndexOf;
        String processName = getProcessName(context);
        if (processName == null || (iLastIndexOf = processName.lastIndexOf((packageName = context.getPackageName()))) == -1) {
            return null;
        }
        return processName.substring(iLastIndexOf + packageName.length());
    }

    public static long getTotalBytes(@NonNull File file) {
        if (!file.exists() && !file.mkdirs()) {
            return 0L;
        }
        try {
            return new StatFs(file.getPath()).getTotalBytes();
        } catch (IllegalArgumentException e10) {
            e10.printStackTrace();
            return 0L;
        }
    }

    @NonNull
    public static String getTrimLevelName(int i10) {
        return i10 != 5 ? i10 != 10 ? i10 != 15 ? i10 != 20 ? i10 != 40 ? i10 != 60 ? i10 != 80 ? "UNKNOWN" : "COMPLETE" : "MODERATE" : "BACKGROUND" : "UI_HIDDEN" : "RUNNING_CRITICAL" : "RUNNING_LOW" : "RUNNING_MODERATE";
    }

    public static boolean invokeIn(StackTraceElement[] stackTraceElementArr, @NonNull Class<?> cls, @NonNull String str) {
        if (stackTraceElementArr != null && stackTraceElementArr.length != 0) {
            String name = cls.getName();
            for (StackTraceElement stackTraceElement : stackTraceElementArr) {
                String className = stackTraceElement.getClassName();
                String methodName = stackTraceElement.getMethodName();
                if (name.equals(className) && str.equals(methodName)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean isCross(@NonNull Rect rect, @NonNull Rect rect2) {
        return rect.left < rect2.right && rect2.left < rect.right && rect.top < rect2.bottom && rect2.top < rect.bottom;
    }

    public static boolean isDisabledARGB4444() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [android.graphics.drawable.Drawable] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v6, types: [android.graphics.drawable.Drawable] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    public static boolean isGifImage(Drawable drawable) {
        if (drawable != 0) {
            while (drawable instanceof LayerDrawable) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                drawable = layerDrawable.getNumberOfLayers() > 0 ? layerDrawable.getDrawable(layerDrawable.getNumberOfLayers() - 1) : 0;
            }
            if ((drawable instanceof net.mikaelzero.mojito.view.sketch.core.drawable.c) && ImageType.GIF.getMimeType().equals(((net.mikaelzero.mojito.view.sketch.core.drawable.c) drawable).getMimeType())) {
                return true;
            }
        }
        return false;
    }

    public static boolean isMainProcess(@NonNull Context context) {
        return context.getPackageName().equalsIgnoreCase(getProcessName(context));
    }

    public static boolean isMainThread() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    @NonNull
    public static String makeImageInfo(String str, int i10, int i11, String str2, int i12, Bitmap bitmap, long j10, String str3) {
        if (bitmap == null) {
            return AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN;
        }
        if (TextUtils.isEmpty(str)) {
            str = Registry.BUCKET_BITMAP;
        }
        return String.format(Locale.US, "%s(image=%dx%d,%s,%s, bitmap=%dx%d,%s,%d,%s%s)", str, Integer.valueOf(i10), Integer.valueOf(i11), str2, j.toName(i12), Integer.valueOf(bitmap.getWidth()), Integer.valueOf(bitmap.getHeight()), bitmap.getConfig() != null ? bitmap.getConfig().name() : null, Long.valueOf(j10), Integer.toHexString(bitmap.hashCode()), str3 != null ? String.format(", key=%s", str3) : "");
    }

    @NonNull
    public static String makeRequestKey(@NonNull String str, @NonNull p pVar, @NonNull String str2) {
        if (pVar.isConvertShortUriForKey()) {
            str = e.md5(str);
        }
        if (TextUtils.isEmpty(str2)) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder(str);
        if (str.lastIndexOf("?") == -1) {
            sb2.append('?');
        } else {
            sb2.append('&');
        }
        sb2.append("options");
        sb2.append("=");
        sb2.append(str2);
        return sb2.toString();
    }

    public static boolean matchMimeType(@NonNull String str, String str2) {
        String[] strArrSplit = str.split("/");
        if (str2 == null) {
            str2 = "";
        }
        String[] strArrSplit2 = str2.split("/");
        if (strArrSplit.length <= 0 || strArrSplit.length != strArrSplit2.length) {
            return false;
        }
        boolean z10 = true;
        for (int i10 = 0; i10 < strArrSplit.length; i10++) {
            String strTrim = strArrSplit[i10].trim();
            z10 = Marker.ANY_MARKER.equals(strTrim) || strTrim.toLowerCase().equals(strArrSplit2[i10].trim().toLowerCase());
            if (!z10) {
                return z10;
            }
        }
        return z10;
    }

    public static void postOnAnimation(@NonNull View view, @NonNull Runnable runnable) {
        view.postOnAnimation(runnable);
    }

    public static Bitmap readApkIcon(@NonNull Context context, @NonNull String str, boolean z10, @NonNull String str2, @NonNull od.a aVar) {
        Drawable applicationIcon;
        PackageManager packageManager = context.getPackageManager();
        PackageInfo packageArchiveInfo = packageManager.getPackageArchiveInfo(str, 1);
        if (packageArchiveInfo == null) {
            nd.e.w(str2, "get packageInfo is null. %s", str);
            return null;
        }
        ApplicationInfo applicationInfo = packageArchiveInfo.applicationInfo;
        applicationInfo.sourceDir = str;
        applicationInfo.publicSourceDir = str;
        try {
            applicationIcon = packageManager.getApplicationIcon(applicationInfo);
        } catch (Resources.NotFoundException e10) {
            e10.printStackTrace();
            applicationIcon = null;
        }
        if (applicationIcon != null) {
            return drawableToBitmap(applicationIcon, z10, aVar);
        }
        nd.e.w(str2, "app icon is null. %s", str);
        return null;
    }

    public static void reverseRotateRect(@NonNull Rect rect, int i10, @NonNull ae.h hVar) {
        if (i10 % 90 != 0) {
            return;
        }
        if (i10 == 90) {
            int i11 = rect.bottom;
            rect.bottom = rect.left;
            rect.left = rect.top;
            rect.top = rect.right;
            rect.right = i11;
            rect.top = hVar.getHeight() - rect.top;
            rect.bottom = hVar.getHeight() - rect.bottom;
            return;
        }
        if (i10 != 180) {
            if (i10 == 270) {
                int i12 = rect.bottom;
                rect.bottom = rect.right;
                rect.right = rect.top;
                rect.top = rect.left;
                rect.left = i12;
                rect.left = hVar.getWidth() - rect.left;
                rect.right = hVar.getWidth() - rect.right;
                return;
            }
            return;
        }
        int i13 = rect.right;
        rect.right = rect.left;
        rect.left = i13;
        int i14 = rect.bottom;
        rect.bottom = rect.top;
        rect.top = i14;
        rect.top = hVar.getHeight() - rect.top;
        rect.bottom = hVar.getHeight() - rect.bottom;
        rect.left = hVar.getWidth() - rect.left;
        rect.right = hVar.getWidth() - rect.right;
    }

    public static void rotatePoint(@NonNull PointF pointF, int i10, @NonNull ae.h hVar) {
        if (i10 % 90 != 0) {
            return;
        }
        if (i10 == 90) {
            float height = hVar.getHeight() - pointF.y;
            float f10 = pointF.x;
            pointF.x = height;
            pointF.y = f10;
            return;
        }
        if (i10 == 180) {
            float width = hVar.getWidth() - pointF.x;
            float height2 = hVar.getHeight() - pointF.y;
            pointF.x = width;
            pointF.y = height2;
            return;
        }
        if (i10 == 270) {
            float f11 = pointF.y;
            float width2 = hVar.getWidth() - pointF.x;
            pointF.x = f11;
            pointF.y = width2;
        }
    }

    public static boolean testCreateFile(@NonNull File file) throws Exception {
        File parentFile = file;
        while (true) {
            if (parentFile == null) {
                break;
            }
            if (parentFile.exists()) {
                File file2 = new File(parentFile, "create_test.temp");
                if (file2.exists() && !file2.delete()) {
                    throw new Exception("Delete old test file failed: " + file2.getPath());
                }
                file2.createNewFile();
                if (file2.exists()) {
                    if (file2.delete()) {
                        return true;
                    }
                    throw new Exception("Delete test file failed: " + file2.getPath());
                }
            } else {
                parentFile = file.getParentFile();
            }
        }
        return false;
    }

    public static String toHexString(Object obj) {
        if (obj == null) {
            return null;
        }
        return Integer.toHexString(obj.hashCode());
    }

    @NonNull
    public static String viewLayoutFormatted(int i10) {
        return i10 >= 0 ? String.valueOf(i10) : i10 == -1 ? "MATCH_PARENT" : i10 == -2 ? "WRAP_CONTENT" : AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN;
    }

    public static void close(AssetFileDescriptor assetFileDescriptor) {
        if (assetFileDescriptor == null) {
            return;
        }
        try {
            assetFileDescriptor.close();
        } catch (IOException e10) {
            e10.printStackTrace();
        }
    }
}
