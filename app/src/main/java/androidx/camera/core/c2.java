package androidx.camera.core;

import android.graphics.Matrix;
import androidx.camera.core.impl.s3;
import androidx.camera.core.impl.utils.ExifData;

/* JADX INFO: loaded from: classes.dex */
public abstract class c2 implements u1 {
    public static u1 create(s3 s3Var, long j10, int i10, Matrix matrix, int i11) {
        return new h(s3Var, j10, i10, matrix, i11);
    }

    @Override // androidx.camera.core.u1
    public abstract int getFlashState();

    @Override // androidx.camera.core.u1
    public abstract int getRotationDegrees();

    @Override // androidx.camera.core.u1
    public abstract Matrix getSensorToBufferTransformMatrix();

    @Override // androidx.camera.core.u1
    public abstract s3 getTagBundle();

    @Override // androidx.camera.core.u1
    public abstract long getTimestamp();

    @Override // androidx.camera.core.u1
    public void populateExifData(ExifData.b bVar) {
        bVar.setOrientationDegrees(getRotationDegrees());
    }
}
