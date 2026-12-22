package androidx.camera.video;

import androidx.camera.video.o;

/* JADX INFO: loaded from: classes.dex */
public final class e extends o.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w f3579b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3580c;

    public e(w wVar, int i10) {
        if (wVar == null) {
            throw new NullPointerException("Null fallbackQuality");
        }
        this.f3579b = wVar;
        this.f3580c = i10;
    }

    @Override // androidx.camera.video.o.b
    public w a() {
        return this.f3579b;
    }

    @Override // androidx.camera.video.o.b
    public int b() {
        return this.f3580c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof o.b) {
            o.b bVar = (o.b) obj;
            if (this.f3579b.equals(bVar.a()) && this.f3580c == bVar.b()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f3579b.hashCode() ^ 1000003) * 1000003) ^ this.f3580c;
    }

    public String toString() {
        return "RuleStrategy{fallbackQuality=" + this.f3579b + ", fallbackRule=" + this.f3580c + "}";
    }
}
