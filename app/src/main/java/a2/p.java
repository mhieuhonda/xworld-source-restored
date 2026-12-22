package a2;

import a2.j;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.e2;
import j$.util.Objects;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class p implements j.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f102a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List f103a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Size f104b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f105c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f106d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public String f107e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f108f = false;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public long f109g = 1;

        public a(Surface surface) {
            androidx.core.util.i.checkNotNull(surface, "Surface must not be null");
            this.f103a = Collections.singletonList(surface);
            this.f104b = c(surface);
            this.f105c = a(surface);
            this.f106d = b(surface);
        }

        public static int a(Surface surface) {
            try {
                return ((Integer) Class.forName("android.hardware.camera2.legacy.LegacyCameraDevice").getDeclaredMethod("detectSurfaceType", Surface.class).invoke(null, surface)).intValue();
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e10) {
                e2.e("OutputConfigCompat", "Unable to retrieve surface format.", e10);
                return 0;
            }
        }

        public static int b(Surface surface) {
            try {
                return ((Integer) Surface.class.getDeclaredMethod("getGenerationId", null).invoke(surface, null)).intValue();
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e10) {
                e2.e("OutputConfigCompat", "Unable to retrieve surface generation id.", e10);
                return -1;
            }
        }

        public static Size c(Surface surface) {
            try {
                Method declaredMethod = Class.forName("android.hardware.camera2.legacy.LegacyCameraDevice").getDeclaredMethod("getSurfaceSize", Surface.class);
                declaredMethod.setAccessible(true);
                return (Size) declaredMethod.invoke(null, surface);
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e10) {
                e2.e("OutputConfigCompat", "Unable to retrieve surface size.", e10);
                return null;
            }
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (!this.f104b.equals(aVar.f104b) || this.f105c != aVar.f105c || this.f106d != aVar.f106d || this.f108f != aVar.f108f || this.f109g != aVar.f109g || !Objects.equals(this.f107e, aVar.f107e)) {
                return false;
            }
            int iMin = Math.min(this.f103a.size(), aVar.f103a.size());
            for (int i10 = 0; i10 < iMin; i10++) {
                if (this.f103a.get(i10) != aVar.f103a.get(i10)) {
                    return false;
                }
            }
            return true;
        }

        public int hashCode() {
            int iHashCode = this.f103a.hashCode() ^ 31;
            int i10 = this.f106d ^ ((iHashCode << 5) - iHashCode);
            int iHashCode2 = this.f104b.hashCode() ^ ((i10 << 5) - i10);
            int i11 = this.f105c ^ ((iHashCode2 << 5) - iHashCode2);
            int i12 = (this.f108f ? 1 : 0) ^ ((i11 << 5) - i11);
            int i13 = (i12 << 5) - i12;
            String str = this.f107e;
            int iHashCode3 = (str == null ? 0 : str.hashCode()) ^ i13;
            return k.a(this.f109g) ^ ((iHashCode3 << 5) - iHashCode3);
        }
    }

    public p(Surface surface) {
        this.f102a = new a(surface);
    }

    public boolean a() {
        return ((a) this.f102a).f108f;
    }

    @Override // a2.j.a
    public void addSurface(Surface surface) {
        androidx.core.util.i.checkNotNull(surface, "Surface must not be null");
        if (getSurface() == surface) {
            throw new IllegalStateException("Surface is already added!");
        }
        if (!a()) {
            throw new IllegalStateException("Cannot have 2 surfaces for a non-sharing configuration");
        }
        throw new IllegalArgumentException("Exceeds maximum number of surfaces");
    }

    @Override // a2.j.a
    public void enableSurfaceSharing() {
        ((a) this.f102a).f108f = true;
    }

    public boolean equals(Object obj) {
        if (obj instanceof p) {
            return Objects.equals(this.f102a, ((p) obj).f102a);
        }
        return false;
    }

    @Override // a2.j.a
    public long getDynamicRangeProfile() {
        return ((a) this.f102a).f109g;
    }

    @Override // a2.j.a
    public int getMaxSharedSurfaceCount() {
        return 1;
    }

    @Override // a2.j.a
    public int getMirrorMode() {
        return 0;
    }

    @Override // a2.j.a
    public Object getOutputConfiguration() {
        return null;
    }

    @Override // a2.j.a
    public String getPhysicalCameraId() {
        return ((a) this.f102a).f107e;
    }

    @Override // a2.j.a
    public long getStreamUseCase() {
        return -1L;
    }

    @Override // a2.j.a
    public Surface getSurface() {
        List list = ((a) this.f102a).f103a;
        if (list.size() == 0) {
            return null;
        }
        return (Surface) list.get(0);
    }

    @Override // a2.j.a
    public int getSurfaceGroupId() {
        return -1;
    }

    @Override // a2.j.a
    public List<Surface> getSurfaces() {
        return ((a) this.f102a).f103a;
    }

    public int hashCode() {
        return this.f102a.hashCode();
    }

    @Override // a2.j.a
    public void removeSurface(Surface surface) {
        if (getSurface() != surface) {
            throw new IllegalArgumentException("Surface is not part of this output configuration");
        }
        throw new IllegalArgumentException("Cannot remove surface associated with this output configuration");
    }

    @Override // a2.j.a
    public void setDynamicRangeProfile(long j10) {
        ((a) this.f102a).f109g = j10;
    }

    @Override // a2.j.a
    public void setPhysicalCameraId(String str) {
        ((a) this.f102a).f107e = str;
    }

    public p(Object obj) {
        this.f102a = obj;
    }

    @Override // a2.j.a
    public void setMirrorMode(int i10) {
    }

    @Override // a2.j.a
    public void setStreamUseCase(long j10) {
    }
}
