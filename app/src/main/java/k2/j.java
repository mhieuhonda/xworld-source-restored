package k2;

import android.graphics.Bitmap;
import android.os.Build;
import androidx.camera.core.ImageCaptureException;
import j$.util.Objects;
import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes.dex */
public class j implements androidx.camera.core.processing.b0 {

    public static class a {
        public static boolean a(Bitmap bitmap) {
            return bitmap.hasGainmap();
        }
    }

    public static abstract class b {
        public static b of(androidx.camera.core.processing.c0 c0Var, int i10) {
            return new k2.a(c0Var, i10);
        }

        public abstract int a();

        public abstract androidx.camera.core.processing.c0 b();
    }

    public static int a(Bitmap bitmap) {
        return (Build.VERSION.SDK_INT < 34 || !a.a(bitmap)) ? 256 : 4101;
    }

    @Override // androidx.camera.core.processing.b0
    public androidx.camera.core.processing.c0 apply(b bVar) throws ImageCaptureException {
        androidx.camera.core.processing.c0 c0VarB = bVar.b();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ((Bitmap) c0VarB.getData()).compress(Bitmap.CompressFormat.JPEG, bVar.a(), byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        androidx.camera.core.impl.utils.h exif = c0VarB.getExif();
        Objects.requireNonNull(exif);
        return androidx.camera.core.processing.c0.of(byteArray, exif, a((Bitmap) c0VarB.getData()), c0VarB.getSize(), c0VarB.getCropRect(), c0VarB.getRotationDegrees(), c0VarB.getSensorToBufferTransform(), c0VarB.getCameraCaptureResult());
    }
}
