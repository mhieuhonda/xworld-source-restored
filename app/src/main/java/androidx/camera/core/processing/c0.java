package androidx.camera.core.processing;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import androidx.camera.core.internal.utils.ImageUtil;
import androidx.camera.core.z1;

/* JADX INFO: loaded from: classes.dex */
public abstract class c0 {
    public static c0 of(Bitmap bitmap, androidx.camera.core.impl.utils.h hVar, Rect rect, int i10, Matrix matrix, androidx.camera.core.impl.u uVar) {
        return new b(bitmap, hVar, 42, new Size(bitmap.getWidth(), bitmap.getHeight()), rect, i10, matrix, uVar);
    }

    public abstract androidx.camera.core.impl.u getCameraCaptureResult();

    public abstract Rect getCropRect();

    public abstract Object getData();

    public abstract androidx.camera.core.impl.utils.h getExif();

    public abstract int getFormat();

    public abstract int getRotationDegrees();

    public abstract Matrix getSensorToBufferTransform();

    public abstract Size getSize();

    public boolean hasCropping() {
        return androidx.camera.core.impl.utils.a0.hasCropping(getCropRect(), getSize());
    }

    public static c0 of(z1 z1Var, androidx.camera.core.impl.utils.h hVar, Rect rect, int i10, Matrix matrix, androidx.camera.core.impl.u uVar) {
        return of(z1Var, hVar, new Size(z1Var.getWidth(), z1Var.getHeight()), rect, i10, matrix, uVar);
    }

    public static c0 of(z1 z1Var, androidx.camera.core.impl.utils.h hVar, Size size, Rect rect, int i10, Matrix matrix, androidx.camera.core.impl.u uVar) {
        if (ImageUtil.isJpegFormats(z1Var.getFormat())) {
            androidx.core.util.i.checkNotNull(hVar, "JPEG image must have Exif.");
        }
        return new b(z1Var, hVar, z1Var.getFormat(), size, rect, i10, matrix, uVar);
    }

    public static c0 of(byte[] bArr, androidx.camera.core.impl.utils.h hVar, int i10, Size size, Rect rect, int i11, Matrix matrix, androidx.camera.core.impl.u uVar) {
        return new b(bArr, hVar, i10, size, rect, i11, matrix, uVar);
    }
}
