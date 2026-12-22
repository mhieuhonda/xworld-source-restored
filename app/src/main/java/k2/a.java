package k2;

import k2.j;

/* JADX INFO: loaded from: classes.dex */
public final class a extends j.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.camera.core.processing.c0 f29829a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f29830b;

    public a(androidx.camera.core.processing.c0 c0Var, int i10) {
        if (c0Var == null) {
            throw new NullPointerException("Null packet");
        }
        this.f29829a = c0Var;
        this.f29830b = i10;
    }

    @Override // k2.j.b
    public int a() {
        return this.f29830b;
    }

    @Override // k2.j.b
    public androidx.camera.core.processing.c0 b() {
        return this.f29829a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof j.b) {
            j.b bVar = (j.b) obj;
            if (this.f29829a.equals(bVar.b()) && this.f29830b == bVar.a()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f29829a.hashCode() ^ 1000003) * 1000003) ^ this.f29830b;
    }

    public String toString() {
        return "In{packet=" + this.f29829a + ", jpegQuality=" + this.f29830b + "}";
    }
}
