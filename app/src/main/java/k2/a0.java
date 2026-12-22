package k2;

import android.graphics.Rect;
import android.util.Size;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.impl.g3;
import androidx.camera.core.internal.utils.ImageUtil;
import androidx.camera.core.z1;
import j$.util.Objects;
import java.io.ByteArrayInputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class a0 implements androidx.camera.core.processing.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r2.d f29831a;

    public static abstract class a {
        public static a c(androidx.camera.core.processing.c0 c0Var, int i10) {
            return new c(c0Var, i10);
        }

        public abstract int a();

        public abstract androidx.camera.core.processing.c0 b();
    }

    public a0(g3 g3Var) {
        this.f29831a = new r2.d(g3Var);
    }

    public static androidx.camera.core.impl.utils.h a(byte[] bArr) throws ImageCaptureException {
        try {
            return androidx.camera.core.impl.utils.h.createFromInputStream(new ByteArrayInputStream(bArr));
        } catch (IOException e10) {
            throw new ImageCaptureException(0, "Failed to extract Exif from YUV-generated JPEG", e10);
        }
    }

    public final androidx.camera.core.processing.c0 b(a aVar, int i10) {
        androidx.camera.core.processing.c0 c0VarB = aVar.b();
        byte[] bArrJpegImageToJpegByteArray = this.f29831a.jpegImageToJpegByteArray((z1) c0VarB.getData());
        androidx.camera.core.impl.utils.h exif = c0VarB.getExif();
        Objects.requireNonNull(exif);
        return androidx.camera.core.processing.c0.of(bArrJpegImageToJpegByteArray, exif, i10, c0VarB.getSize(), c0VarB.getCropRect(), c0VarB.getRotationDegrees(), c0VarB.getSensorToBufferTransform(), c0VarB.getCameraCaptureResult());
    }

    public final androidx.camera.core.processing.c0 c(a aVar) throws ImageCaptureException {
        androidx.camera.core.processing.c0 c0VarB = aVar.b();
        z1 z1Var = (z1) c0VarB.getData();
        Rect cropRect = c0VarB.getCropRect();
        try {
            byte[] bArrYuvImageToJpegByteArray = ImageUtil.yuvImageToJpegByteArray(z1Var, cropRect, aVar.a(), c0VarB.getRotationDegrees());
            return androidx.camera.core.processing.c0.of(bArrYuvImageToJpegByteArray, a(bArrYuvImageToJpegByteArray), 256, new Size(cropRect.width(), cropRect.height()), new Rect(0, 0, cropRect.width(), cropRect.height()), c0VarB.getRotationDegrees(), androidx.camera.core.impl.utils.a0.updateSensorToBufferTransform(c0VarB.getSensorToBufferTransform(), cropRect), c0VarB.getCameraCaptureResult());
        } catch (ImageUtil.CodecFailedException e10) {
            throw new ImageCaptureException(1, "Failed to encode the image to JPEG.", e10);
        }
    }

    @Override // androidx.camera.core.processing.b0
    public androidx.camera.core.processing.c0 apply(a aVar) throws ImageCaptureException {
        androidx.camera.core.processing.c0 c0VarC;
        try {
            int format = aVar.b().getFormat();
            if (format != 35) {
                if (format != 256 && format != 4101) {
                    throw new IllegalArgumentException("Unexpected format: " + format);
                }
                c0VarC = b(aVar, format);
            } else {
                c0VarC = c(aVar);
            }
            ((z1) aVar.b().getData()).close();
            return c0VarC;
        } catch (Throwable th2) {
            ((z1) aVar.b().getData()).close();
            throw th2;
        }
    }
}
