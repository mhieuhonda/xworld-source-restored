package od;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.text.TextUtils;
import net.mikaelzero.mojito.view.sketch.core.decode.ImageType;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* JADX INFO: loaded from: classes7.dex */
public class b {
    public static boolean freeBitmapToPool(Bitmap bitmap, a aVar) {
        if (bitmap == null || bitmap.isRecycled()) {
            return false;
        }
        boolean zPut = aVar.put(bitmap);
        if (zPut) {
            if (nd.e.isLoggable(IjkMediaPlayer.OnNativeInvokeListener.CTRL_DID_TCP_OPEN)) {
                StackTraceElement[] stackTrace = new Exception().getStackTrace();
                StackTraceElement stackTraceElement = stackTrace.length > 1 ? stackTrace[1] : stackTrace[0];
                nd.e.d("BitmapPoolUtils", "Put to bitmap pool. info:%dx%d,%s,%s - %s.%s:%d", Integer.valueOf(bitmap.getWidth()), Integer.valueOf(bitmap.getHeight()), bitmap.getConfig(), yd.f.toHexString(bitmap), stackTraceElement.getClassName(), stackTraceElement.getMethodName(), Integer.valueOf(stackTraceElement.getLineNumber()));
            }
            return zPut;
        }
        if (nd.e.isLoggable(IjkMediaPlayer.OnNativeInvokeListener.CTRL_DID_TCP_OPEN)) {
            StackTraceElement[] stackTrace2 = new Exception().getStackTrace();
            StackTraceElement stackTraceElement2 = stackTrace2.length > 1 ? stackTrace2[1] : stackTrace2[0];
            nd.e.d("BitmapPoolUtils", "Recycle bitmap. info:%dx%d,%s,%s - %s.%s:%d", Integer.valueOf(bitmap.getWidth()), Integer.valueOf(bitmap.getHeight()), bitmap.getConfig(), yd.f.toHexString(bitmap), stackTraceElement2.getClassName(), stackTraceElement2.getMethodName(), Integer.valueOf(stackTraceElement2.getLineNumber()));
        }
        bitmap.recycle();
        return zPut;
    }

    public static boolean freeBitmapToPoolForRegionDecoder(Bitmap bitmap, a aVar) {
        if (bitmap == null || bitmap.isRecycled()) {
            return false;
        }
        boolean z10 = sdkSupportInBitmapForRegionDecoder() && aVar.put(bitmap);
        if (z10) {
            if (nd.e.isLoggable(IjkMediaPlayer.OnNativeInvokeListener.CTRL_DID_TCP_OPEN)) {
                StackTraceElement[] stackTrace = new Exception().getStackTrace();
                StackTraceElement stackTraceElement = stackTrace.length > 1 ? stackTrace[1] : stackTrace[0];
                nd.e.d("BitmapPoolUtils", "Put to bitmap pool. info:%dx%d,%s,%s - %s.%s:%d", Integer.valueOf(bitmap.getWidth()), Integer.valueOf(bitmap.getHeight()), bitmap.getConfig(), yd.f.toHexString(bitmap), stackTraceElement.getClassName(), stackTraceElement.getMethodName(), Integer.valueOf(stackTraceElement.getLineNumber()));
            }
            return z10;
        }
        if (nd.e.isLoggable(IjkMediaPlayer.OnNativeInvokeListener.CTRL_DID_TCP_OPEN)) {
            StackTraceElement[] stackTrace2 = new Exception().getStackTrace();
            StackTraceElement stackTraceElement2 = stackTrace2.length > 1 ? stackTrace2[1] : stackTrace2[0];
            nd.e.d("BitmapPoolUtils", "Recycle bitmap. info:%dx%d,%s,%s - %s.%s:%d", Integer.valueOf(bitmap.getWidth()), Integer.valueOf(bitmap.getHeight()), bitmap.getConfig(), yd.f.toHexString(bitmap), stackTraceElement2.getClassName(), stackTraceElement2.getMethodName(), Integer.valueOf(stackTraceElement2.getLineNumber()));
        }
        bitmap.recycle();
        return z10;
    }

    public static boolean sdkSupportInBitmapForRegionDecoder() {
        return true;
    }

