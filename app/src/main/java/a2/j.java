package a2;

import android.hardware.camera2.params.OutputConfiguration;
import android.os.Build;
import android.util.Size;
import android.view.Surface;
import androidx.camera.camera2.internal.j3;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class j {
    public static final int STREAM_USE_CASE_NONE = -1;
    public static final int SURFACE_GROUP_ID_NONE = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f92a;

    public interface a {
        void addSurface(Surface surface);

        void enableSurfaceSharing();

        long getDynamicRangeProfile();

        int getMaxSharedSurfaceCount();

        int getMirrorMode();

        Object getOutputConfiguration();

        String getPhysicalCameraId();

        long getStreamUseCase();

        Surface getSurface();

        int getSurfaceGroupId();

        List<Surface> getSurfaces();

        void removeSurface(Surface surface);

        void setDynamicRangeProfile(long j10);

        void setMirrorMode(int i10);

        void setPhysicalCameraId(String str);

        void setStreamUseCase(long j10);
    }

    public j(Surface surface) {
        this(-1, surface);
    }

    public static j wrap(Object obj) {
        if (obj == null) {
            return null;
        }
        int i10 = Build.VERSION.SDK_INT;
        a aVarG = i10 >= 33 ? o.g(j3.a(obj)) : i10 >= 28 ? n.f(j3.a(obj)) : i10 >= 26 ? m.e(j3.a(obj)) : i10 >= 24 ? l.b(j3.a(obj)) : null;
        if (aVarG == null) {
            return null;
        }
        return new j(aVarG);
    }

    public void addSurface(Surface surface) {
        this.f92a.addSurface(surface);
    }

    public void enableSurfaceSharing() {
        this.f92a.enableSurfaceSharing();
    }

    public boolean equals(Object obj) {
        if (obj instanceof j) {
            return this.f92a.equals(((j) obj).f92a);
        }
        return false;
    }

    public long getDynamicRangeProfile() {
        return this.f92a.getDynamicRangeProfile();
    }

    public int getMaxSharedSurfaceCount() {
        return this.f92a.getMaxSharedSurfaceCount();
    }

    public int getMirrorMode() {
        return this.f92a.getMirrorMode();
    }

    public String getPhysicalCameraId() {
        return this.f92a.getPhysicalCameraId();
    }

    public long getStreamUseCase() {
        return this.f92a.getStreamUseCase();
    }

    public Surface getSurface() {
        return this.f92a.getSurface();
    }

    public int getSurfaceGroupId() {
        return this.f92a.getSurfaceGroupId();
    }

    public List<Surface> getSurfaces() {
        return this.f92a.getSurfaces();
    }

    public int hashCode() {
        return this.f92a.hashCode();
    }

    public void removeSurface(Surface surface) {
        this.f92a.removeSurface(surface);
    }

    public void setDynamicRangeProfile(long j10) {
        this.f92a.setDynamicRangeProfile(j10);
    }

    public void setMirrorMode(int i10) {
        this.f92a.setMirrorMode(i10);
    }

    public void setPhysicalCameraId(String str) {
        this.f92a.setPhysicalCameraId(str);
    }

    public void setStreamUseCase(long j10) {
        this.f92a.setStreamUseCase(j10);
    }

    public Object unwrap() {
        return this.f92a.getOutputConfiguration();
    }

    public j(int i10, Surface surface) {
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 33) {
            this.f92a = new o(i10, surface);
            return;
        }
        if (i11 >= 28) {
            this.f92a = new n(i10, surface);
            return;
        }
        if (i11 >= 26) {
            this.f92a = new m(i10, surface);
        } else if (i11 >= 24) {
            this.f92a = new l(i10, surface);
        } else {
            this.f92a = new p(surface);
        }
    }

    public <T> j(Size size, Class<T> cls) {
        OutputConfiguration outputConfigurationNewOutputConfiguration = androidx.camera.camera2.internal.compat.e.newOutputConfiguration(size, cls);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 33) {
            this.f92a = o.g(outputConfigurationNewOutputConfiguration);
        } else if (i10 >= 28) {
            this.f92a = n.f(outputConfigurationNewOutputConfiguration);
        } else {
            this.f92a = m.e(outputConfigurationNewOutputConfiguration);
        }
    }

    public j(OutputConfiguration outputConfiguration) {
        this.f92a = o.g(outputConfiguration);
    }

    public j(a aVar) {
        this.f92a = aVar;
    }
}
