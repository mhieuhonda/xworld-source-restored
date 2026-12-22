package androidx.camera.core.impl;

import androidx.camera.core.impl.SessionConfig;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class n extends SessionConfig.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DeferrableSurface f2781a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f2782b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f2783c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2784d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2785e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.camera.core.p0 f2786f;

    public static final class b extends SessionConfig.f.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public DeferrableSurface f2787a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public List f2788b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f2789c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Integer f2790d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Integer f2791e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public androidx.camera.core.p0 f2792f;

        @Override // androidx.camera.core.impl.SessionConfig.f.a
        public SessionConfig.f build() {
            String str = "";
            if (this.f2787a == null) {
                str = " surface";
            }
            if (this.f2788b == null) {
                str = str + " sharedSurfaces";
            }
            if (this.f2790d == null) {
                str = str + " mirrorMode";
            }
            if (this.f2791e == null) {
                str = str + " surfaceGroupId";
            }
            if (this.f2792f == null) {
                str = str + " dynamicRange";
            }
            if (str.isEmpty()) {
                return new n(this.f2787a, this.f2788b, this.f2789c, this.f2790d.intValue(), this.f2791e.intValue(), this.f2792f);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // androidx.camera.core.impl.SessionConfig.f.a
        public SessionConfig.f.a setDynamicRange(androidx.camera.core.p0 p0Var) {
            if (p0Var == null) {
                throw new NullPointerException("Null dynamicRange");
            }
            this.f2792f = p0Var;
            return this;
        }

        @Override // androidx.camera.core.impl.SessionConfig.f.a
        public SessionConfig.f.a setMirrorMode(int i10) {
            this.f2790d = Integer.valueOf(i10);
            return this;
        }

        @Override // androidx.camera.core.impl.SessionConfig.f.a
        public SessionConfig.f.a setPhysicalCameraId(String str) {
            this.f2789c = str;
            return this;
        }

        @Override // androidx.camera.core.impl.SessionConfig.f.a
        public SessionConfig.f.a setSharedSurfaces(List<DeferrableSurface> list) {
            if (list == null) {
                throw new NullPointerException("Null sharedSurfaces");
            }
            this.f2788b = list;
            return this;
        }

        @Override // androidx.camera.core.impl.SessionConfig.f.a
        public SessionConfig.f.a setSurface(DeferrableSurface deferrableSurface) {
            if (deferrableSurface == null) {
                throw new NullPointerException("Null surface");
            }
            this.f2787a = deferrableSurface;
            return this;
        }

        @Override // androidx.camera.core.impl.SessionConfig.f.a
        public SessionConfig.f.a setSurfaceGroupId(int i10) {
            this.f2791e = Integer.valueOf(i10);
            return this;
        }
    }

    public boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof SessionConfig.f) {
            SessionConfig.f fVar = (SessionConfig.f) obj;
            if (this.f2781a.equals(fVar.getSurface()) && this.f2782b.equals(fVar.getSharedSurfaces()) && ((str = this.f2783c) != null ? str.equals(fVar.getPhysicalCameraId()) : fVar.getPhysicalCameraId() == null) && this.f2784d == fVar.getMirrorMode() && this.f2785e == fVar.getSurfaceGroupId() && this.f2786f.equals(fVar.getDynamicRange())) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.camera.core.impl.SessionConfig.f
    public androidx.camera.core.p0 getDynamicRange() {
        return this.f2786f;
    }

    @Override // androidx.camera.core.impl.SessionConfig.f
    public int getMirrorMode() {
        return this.f2784d;
    }

    @Override // androidx.camera.core.impl.SessionConfig.f
    public String getPhysicalCameraId() {
        return this.f2783c;
    }

    @Override // androidx.camera.core.impl.SessionConfig.f
    public List<DeferrableSurface> getSharedSurfaces() {
        return this.f2782b;
    }

    @Override // androidx.camera.core.impl.SessionConfig.f
    public DeferrableSurface getSurface() {
        return this.f2781a;
    }

    @Override // androidx.camera.core.impl.SessionConfig.f
    public int getSurfaceGroupId() {
        return this.f2785e;
    }

    public int hashCode() {
        int iHashCode = (((this.f2781a.hashCode() ^ 1000003) * 1000003) ^ this.f2782b.hashCode()) * 1000003;
        String str = this.f2783c;
        return ((((((iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ this.f2784d) * 1000003) ^ this.f2785e) * 1000003) ^ this.f2786f.hashCode();
    }

    public String toString() {
        return "OutputConfig{surface=" + this.f2781a + ", sharedSurfaces=" + this.f2782b + ", physicalCameraId=" + this.f2783c + ", mirrorMode=" + this.f2784d + ", surfaceGroupId=" + this.f2785e + ", dynamicRange=" + this.f2786f + "}";
    }

    public n(DeferrableSurface deferrableSurface, List list, String str, int i10, int i11, androidx.camera.core.p0 p0Var) {
        this.f2781a = deferrableSurface;
        this.f2782b = list;
        this.f2783c = str;
        this.f2784d = i10;
        this.f2785e = i11;
        this.f2786f = p0Var;
    }
}
