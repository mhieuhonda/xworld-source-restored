package a2;

import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;
import j$.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class n extends m {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final OutputConfiguration f100a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f101b = 1;

        public a(OutputConfiguration outputConfiguration) {
            this.f100a = outputConfiguration;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Objects.equals(this.f100a, aVar.f100a) && this.f101b == aVar.f101b;
        }

        public int hashCode() {
            int iHashCode = this.f100a.hashCode() ^ 31;
            return k.a(this.f101b) ^ ((iHashCode << 5) - iHashCode);
        }
    }

    public n(int i10, Surface surface) {
        this(new a(new OutputConfiguration(i10, surface)));
    }

    public static n f(OutputConfiguration outputConfiguration) {
        return new n(new a(outputConfiguration));
    }

    @Override // a2.m, a2.l, a2.p, a2.j.a
    public long getDynamicRangeProfile() {
        return ((a) this.f102a).f101b;
    }

    @Override // a2.m, a2.p, a2.j.a
    public int getMaxSharedSurfaceCount() {
        return ((OutputConfiguration) getOutputConfiguration()).getMaxSharedSurfaceCount();
    }

    @Override // a2.m, a2.l, a2.p, a2.j.a
    public Object getOutputConfiguration() {
        androidx.core.util.i.checkArgument(this.f102a instanceof a);
        return ((a) this.f102a).f100a;
    }

    @Override // a2.m, a2.l, a2.p, a2.j.a
    public String getPhysicalCameraId() {
        return null;
    }

    @Override // a2.m, a2.p, a2.j.a
    public void removeSurface(Surface surface) {
        ((OutputConfiguration) getOutputConfiguration()).removeSurface(surface);
    }

    @Override // a2.m, a2.l, a2.p, a2.j.a
    public void setDynamicRangeProfile(long j10) {
        ((a) this.f102a).f101b = j10;
    }

    @Override // a2.m, a2.l, a2.p, a2.j.a
    public void setPhysicalCameraId(String str) {
        ((OutputConfiguration) getOutputConfiguration()).setPhysicalCameraId(str);
    }

    public n(Object obj) {
        super(obj);
    }
}
