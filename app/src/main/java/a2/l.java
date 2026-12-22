package a2;

import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;
import j$.util.Objects;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class l extends p {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final OutputConfiguration f93a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f94b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f95c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f96d = 1;

        public a(OutputConfiguration outputConfiguration) {
            this.f93a = outputConfiguration;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Objects.equals(this.f93a, aVar.f93a) && this.f95c == aVar.f95c && this.f96d == aVar.f96d && Objects.equals(this.f94b, aVar.f94b);
        }

        public int hashCode() {
            int iHashCode = this.f93a.hashCode() ^ 31;
            int i10 = (this.f95c ? 1 : 0) ^ ((iHashCode << 5) - iHashCode);
            int i11 = (i10 << 5) - i10;
            String str = this.f94b;
            int iHashCode2 = (str == null ? 0 : str.hashCode()) ^ i11;
            return k.a(this.f96d) ^ ((iHashCode2 << 5) - iHashCode2);
        }
    }

    public l(int i10, Surface surface) {
        this(new a(new OutputConfiguration(i10, surface)));
    }

    public static l b(OutputConfiguration outputConfiguration) {
        return new l(new a(outputConfiguration));
    }

    @Override // a2.p
    public boolean a() {
        return ((a) this.f102a).f95c;
    }

    @Override // a2.p, a2.j.a
    public void enableSurfaceSharing() {
        ((a) this.f102a).f95c = true;
    }

    @Override // a2.p, a2.j.a
    public long getDynamicRangeProfile() {
        return ((a) this.f102a).f96d;
    }

    @Override // a2.p, a2.j.a
    public Object getOutputConfiguration() {
        androidx.core.util.i.checkArgument(this.f102a instanceof a);
        return ((a) this.f102a).f93a;
    }

    @Override // a2.p, a2.j.a
    public String getPhysicalCameraId() {
        return ((a) this.f102a).f94b;
    }

    @Override // a2.p, a2.j.a
    public Surface getSurface() {
        return ((OutputConfiguration) getOutputConfiguration()).getSurface();
    }

    @Override // a2.p, a2.j.a
    public int getSurfaceGroupId() {
        return ((OutputConfiguration) getOutputConfiguration()).getSurfaceGroupId();
    }

    @Override // a2.p, a2.j.a
    public List<Surface> getSurfaces() {
        return Collections.singletonList(getSurface());
    }

    @Override // a2.p, a2.j.a
    public void setDynamicRangeProfile(long j10) {
        ((a) this.f102a).f96d = j10;
    }

    @Override // a2.p, a2.j.a
    public void setPhysicalCameraId(String str) {
        ((a) this.f102a).f94b = str;
    }

    public l(Object obj) {
        super(obj);
    }
}
