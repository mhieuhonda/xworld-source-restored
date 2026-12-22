package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.CameraCharacteristics;
import androidx.camera.camera2.internal.compat.d0;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class z implements d0.a {
    protected final CameraCharacteristics mCameraCharacteristics;

    public z(CameraCharacteristics cameraCharacteristics) {
        this.mCameraCharacteristics = cameraCharacteristics;
    }

    @Override // androidx.camera.camera2.internal.compat.d0.a
    public <T> T get(CameraCharacteristics.Key<T> key) {
        return (T) this.mCameraCharacteristics.get(key);
    }

    @Override // androidx.camera.camera2.internal.compat.d0.a
    public Set<String> getPhysicalCameraIds() {
        return Collections.EMPTY_SET;
    }

    @Override // androidx.camera.camera2.internal.compat.d0.a
    public CameraCharacteristics unwrap() {
        return this.mCameraCharacteristics;
    }
}
