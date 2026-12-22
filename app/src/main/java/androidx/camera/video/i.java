package androidx.camera.video;

import android.util.Size;
import androidx.camera.video.w;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class i extends w.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3604d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3605e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f3606f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f3607g;

    public i(int i10, int i11, String str, List list) {
        this.f3604d = i10;
        this.f3605e = i11;
        if (str == null) {
            throw new NullPointerException("Null name");
        }
        this.f3606f = str;
        if (list == null) {
            throw new NullPointerException("Null typicalSizes");
        }
        this.f3607g = list;
    }

    @Override // androidx.camera.video.w.b
    public int b() {
        return this.f3605e;
    }

    @Override // androidx.camera.video.w.b
    public int c() {
        return this.f3604d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof w.b) {
            w.b bVar = (w.b) obj;
            if (this.f3604d == bVar.c() && this.f3605e == bVar.b() && this.f3606f.equals(bVar.getName()) && this.f3607g.equals(bVar.getTypicalSizes())) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.camera.video.w.b
    public String getName() {
        return this.f3606f;
    }

    @Override // androidx.camera.video.w.b
    public List<Size> getTypicalSizes() {
        return this.f3607g;
    }

    public int hashCode() {
        return ((((((this.f3604d ^ 1000003) * 1000003) ^ this.f3605e) * 1000003) ^ this.f3606f.hashCode()) * 1000003) ^ this.f3607g.hashCode();
    }

    public String toString() {
        return "ConstantQuality{value=" + this.f3604d + ", highSpeedValue=" + this.f3605e + ", name=" + this.f3606f + ", typicalSizes=" + this.f3607g + "}";
    }
}
