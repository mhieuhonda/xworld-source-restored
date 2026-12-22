package a2;

import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;
import androidx.camera.core.e2;
import j$.util.Objects;
import java.lang.reflect.Field;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class m extends l {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final OutputConfiguration f97a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f98b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f99c = 1;

        public a(OutputConfiguration outputConfiguration) {
            this.f97a = outputConfiguration;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Objects.equals(this.f97a, aVar.f97a) && this.f99c == aVar.f99c && Objects.equals(this.f98b, aVar.f98b);
        }

        public int hashCode() {
            int iHashCode = this.f97a.hashCode() ^ 31;
            int i10 = (iHashCode << 5) - iHashCode;
            String str = this.f98b;
            int iHashCode2 = (str == null ? 0 : str.hashCode()) ^ i10;
            return k.a(this.f99c) ^ ((iHashCode2 << 5) - iHashCode2);
        }
    }

    public m(int i10, Surface surface) {
        this(new a(new OutputConfiguration(i10, surface)));
    }

    public static int c() throws NoSuchFieldException {
        Field declaredField = OutputConfiguration.class.getDeclaredField("MAX_SURFACES_COUNT");
        declaredField.setAccessible(true);
        return declaredField.getInt(null);
    }

    public static List d(OutputConfiguration outputConfiguration) throws NoSuchFieldException {
        Field declaredField = OutputConfiguration.class.getDeclaredField("mSurfaces");
        declaredField.setAccessible(true);
        return (List) declaredField.get(outputConfiguration);
    }

    public static m e(OutputConfiguration outputConfiguration) {
        return new m(new a(outputConfiguration));
    }

    @Override // a2.l, a2.p
    public final boolean a() {
        throw new AssertionError("isSurfaceSharingEnabled() should not be called on API >= 26");
    }

    @Override // a2.p, a2.j.a
    public void addSurface(Surface surface) {
        ((OutputConfiguration) getOutputConfiguration()).addSurface(surface);
    }

    @Override // a2.l, a2.p, a2.j.a
    public void enableSurfaceSharing() {
        ((OutputConfiguration) getOutputConfiguration()).enableSurfaceSharing();
    }

    @Override // a2.l, a2.p, a2.j.a
    public long getDynamicRangeProfile() {
        return ((a) this.f102a).f99c;
    }

    @Override // a2.p, a2.j.a
    public int getMaxSharedSurfaceCount() {
        try {
            return c();
        } catch (IllegalAccessException | NoSuchFieldException e10) {
            e2.e("OutputConfigCompat", "Unable to retrieve max shared surface count.", e10);
            return super.getMaxSharedSurfaceCount();
        }
    }

    @Override // a2.l, a2.p, a2.j.a
    public Object getOutputConfiguration() {
        androidx.core.util.i.checkArgument(this.f102a instanceof a);
        return ((a) this.f102a).f97a;
    }

    @Override // a2.l, a2.p, a2.j.a
    public String getPhysicalCameraId() {
        return ((a) this.f102a).f98b;
    }

    @Override // a2.l, a2.p, a2.j.a
    public List<Surface> getSurfaces() {
        return ((OutputConfiguration) getOutputConfiguration()).getSurfaces();
    }

    @Override // a2.p, a2.j.a
    public void removeSurface(Surface surface) {
        if (getSurface() == surface) {
            throw new IllegalArgumentException("Cannot remove surface associated with this output configuration");
        }
        try {
            if (d((OutputConfiguration) getOutputConfiguration()).remove(surface)) {
            } else {
                throw new IllegalArgumentException("Surface is not part of this output configuration");
            }
        } catch (IllegalAccessException | NoSuchFieldException e10) {
            e2.e("OutputConfigCompat", "Unable to remove surface from this output configuration.", e10);
        }
    }

    @Override // a2.l, a2.p, a2.j.a
    public void setDynamicRangeProfile(long j10) {
        ((a) this.f102a).f99c = j10;
    }

    @Override // a2.l, a2.p, a2.j.a
    public void setPhysicalCameraId(String str) {
        ((a) this.f102a).f98b = str;
    }

    public m(Object obj) {
        super(obj);
    }
}
