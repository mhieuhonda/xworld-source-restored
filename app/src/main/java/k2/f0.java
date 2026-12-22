package k2;

import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.ImageProcessingUtil;
import androidx.camera.core.b2;
import androidx.camera.core.w2;
import androidx.camera.core.z1;
import j$.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class f0 implements androidx.camera.core.processing.b0 {
    @Override // androidx.camera.core.processing.b0
    public androidx.camera.core.processing.c0 apply(androidx.camera.core.processing.c0 c0Var) throws ImageCaptureException {
        w2 w2Var = new w2(b2.createIsolatedReader(c0Var.getSize().getWidth(), c0Var.getSize().getHeight(), 256, 2));
        z1 z1VarConvertJpegBytesToImage = ImageProcessingUtil.convertJpegBytesToImage(w2Var, (byte[]) c0Var.getData());
        w2Var.safeClose();
        Objects.requireNonNull(z1VarConvertJpegBytesToImage);
        androidx.camera.core.impl.utils.h exif = c0Var.getExif();
        Objects.requireNonNull(exif);
        return androidx.camera.core.processing.c0.of(z1VarConvertJpegBytesToImage, exif, c0Var.getCropRect(), c0Var.getRotationDegrees(), c0Var.getSensorToBufferTransform(), c0Var.getCameraCaptureResult());
    }
}
