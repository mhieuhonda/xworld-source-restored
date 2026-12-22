package androidx.camera.core.impl;

import android.util.Range;
import android.util.Size;
import androidx.camera.core.impl.UseCaseConfigFactory;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class g extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SurfaceConfig f2712a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2713b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Size f2714c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.camera.core.p0 f2715d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f2716e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Config f2717f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f2718g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Range f2719h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f2720i;

    public g(SurfaceConfig surfaceConfig, int i10, Size size, androidx.camera.core.p0 p0Var, List list, Config config, int i11, Range range, boolean z10) {
        if (surfaceConfig == null) {
            throw new NullPointerException("Null surfaceConfig");
        }
        this.f2712a = surfaceConfig;
        this.f2713b = i10;
        if (size == null) {
            throw new NullPointerException("Null size");
        }
        this.f2714c = size;
        if (p0Var == null) {
            throw new NullPointerException("Null dynamicRange");
        }
        this.f2715d = p0Var;
        if (list == null) {
            throw new NullPointerException("Null captureTypes");
        }
        this.f2716e = list;
        this.f2717f = config;
        this.f2718g = i11;
        if (range == null) {
            throw new NullPointerException("Null targetFrameRate");
        }
        this.f2719h = range;
        this.f2720i = z10;
    }

    public boolean equals(Object obj) {
        Config config;
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (this.f2712a.equals(fVar.getSurfaceConfig()) && this.f2713b == fVar.getImageFormat() && this.f2714c.equals(fVar.getSize()) && this.f2715d.equals(fVar.getDynamicRange()) && this.f2716e.equals(fVar.getCaptureTypes()) && ((config = this.f2717f) != null ? config.equals(fVar.getImplementationOptions()) : fVar.getImplementationOptions() == null) && this.f2718g == fVar.getSessionType() && this.f2719h.equals(fVar.getTargetFrameRate()) && this.f2720i == fVar.isStrictFrameRateRequired()) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.camera.core.impl.f
    public List<UseCaseConfigFactory.CaptureType> getCaptureTypes() {
        return this.f2716e;
    }

    @Override // androidx.camera.core.impl.f
    public androidx.camera.core.p0 getDynamicRange() {
        return this.f2715d;
    }

    @Override // androidx.camera.core.impl.f
    public int getImageFormat() {
        return this.f2713b;
    }

    @Override // androidx.camera.core.impl.f
    public Config getImplementationOptions() {
        return this.f2717f;
    }

    @Override // androidx.camera.core.impl.f
    public int getSessionType() {
        return this.f2718g;
    }

    @Override // androidx.camera.core.impl.f
    public Size getSize() {
        return this.f2714c;
    }

    @Override // androidx.camera.core.impl.f
    public SurfaceConfig getSurfaceConfig() {
        return this.f2712a;
    }

    @Override // androidx.camera.core.impl.f
    public Range<Integer> getTargetFrameRate() {
        return this.f2719h;
    }

    public int hashCode() {
        int iHashCode = (((((((((this.f2712a.hashCode() ^ 1000003) * 1000003) ^ this.f2713b) * 1000003) ^ this.f2714c.hashCode()) * 1000003) ^ this.f2715d.hashCode()) * 1000003) ^ this.f2716e.hashCode()) * 1000003;
        Config config = this.f2717f;
        return ((((((iHashCode ^ (config == null ? 0 : config.hashCode())) * 1000003) ^ this.f2718g) * 1000003) ^ this.f2719h.hashCode()) * 1000003) ^ (this.f2720i ? 1231 : 1237);
    }

    @Override // androidx.camera.core.impl.f
    public boolean isStrictFrameRateRequired() {
        return this.f2720i;
    }

    public String toString() {
        return "AttachedSurfaceInfo{surfaceConfig=" + this.f2712a + ", imageFormat=" + this.f2713b + ", size=" + this.f2714c + ", dynamicRange=" + this.f2715d + ", captureTypes=" + this.f2716e + ", implementationOptions=" + this.f2717f + ", sessionType=" + this.f2718g + ", targetFrameRate=" + this.f2719h + ", strictFrameRateRequired=" + this.f2720i + "}";
    }
}
