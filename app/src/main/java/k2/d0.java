package k2;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.Rect;
import androidx.camera.core.ImageCaptureException;
import j$.util.Objects;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class d0 implements androidx.camera.core.processing.b0 {
    public final Bitmap a(byte[] bArr, Rect rect) throws ImageCaptureException {
        try {
            return BitmapRegionDecoder.newInstance(bArr, 0, bArr.length, false).decodeRegion(rect, new BitmapFactory.Options());
        } catch (IOException e10) {
            throw new ImageCaptureException(1, "Failed to decode JPEG.", e10);
        }
    }

    @Override // androidx.camera.core.processing.b0
    public androidx.camera.core.processing.c0 apply(androidx.camera.core.processing.c0 c0Var) throws ImageCaptureException {
        Rect cropRect = c0Var.getCropRect();
        Bitmap bitmapA = a((byte[]) c0Var.getData(), cropRect);
        androidx.camera.core.impl.utils.h exif = c0Var.getExif();
        Objects.requireNonNull(exif);
        return androidx.camera.core.processing.c0.of(bitmapA, exif, new Rect(0, 0, bitmapA.getWidth(), bitmapA.getHeight()), c0Var.getRotationDegrees(), androidx.camera.core.impl.utils.a0.updateSensorToBufferTransform(c0Var.getSensorToBufferTransform(), cropRect), c0Var.getCameraCaptureResult());
    }
}
