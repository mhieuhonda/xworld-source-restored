package a2;

import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class o extends n {
    public o(int i10, Surface surface) {
        this(new OutputConfiguration(i10, surface));
    }

    public static o g(OutputConfiguration outputConfiguration) {
        return new o(outputConfiguration);
    }

    @Override // a2.m, a2.p, a2.j.a
    public /* bridge */ /* synthetic */ void addSurface(Surface surface) {
        super.addSurface(surface);
    }

    @Override // a2.m, a2.l, a2.p, a2.j.a
    public /* bridge */ /* synthetic */ void enableSurfaceSharing() {
        super.enableSurfaceSharing();
    }

    @Override // a2.p
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // a2.n, a2.m, a2.l, a2.p, a2.j.a
    public long getDynamicRangeProfile() {
        return ((OutputConfiguration) getOutputConfiguration()).getDynamicRangeProfile();
    }

    @Override // a2.n, a2.m, a2.p, a2.j.a
    public /* bridge */ /* synthetic */ int getMaxSharedSurfaceCount() {
        return super.getMaxSharedSurfaceCount();
    }

    @Override // a2.p, a2.j.a
    public int getMirrorMode() {
        return ((OutputConfiguration) getOutputConfiguration()).getMirrorMode();
    }

    @Override // a2.n, a2.m, a2.l, a2.p, a2.j.a
    public Object getOutputConfiguration() {
        androidx.core.util.i.checkArgument(this.f102a instanceof OutputConfiguration);
        return this.f102a;
    }

    @Override // a2.n, a2.m, a2.l, a2.p, a2.j.a
    public /* bridge */ /* synthetic */ String getPhysicalCameraId() {
        return super.getPhysicalCameraId();
    }

    @Override // a2.p, a2.j.a
    public long getStreamUseCase() {
        return ((OutputConfiguration) getOutputConfiguration()).getStreamUseCase();
    }

    @Override // a2.l, a2.p, a2.j.a
    public /* bridge */ /* synthetic */ Surface getSurface() {
        return super.getSurface();
    }

    @Override // a2.l, a2.p, a2.j.a
    public /* bridge */ /* synthetic */ int getSurfaceGroupId() {
        return super.getSurfaceGroupId();
    }

    @Override // a2.m, a2.l, a2.p, a2.j.a
    public /* bridge */ /* synthetic */ List getSurfaces() {
        return super.getSurfaces();
    }

    @Override // a2.p
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // a2.n, a2.m, a2.p, a2.j.a
    public /* bridge */ /* synthetic */ void removeSurface(Surface surface) {
        super.removeSurface(surface);
    }

    @Override // a2.n, a2.m, a2.l, a2.p, a2.j.a
    public void setDynamicRangeProfile(long j10) {
        ((OutputConfiguration) getOutputConfiguration()).setDynamicRangeProfile(j10);
    }

    @Override // a2.p, a2.j.a
    public void setMirrorMode(int i10) {
        ((OutputConfiguration) getOutputConfiguration()).setMirrorMode(i10);
    }

    @Override // a2.n, a2.m, a2.l, a2.p, a2.j.a
    public /* bridge */ /* synthetic */ void setPhysicalCameraId(String str) {
        super.setPhysicalCameraId(str);
    }

    @Override // a2.p, a2.j.a
    public void setStreamUseCase(long j10) {
        if (j10 == -1) {
            return;
        }
        ((OutputConfiguration) getOutputConfiguration()).setStreamUseCase(j10);
    }

    public o(Object obj) {
        super(obj);
    }
}
