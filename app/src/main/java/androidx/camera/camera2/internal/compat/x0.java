package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.params.StreamConfigurationMap;
import android.util.Size;

/* JADX INFO: loaded from: classes.dex */
public class x0 extends y0 {
    public x0(StreamConfigurationMap streamConfigurationMap) {
        super(streamConfigurationMap);
    }

    @Override // androidx.camera.camera2.internal.compat.y0, androidx.camera.camera2.internal.compat.w0.a
    public long getOutputMinFrameDuration(int i10, Size size) {
        return this.f1901a.getOutputMinFrameDuration(i10, size);
    }

    @Override // androidx.camera.camera2.internal.compat.y0, androidx.camera.camera2.internal.compat.w0.a
    public Size[] getOutputSizes(int i10) {
        return this.f1901a.getOutputSizes(i10);
    }
}
