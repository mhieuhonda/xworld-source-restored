package androidx.camera.video;

import androidx.camera.video.y;

/* JADX INFO: loaded from: classes.dex */
public final class h extends y.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w f3600a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3601b;

    public h(w wVar, int i10) {
        if (wVar == null) {
            throw new NullPointerException("Null quality");
        }
        this.f3600a = wVar;
        this.f3601b = i10;
    }

    @Override // androidx.camera.video.y.a
    public int a() {
        return this.f3601b;
    }

    @Override // androidx.camera.video.y.a
    public w b() {
        return this.f3600a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof y.a) {
            y.a aVar = (y.a) obj;
            if (this.f3600a.equals(aVar.b()) && this.f3601b == aVar.a()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f3600a.hashCode() ^ 1000003) * 1000003) ^ this.f3601b;
    }

    public String toString() {
        return "QualityRatio{quality=" + this.f3600a + ", aspectRatio=" + this.f3601b + "}";
    }
}
