package androidx.camera.core;

import android.graphics.Bitmap;
import android.media.Image;
import android.media.ImageWriter;
import android.util.Log;
import android.view.Surface;
import androidx.camera.core.internal.utils.ImageUtil;
import androidx.camera.core.u0;
import androidx.camera.core.z1;
import java.nio.ByteBuffer;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class ImageProcessingUtil {
    public static final String JNI_LIB_NAME = "image_processing_util_jni";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f2413a;

    public enum Result {
        UNKNOWN,
        SUCCESS,
        ERROR_CONVERSION
    }

    public static class a extends u0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final z1.a[] f2414c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f2415d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f2416e;

        /* JADX INFO: renamed from: androidx.camera.core.ImageProcessingUtil$a$a, reason: collision with other inner class name */
        public class C0015a implements z1.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ int f2417a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ ByteBuffer f2418b;

            public C0015a(int i10, ByteBuffer byteBuffer) {
                this.f2417a = i10;
                this.f2418b = byteBuffer;
            }

            @Override // androidx.camera.core.z1.a
            public ByteBuffer getBuffer() {
                return this.f2418b;
            }

            @Override // androidx.camera.core.z1.a
            public int getPixelStride() {
                return 1;
            }

            @Override // androidx.camera.core.z1.a
            public int getRowStride() {
                return this.f2417a;
            }
        }

        public a(z1 z1Var, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i10, int i11, int i12) {
            super(z1Var);
            this.f2414c = a(byteBuffer, byteBuffer2, byteBuffer3, i10);
            this.f2415d = i10;
            this.f2416e = i11;
        }

        public final z1.a[] a(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i10) {
            return new z1.a[]{new C0015a(i10, byteBuffer), new b(byteBuffer2, i10), new b(byteBuffer3, i10)};
        }

        @Override // androidx.camera.core.u0, androidx.camera.core.z1
        public int getHeight() {
            return this.f2416e;
        }

        @Override // androidx.camera.core.u0, androidx.camera.core.z1
        public z1.a[] getPlanes() {
            return this.f2414c;
        }

        @Override // androidx.camera.core.u0, androidx.camera.core.z1
        public int getWidth() {
            return this.f2415d;
        }

        @Override // androidx.camera.core.u0, androidx.camera.core.z1
        public /* bridge */ /* synthetic */ Bitmap toBitmap() {
            return y1.a(this);
        }
    }

    public static class b implements z1.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ByteBuffer f2420a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f2421b;

        public b(ByteBuffer byteBuffer, int i10) {
            this.f2420a = byteBuffer;
            this.f2421b = i10;
        }

        @Override // androidx.camera.core.z1.a
        public ByteBuffer getBuffer() {
            return this.f2420a;
        }

        @Override // androidx.camera.core.z1.a
        public int getPixelStride() {
            return 2;
        }

        @Override // androidx.camera.core.z1.a
        public int getRowStride() {
            return this.f2421b;
        }
    }

    static {
        System.loadLibrary(JNI_LIB_NAME);
    }

    public static /* synthetic */ void a(z1 z1Var, z1 z1Var2, z1 z1Var3) {
        if (z1Var == null || z1Var2 == null) {
            return;
        }
        z1Var2.close();
    }

    public static boolean applyPixelShiftForYUV(z1 z1Var) {
        if (!f(z1Var)) {
            e2.e("ImageProcessingUtil", "Unsupported format for YUV to RGB");
            return false;
        }
        if (c(z1Var) != Result.ERROR_CONVERSION) {
            return true;
        }
        e2.e("ImageProcessingUtil", "One pixel shift for YUV failure");
        return false;
    }

    public static /* synthetic */ void b(z1 z1Var, z1 z1Var2, z1 z1Var3) {
        if (z1Var == null || z1Var2 == null) {
            return;
        }
        z1Var2.close();
    }

    public static Result c(z1 z1Var) {
        int width = z1Var.getWidth();
        int height = z1Var.getHeight();
        int rowStride = z1Var.getPlanes()[0].getRowStride();
        int rowStride2 = z1Var.getPlanes()[1].getRowStride();
        int rowStride3 = z1Var.getPlanes()[2].getRowStride();
        int pixelStride = z1Var.getPlanes()[0].getPixelStride();
        int pixelStride2 = z1Var.getPlanes()[1].getPixelStride();
        return nativeShiftPixel(z1Var.getPlanes()[0].getBuffer(), rowStride, z1Var.getPlanes()[1].getBuffer(), rowStride2, z1Var.getPlanes()[2].getBuffer(), rowStride3, pixelStride, pixelStride2, width, height, pixelStride, pixelStride2, pixelStride2) != 0 ? Result.ERROR_CONVERSION : Result.SUCCESS;
    }

    public static z1 convertJpegBytesToImage(androidx.camera.core.impl.h2 h2Var, byte[] bArr) {
        androidx.core.util.i.checkArgument(h2Var.getImageFormat() == 256);
        androidx.core.util.i.checkNotNull(bArr);
        Surface surface = h2Var.getSurface();
        androidx.core.util.i.checkNotNull(surface);
        if (nativeWriteJpegToSurface(bArr, surface) != 0) {
            e2.e("ImageProcessingUtil", "Failed to enqueue JPEG image.");
            return null;
        }
        z1 z1VarAcquireLatestImage = h2Var.acquireLatestImage();
        if (z1VarAcquireLatestImage == null) {
            e2.e("ImageProcessingUtil", "Failed to get acquire JPEG image.");
        }
        return z1VarAcquireLatestImage;
    }

    public static Bitmap convertYUVToBitmap(z1 z1Var) {
        if (z1Var.getFormat() != 35) {
            throw new IllegalArgumentException("Input image format must be YUV_420_888");
        }
        int width = z1Var.getWidth();
        int height = z1Var.getHeight();
        int rowStride = z1Var.getPlanes()[0].getRowStride();
        int rowStride2 = z1Var.getPlanes()[1].getRowStride();
        int rowStride3 = z1Var.getPlanes()[2].getRowStride();
        int pixelStride = z1Var.getPlanes()[0].getPixelStride();
        int pixelStride2 = z1Var.getPlanes()[1].getPixelStride();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(z1Var.getWidth(), z1Var.getHeight(), Bitmap.Config.ARGB_8888);
        if (nativeConvertAndroid420ToBitmap(z1Var.getPlanes()[0].getBuffer(), rowStride, z1Var.getPlanes()[1].getBuffer(), rowStride2, z1Var.getPlanes()[2].getBuffer(), rowStride3, pixelStride, pixelStride2, bitmapCreateBitmap, bitmapCreateBitmap.getRowBytes(), width, height) == 0) {
            return bitmapCreateBitmap;
        }
        throw new UnsupportedOperationException("YUV to RGB conversion failed");
    }

    public static z1 convertYUVToRGB(final z1 z1Var, androidx.camera.core.impl.h2 h2Var, ByteBuffer byteBuffer, int i10, boolean z10) {
        if (!f(z1Var)) {
            e2.e("ImageProcessingUtil", "Unsupported format for YUV to RGB");
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!e(i10)) {
            e2.e("ImageProcessingUtil", "Unsupported rotation degrees for rotate RGB");
            return null;
        }
        if (d(z1Var, h2Var.getSurface(), byteBuffer, i10, z10) == Result.ERROR_CONVERSION) {
            e2.e("ImageProcessingUtil", "YUV to RGB conversion failure");
            return null;
        }
        if (Log.isLoggable("MH", 3)) {
            e2.d("ImageProcessingUtil", String.format(Locale.US, "Image processing performance profiling, duration: [%d], image count: %d", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), Integer.valueOf(f2413a)));
            f2413a++;
        }
        final z1 z1VarAcquireLatestImage = h2Var.acquireLatestImage();
        if (z1VarAcquireLatestImage == null) {
            e2.e("ImageProcessingUtil", "YUV to RGB acquireLatestImage failure");
            return null;
        }
        a3 a3Var = new a3(z1VarAcquireLatestImage);
        a3Var.addOnImageCloseListener(new u0.a() { // from class: androidx.camera.core.v1
            @Override // androidx.camera.core.u0.a
            public final void onImageClose(z1 z1Var2) {
                ImageProcessingUtil.b(z1VarAcquireLatestImage, z1Var, z1Var2);
            }
        });
        return a3Var;
    }

    public static boolean convertYuvToJpegBytesIntoSurface(Image image, int i10, int i11, Surface surface) {
        return convertYuvToJpegBytesIntoSurface(new androidx.camera.core.a(image), i10, i11, surface);
    }

    public static void copyBitmapToByteBuffer(Bitmap bitmap, ByteBuffer byteBuffer, int i10) {
        nativeCopyBetweenByteBufferAndBitmap(bitmap, byteBuffer, bitmap.getRowBytes(), i10, bitmap.getWidth(), bitmap.getHeight(), false);
    }

    public static void copyByteBufferToBitmap(Bitmap bitmap, ByteBuffer byteBuffer, int i10) {
        nativeCopyBetweenByteBufferAndBitmap(bitmap, byteBuffer, i10, bitmap.getRowBytes(), bitmap.getWidth(), bitmap.getHeight(), true);
    }

    public static Result d(z1 z1Var, Surface surface, ByteBuffer byteBuffer, int i10, boolean z10) {
        int width = z1Var.getWidth();
        int height = z1Var.getHeight();
        int rowStride = z1Var.getPlanes()[0].getRowStride();
        int rowStride2 = z1Var.getPlanes()[1].getRowStride();
        int rowStride3 = z1Var.getPlanes()[2].getRowStride();
        int pixelStride = z1Var.getPlanes()[0].getPixelStride();
        int pixelStride2 = z1Var.getPlanes()[1].getPixelStride();
        return nativeConvertAndroid420ToABGR(z1Var.getPlanes()[0].getBuffer(), rowStride, z1Var.getPlanes()[1].getBuffer(), rowStride2, z1Var.getPlanes()[2].getBuffer(), rowStride3, pixelStride, pixelStride2, surface, byteBuffer, width, height, z10 ? pixelStride : 0, z10 ? pixelStride2 : 0, z10 ? pixelStride2 : 0, i10) != 0 ? Result.ERROR_CONVERSION : Result.SUCCESS;
    }

    public static boolean e(int i10) {
        return i10 == 0 || i10 == 90 || i10 == 180 || i10 == 270;
    }

    public static boolean f(z1 z1Var) {
        return z1Var.getFormat() == 35 && z1Var.getPlanes().length == 3;
    }

    public static Result g(z1 z1Var, ImageWriter imageWriter, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i10) {
        int width = z1Var.getWidth();
        int height = z1Var.getHeight();
        int rowStride = z1Var.getPlanes()[0].getRowStride();
        int rowStride2 = z1Var.getPlanes()[1].getRowStride();
        int rowStride3 = z1Var.getPlanes()[2].getRowStride();
        int pixelStride = z1Var.getPlanes()[1].getPixelStride();
        Image imageDequeueInputImage = p2.a.dequeueInputImage(imageWriter);
        if (imageDequeueInputImage == null) {
            return Result.ERROR_CONVERSION;
        }
        if (nativeRotateYUV(z1Var.getPlanes()[0].getBuffer(), rowStride, z1Var.getPlanes()[1].getBuffer(), rowStride2, z1Var.getPlanes()[2].getBuffer(), rowStride3, pixelStride, imageDequeueInputImage.getPlanes()[0].getBuffer(), imageDequeueInputImage.getPlanes()[0].getRowStride(), imageDequeueInputImage.getPlanes()[0].getPixelStride(), imageDequeueInputImage.getPlanes()[1].getBuffer(), imageDequeueInputImage.getPlanes()[1].getRowStride(), imageDequeueInputImage.getPlanes()[1].getPixelStride(), imageDequeueInputImage.getPlanes()[2].getBuffer(), imageDequeueInputImage.getPlanes()[2].getRowStride(), imageDequeueInputImage.getPlanes()[2].getPixelStride(), byteBuffer, byteBuffer2, byteBuffer3, width, height, i10) != 0) {
            return Result.ERROR_CONVERSION;
        }
        p2.a.queueInputImage(imageWriter, imageDequeueInputImage);
        return Result.SUCCESS;
    }

    public static boolean isNV21FormatImage(z1 z1Var) {
        return z1Var.getPlanes().length == 3 && z1Var.getPlanes()[1].getPixelStride() == 2 && nativeGetYUVImageVUOff(z1Var.getPlanes()[2].getBuffer(), z1Var.getPlanes()[1].getBuffer()) == -1;
    }

    private static native int nativeConvertAndroid420ToABGR(ByteBuffer byteBuffer, int i10, ByteBuffer byteBuffer2, int i11, ByteBuffer byteBuffer3, int i12, int i13, int i14, Surface surface, ByteBuffer byteBuffer4, int i15, int i16, int i17, int i18, int i19, int i20);

    private static native int nativeConvertAndroid420ToBitmap(ByteBuffer byteBuffer, int i10, ByteBuffer byteBuffer2, int i11, ByteBuffer byteBuffer3, int i12, int i13, int i14, Bitmap bitmap, int i15, int i16, int i17);

    private static native int nativeCopyBetweenByteBufferAndBitmap(Bitmap bitmap, ByteBuffer byteBuffer, int i10, int i11, int i12, int i13, boolean z10);

    public static native int nativeGetYUVImageVUOff(ByteBuffer byteBuffer, ByteBuffer byteBuffer2);

    public static native ByteBuffer nativeNewDirectByteBuffer(ByteBuffer byteBuffer, int i10, int i11);

    private static native int nativeRotateYUV(ByteBuffer byteBuffer, int i10, ByteBuffer byteBuffer2, int i11, ByteBuffer byteBuffer3, int i12, int i13, ByteBuffer byteBuffer4, int i14, int i15, ByteBuffer byteBuffer5, int i16, int i17, ByteBuffer byteBuffer6, int i18, int i19, ByteBuffer byteBuffer7, ByteBuffer byteBuffer8, ByteBuffer byteBuffer9, int i20, int i21, int i22);

    private static native int nativeShiftPixel(ByteBuffer byteBuffer, int i10, ByteBuffer byteBuffer2, int i11, ByteBuffer byteBuffer3, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19);

    private static native int nativeWriteJpegToSurface(byte[] bArr, Surface surface);

    public static z1 rotateYUV(z1 z1Var, androidx.camera.core.impl.h2 h2Var, ImageWriter imageWriter, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i10) {
        final z1 z1Var2;
        Result resultG;
        if (!f(z1Var)) {
            e2.e("ImageProcessingUtil", "Unsupported format for rotate YUV");
            return null;
        }
        if (!e(i10)) {
            e2.e("ImageProcessingUtil", "Unsupported rotation degrees for rotate YUV");
            return null;
        }
        Result result = Result.ERROR_CONVERSION;
        if (i10 > 0) {
            z1Var2 = z1Var;
            resultG = g(z1Var2, imageWriter, byteBuffer, byteBuffer2, byteBuffer3, i10);
        } else {
            z1Var2 = z1Var;
            resultG = result;
        }
        if (resultG == result) {
            e2.e("ImageProcessingUtil", "rotate YUV failure");
            return null;
        }
        final z1 z1VarAcquireLatestImage = h2Var.acquireLatestImage();
        if (z1VarAcquireLatestImage == null) {
            e2.e("ImageProcessingUtil", "YUV rotation acquireLatestImage failure");
            return null;
        }
        a3 a3Var = new a3(z1VarAcquireLatestImage);
        a3Var.addOnImageCloseListener(new u0.a() { // from class: androidx.camera.core.w1
            @Override // androidx.camera.core.u0.a
            public final void onImageClose(z1 z1Var3) {
                ImageProcessingUtil.a(z1VarAcquireLatestImage, z1Var2, z1Var3);
            }
        });
        return a3Var;
    }

    public static z1 rotateYUVAndConvertToNV21(z1 z1Var, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, ByteBuffer byteBuffer4, ByteBuffer byteBuffer5, int i10) {
        if (!f(z1Var)) {
            e2.e("ImageProcessingUtil", "Unsupported format for rotate YUV");
            return null;
        }
        if (!e(i10)) {
            e2.e("ImageProcessingUtil", "Unsupported rotation degrees for rotate YUV");
            return null;
        }
        if (i10 == 0 && isNV21FormatImage(z1Var)) {
            return null;
        }
        int i11 = i10 % 180;
        int width = i11 == 0 ? z1Var.getWidth() : z1Var.getHeight();
        int height = i11 == 0 ? z1Var.getHeight() : z1Var.getWidth();
        ByteBuffer byteBufferNativeNewDirectByteBuffer = nativeNewDirectByteBuffer(byteBuffer5, 1, byteBuffer5.capacity());
        int i12 = height;
        if (nativeRotateYUV(z1Var.getPlanes()[0].getBuffer(), z1Var.getPlanes()[0].getRowStride(), z1Var.getPlanes()[1].getBuffer(), z1Var.getPlanes()[1].getRowStride(), z1Var.getPlanes()[2].getBuffer(), z1Var.getPlanes()[2].getRowStride(), z1Var.getPlanes()[2].getPixelStride(), byteBuffer4, width, 1, byteBufferNativeNewDirectByteBuffer, width, 2, byteBuffer5, width, 2, byteBuffer, byteBuffer2, byteBuffer3, z1Var.getWidth(), z1Var.getHeight(), i10) == 0) {
            return new a3(new a(z1Var, byteBuffer4, byteBufferNativeNewDirectByteBuffer, byteBuffer5, width, i12, i10));
        }
        e2.e("ImageProcessingUtil", "rotate YUV failure");
        return null;
    }

    public static boolean writeJpegBytesToSurface(Surface surface, byte[] bArr) {
        androidx.core.util.i.checkNotNull(bArr);
        androidx.core.util.i.checkNotNull(surface);
        if (nativeWriteJpegToSurface(bArr, surface) == 0) {
            return true;
        }
        e2.e("ImageProcessingUtil", "Failed to enqueue JPEG image.");
        return false;
    }

    public static boolean convertYuvToJpegBytesIntoSurface(z1 z1Var, int i10, int i11, Surface surface) {
        try {
            return writeJpegBytesToSurface(surface, ImageUtil.yuvImageToJpegByteArray(z1Var, null, i10, i11));
        } catch (ImageUtil.CodecFailedException e10) {
            e2.e("ImageProcessingUtil", "Failed to encode YUV to JPEG", e10);
            return false;
        }
    }
}
