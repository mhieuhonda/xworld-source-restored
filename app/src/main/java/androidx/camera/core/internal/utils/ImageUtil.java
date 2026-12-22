package androidx.camera.core.internal.utils;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.YuvImage;
import android.util.Rational;
import android.util.Size;
import androidx.camera.core.ImageProcessingUtil;
import androidx.camera.core.e2;
import androidx.camera.core.impl.utils.ExifData;
import androidx.camera.core.impl.utils.j;
import androidx.camera.core.z1;
import androidx.core.util.i;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public abstract class ImageUtil {
    public static final int DEFAULT_RGBA_PIXEL_STRIDE = 4;

    public static Bitmap a(z1 z1Var) {
        byte[] bArrJpegImageToJpegByteArray = jpegImageToJpegByteArray(z1Var);
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrJpegImageToJpegByteArray, 0, bArrJpegImageToJpegByteArray.length, null);
        if (bitmapDecodeByteArray != null) {
            return bitmapDecodeByteArray;
        }
        throw new UnsupportedOperationException("Decode jpeg byte array failed");
    }

    public static Bitmap b(z1 z1Var) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(z1Var.getWidth(), z1Var.getHeight(), Bitmap.Config.ARGB_8888);
        z1Var.getPlanes()[0].getBuffer().rewind();
        ImageProcessingUtil.copyByteBufferToBitmap(bitmapCreateBitmap, z1Var.getPlanes()[0].getBuffer(), z1Var.getPlanes()[0].getRowStride());
        return bitmapCreateBitmap;
    }

    public static byte[] c(byte[] bArr, Rect rect, int i10) throws CodecFailedException {
        try {
            BitmapRegionDecoder bitmapRegionDecoderNewInstance = BitmapRegionDecoder.newInstance(bArr, 0, bArr.length, false);
            Bitmap bitmapDecodeRegion = bitmapRegionDecoderNewInstance.decodeRegion(rect, new BitmapFactory.Options());
            bitmapRegionDecoderNewInstance.recycle();
            if (bitmapDecodeRegion == null) {
                throw new CodecFailedException("Decode byte array failed.", CodecFailedException.FailureType.DECODE_FAILED);
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            if (!bitmapDecodeRegion.compress(Bitmap.CompressFormat.JPEG, i10, byteArrayOutputStream)) {
                throw new CodecFailedException("Encode bitmap failed.", CodecFailedException.FailureType.ENCODE_FAILED);
            }
            bitmapDecodeRegion.recycle();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException unused) {
            throw new CodecFailedException("Decode byte array failed.", CodecFailedException.FailureType.DECODE_FAILED);
        } catch (IllegalArgumentException e10) {
            throw new CodecFailedException("Decode byte array failed with illegal argument." + e10, CodecFailedException.FailureType.DECODE_FAILED);
        }
    }

    public static Rect computeCropRectFromAspectRatio(Size size, Rational rational) {
        int i10;
        if (!isAspectRatioValid(rational)) {
            e2.w("ImageUtil", "Invalid view ratio.");
            return null;
        }
        int width = size.getWidth();
        int height = size.getHeight();
        float f10 = width;
        float f11 = height;
        float f12 = f10 / f11;
        int numerator = rational.getNumerator();
        int denominator = rational.getDenominator();
        int i11 = 0;
        if (rational.floatValue() > f12) {
            int iRound = Math.round((f10 / numerator) * denominator);
            i10 = (height - iRound) / 2;
            height = iRound;
        } else {
            int iRound2 = Math.round((f11 / denominator) * numerator);
            int i12 = (width - iRound2) / 2;
            width = iRound2;
            i10 = 0;
            i11 = i12;
        }
        return new Rect(i11, i10, width + i11, height + i10);
    }

    public static Rect computeCropRectFromDispatchInfo(Rect rect, int i10, Size size, int i11) {
        Matrix matrix = new Matrix();
        matrix.setRotate(i11 - i10);
        float[] fArrSizeToVertexes = sizeToVertexes(size);
        matrix.mapPoints(fArrSizeToVertexes);
        matrix.postTranslate(-min(fArrSizeToVertexes[0], fArrSizeToVertexes[2], fArrSizeToVertexes[4], fArrSizeToVertexes[6]), -min(fArrSizeToVertexes[1], fArrSizeToVertexes[3], fArrSizeToVertexes[5], fArrSizeToVertexes[7]));
        matrix.invert(matrix);
        RectF rectF = new RectF();
        matrix.mapRect(rectF, new RectF(rect));
        rectF.sort();
        Rect rect2 = new Rect();
        rectF.round(rect2);
        return rect2;
    }

    public static Bitmap createBitmapFromImageProxy(z1 z1Var) {
        int format = z1Var.getFormat();
        if (format == 1) {
            return b(z1Var);
        }
        if (format == 35) {
            return ImageProcessingUtil.convertYUVToBitmap(z1Var);
        }
        if (format == 256 || format == 4101) {
            return a(z1Var);
        }
        throw new IllegalArgumentException("Incorrect image format of the input image proxy: " + z1Var.getFormat() + ", only ImageFormat.YUV_420_888 and PixelFormat.RGBA_8888 are supported");
    }

    public static Bitmap createBitmapFromPlane(z1.a[] aVarArr, int i10, int i11) {
        i.checkArgument(aVarArr.length == 1, "Expect a single plane");
        i.checkArgument(aVarArr[0].getPixelStride() == 4, "Expect pixelStride=4");
        i.checkArgument(aVarArr[0].getRowStride() == i10 * 4, "Expect rowStride=width*4");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
        aVarArr[0].getBuffer().rewind();
        ImageProcessingUtil.copyByteBufferToBitmap(bitmapCreateBitmap, aVarArr[0].getBuffer(), aVarArr[0].getRowStride());
        return bitmapCreateBitmap;
    }

    public static ByteBuffer createDirectByteBuffer(Bitmap bitmap) {
        i.checkArgument(bitmap.getConfig() == Bitmap.Config.ARGB_8888, "Only accept Bitmap with ARGB_8888 format for now.");
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(bitmap.getAllocationByteCount());
        ImageProcessingUtil.copyBitmapToByteBuffer(bitmap, byteBufferAllocateDirect, bitmap.getRowBytes());
        byteBufferAllocateDirect.rewind();
        return byteBufferAllocateDirect;
    }

    public static Rational d(Rational rational) {
        return rational == null ? rational : new Rational(rational.getDenominator(), rational.getNumerator());
    }

    public static boolean e(Size size, Rational rational) {
        int width = size.getWidth();
        int height = size.getHeight();
        float numerator = rational.getNumerator();
        float denominator = rational.getDenominator();
        return (height == Math.round((((float) width) / numerator) * denominator) && width == Math.round((((float) height) / denominator) * numerator)) ? false : true;
    }

    public static Rational getRotatedAspectRatio(int i10, Rational rational) {
        return (i10 == 90 || i10 == 270) ? d(rational) : new Rational(rational.getNumerator(), rational.getDenominator());
    }

    public static boolean isAspectRatioValid(Rational rational) {
        return (rational == null || rational.floatValue() <= 0.0f || rational.isNaN()) ? false : true;
    }

    public static boolean isJpegFormats(int i10) {
        return i10 == 256 || i10 == 4101;
    }

    public static boolean isRawFormats(int i10) {
        return i10 == 32;
    }

    public static byte[] jpegImageToJpegByteArray(z1 z1Var) {
        if (!isJpegFormats(z1Var.getFormat())) {
            throw new IllegalArgumentException("Incorrect image format of the input image proxy: " + z1Var.getFormat());
        }
        ByteBuffer buffer = z1Var.getPlanes()[0].getBuffer();
        byte[] bArr = new byte[buffer.capacity()];
        buffer.rewind();
        buffer.get(bArr);
        return bArr;
    }

    public static float min(float f10, float f11, float f12, float f13) {
        return Math.min(Math.min(f10, f11), Math.min(f12, f13));
    }

    public static Bitmap rotateBitmap(Bitmap bitmap, int i10) {
        Matrix matrix = new Matrix();
        matrix.postRotate(i10);
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    public static boolean shouldCropImage(int i10, int i11, int i12, int i13) {
        return (i10 == i12 && i11 == i13) ? false : true;
    }

    public static float[] sizeToVertexes(Size size) {
        return new float[]{0.0f, 0.0f, size.getWidth(), 0.0f, size.getWidth(), size.getHeight(), 0.0f, size.getHeight()};
    }

    public static byte[] yuvImageToJpegByteArray(z1 z1Var, Rect rect, int i10, int i11) throws CodecFailedException {
        if (z1Var.getFormat() != 35) {
            throw new IllegalArgumentException("Incorrect image format of the input image proxy: " + z1Var.getFormat());
        }
        YuvImage yuvImage = new YuvImage(yuv_420_888toNv21(z1Var), 17, z1Var.getWidth(), z1Var.getHeight(), null);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        j jVar = new j(byteArrayOutputStream, ExifData.create(z1Var, i11));
        if (rect == null) {
            rect = new Rect(0, 0, z1Var.getWidth(), z1Var.getHeight());
        }
        if (yuvImage.compressToJpeg(rect, i10, jVar)) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new CodecFailedException("YuvImage failed to encode jpeg.", CodecFailedException.FailureType.ENCODE_FAILED);
    }

    public static byte[] yuv_420_888toNv21(z1 z1Var) {
        z1.a aVar = z1Var.getPlanes()[0];
        z1.a aVar2 = z1Var.getPlanes()[1];
        z1.a aVar3 = z1Var.getPlanes()[2];
        ByteBuffer buffer = aVar.getBuffer();
        ByteBuffer buffer2 = aVar2.getBuffer();
        ByteBuffer buffer3 = aVar3.getBuffer();
        buffer.rewind();
        buffer2.rewind();
        buffer3.rewind();
        int iRemaining = buffer.remaining();
        byte[] bArr = new byte[((z1Var.getWidth() * z1Var.getHeight()) / 2) + iRemaining];
        int width = 0;
        for (int i10 = 0; i10 < z1Var.getHeight(); i10++) {
            buffer.get(bArr, width, z1Var.getWidth());
            width += z1Var.getWidth();
            buffer.position(Math.min(iRemaining, (buffer.position() - z1Var.getWidth()) + aVar.getRowStride()));
        }
        int height = z1Var.getHeight() / 2;
        int width2 = z1Var.getWidth() / 2;
        int rowStride = aVar3.getRowStride();
        int rowStride2 = aVar2.getRowStride();
        int pixelStride = aVar3.getPixelStride();
        int pixelStride2 = aVar2.getPixelStride();
        byte[] bArr2 = new byte[rowStride];
        byte[] bArr3 = new byte[rowStride2];
        for (int i11 = 0; i11 < height; i11++) {
            buffer3.get(bArr2, 0, Math.min(rowStride, buffer3.remaining()));
            buffer2.get(bArr3, 0, Math.min(rowStride2, buffer2.remaining()));
            int i12 = 0;
            int i13 = 0;
            for (int i14 = 0; i14 < width2; i14++) {
                int i15 = width + 1;
                bArr[width] = bArr2[i12];
                width += 2;
                bArr[i15] = bArr3[i13];
                i12 += pixelStride;
                i13 += pixelStride2;
            }
        }
        return bArr;
    }

    public static final class CodecFailedException extends Exception {
        private final FailureType mFailureType;

        public enum FailureType {
            ENCODE_FAILED,
            DECODE_FAILED,
            UNKNOWN
        }

        public CodecFailedException(String str) {
            super(str);
            this.mFailureType = FailureType.UNKNOWN;
        }

        public FailureType getFailureType() {
            return this.mFailureType;
        }

        public CodecFailedException(String str, FailureType failureType) {
            super(str);
            this.mFailureType = failureType;
        }
    }

    public static boolean isAspectRatioValid(Size size, Rational rational) {
        return rational != null && rational.floatValue() > 0.0f && e(size, rational) && !rational.isNaN();
    }

    public static boolean shouldCropImage(z1 z1Var) {
        return shouldCropImage(z1Var.getWidth(), z1Var.getHeight(), z1Var.getCropRect().width(), z1Var.getCropRect().height());
    }

    public static byte[] jpegImageToJpegByteArray(z1 z1Var, Rect rect, int i10) throws CodecFailedException {
        if (isJpegFormats(z1Var.getFormat())) {
            return c(jpegImageToJpegByteArray(z1Var), rect, i10);
        }
        throw new IllegalArgumentException("Incorrect image format of the input image proxy: " + z1Var.getFormat());
    }
}