    public static boolean setInBitmapFromPool(BitmapFactory.Options options, int i10, int i11, String str, a aVar) {
        if (i10 == 0 || i11 == 0) {
            nd.e.e("BitmapPoolUtils", "outWidth or ourHeight is 0");
            return false;
        }
        if (TextUtils.isEmpty(str)) {
            nd.e.e("BitmapPoolUtils", "outMimeType is empty");
            return false;
        }
        if (options.inSampleSize <= 0) {
            options.inSampleSize = 1;
        }
        int i12 = options.inSampleSize;
        ImageType.valueOfMimeType(str);
        int iCalculateSamplingSize = yd.f.calculateSamplingSize(i10, i12);
        int iCalculateSamplingSize2 = yd.f.calculateSamplingSize(i11, i12);
        while (true) {
            if (iCalculateSamplingSize > 0 && iCalculateSamplingSize2 > 0) {
                break;
            }
            i12 /= 2;
            if (i12 == 0) {
                iCalculateSamplingSize = i10;
                iCalculateSamplingSize2 = i11;
            } else {
                iCalculateSamplingSize = yd.f.calculateSamplingSizeForRegion(i10, i12);
                iCalculateSamplingSize2 = yd.f.calculateSamplingSizeForRegion(i11, i12);
            }
        }
        if (i12 != options.inSampleSize) {
            options.inSampleSize = i12;
        }
        Bitmap bitmap = aVar.get(iCalculateSamplingSize, iCalculateSamplingSize2, options.inPreferredConfig);
        if (bitmap != null && nd.e.isLoggable(IjkMediaPlayer.OnNativeInvokeListener.CTRL_DID_TCP_OPEN)) {
            nd.e.d("BitmapPoolUtils", "setInBitmapFromPool. options=%dx%d,%s,%d,%d. inBitmap=%s,%d", Integer.valueOf(i10), Integer.valueOf(i11), options.inPreferredConfig, Integer.valueOf(i12), Integer.valueOf(yd.f.computeByteCount(i10, i11, options.inPreferredConfig)), Integer.toHexString(bitmap.hashCode()), Integer.valueOf(yd.f.getByteCount(bitmap)));
        }
        options.inBitmap = bitmap;
        options.inMutable = true;
        return bitmap != null;
    }

    @TargetApi(16)
    public static boolean setInBitmapFromPoolForRegionDecoder(BitmapFactory.Options options, Rect rect, a aVar) {
        if (!sdkSupportInBitmapForRegionDecoder()) {
            return false;
        }
        int i10 = options.inSampleSize;
        if (i10 < 1) {
            i10 = 1;
        }
        Bitmap.Config config = options.inPreferredConfig;
        int iCalculateSamplingSizeForRegion = yd.f.calculateSamplingSizeForRegion(rect.width(), i10);
        int iCalculateSamplingSizeForRegion2 = yd.f.calculateSamplingSizeForRegion(rect.height(), i10);
        while (true) {
            if (iCalculateSamplingSizeForRegion > 0 && iCalculateSamplingSizeForRegion2 > 0) {
                break;
            }
            i10 /= 2;
            if (i10 == 0) {
                iCalculateSamplingSizeForRegion = rect.width();
                iCalculateSamplingSizeForRegion2 = rect.height();
            } else {
                iCalculateSamplingSizeForRegion = yd.f.calculateSamplingSizeForRegion(rect.width(), i10);
                iCalculateSamplingSizeForRegion2 = yd.f.calculateSamplingSizeForRegion(rect.height(), i10);
            }
        }
        if (i10 != options.inSampleSize) {
            options.inSampleSize = i10;
        }
        Bitmap bitmapCreateBitmap = aVar.get(iCalculateSamplingSizeForRegion, iCalculateSamplingSizeForRegion2, config);
        if (bitmapCreateBitmap == null) {
            bitmapCreateBitmap = Bitmap.createBitmap(iCalculateSamplingSizeForRegion, iCalculateSamplingSizeForRegion2, config);
        } else if (nd.e.isLoggable(IjkMediaPlayer.OnNativeInvokeListener.CTRL_DID_TCP_OPEN)) {
            nd.e.d("BitmapPoolUtils", "setInBitmapFromPoolForRegionDecoder. options=%dx%d,%s,%d,%d. inBitmap=%s,%d", Integer.valueOf(iCalculateSamplingSizeForRegion), Integer.valueOf(iCalculateSamplingSizeForRegion2), config, Integer.valueOf(i10), Integer.valueOf(yd.f.computeByteCount(iCalculateSamplingSizeForRegion, iCalculateSamplingSizeForRegion2, config)), Integer.toHexString(bitmapCreateBitmap.hashCode()), Integer.valueOf(yd.f.getByteCount(bitmapCreateBitmap)));
        }
        options.inBitmap = bitmapCreateBitmap;
        return bitmapCreateBitmap != null;
    }
}
