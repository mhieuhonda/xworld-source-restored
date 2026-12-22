package o2;

import android.graphics.Matrix;
import androidx.camera.core.impl.s3;
import androidx.camera.core.impl.u;
import androidx.camera.core.impl.utils.ExifData;
import androidx.camera.core.u1;

/* JADX INFO: loaded from: classes.dex */
public final class b implements u1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f33998a;

    public b(u uVar) {
        this.f33998a = uVar;
    }

    public u getCameraCaptureResult() {
        return this.f33998a;
    }

    @Override // androidx.camera.core.u1
    public int getFlashState() {
        return this.f33998a.getFlashState().toFlashState();
    }

    @Override // androidx.camera.core.u1
    public int getRotationDegrees() {
        return 0;
    }

    @Override // androidx.camera.core.u1
    public Matrix getSensorToBufferTransformMatrix() {
        return new Matrix();
    }

    @Override // androidx.camera.core.u1
    public s3 getTagBundle() {
        return this.f33998a.getTagBundle();
    }

    @Override // androidx.camera.core.u1
    public long getTimestamp() {
        return this.f33998a.getTimestamp();
    }

    @Override // androidx.camera.core.u1
    public void populateExifData(ExifData.b bVar) {
        this.f33998a.populateExifData(bVar);
    }
}
