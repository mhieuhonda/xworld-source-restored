package k2;

import k2.a0;

/* JADX INFO: loaded from: classes.dex */
public final class c extends a0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.camera.core.processing.c0 f29840a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f29841b;

    public c(androidx.camera.core.processing.c0 c0Var, int i10) {
        if (c0Var == null) {
            throw new NullPointerException("Null packet");
        }
        this.f29840a = c0Var;
        this.f29841b = i10;
    }

    @Override // k2.a0.a
    public int a() {
        return this.f29841b;
    }

    @Override // k2.a0.a
    public androidx.camera.core.processing.c0 b() {
        return this.f29840a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a0.a) {
            a0.a aVar = (a0.a) obj;
            if (this.f29840a.equals(aVar.b()) && this.f29841b == aVar.a()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f29840a.hashCode() ^ 1000003) * 1000003) ^ this.f29841b;
    }

    public String toString() {
        return "In{packet=" + this.f29840a + ", jpegQuality=" + this.f29841b + "}";
    }
}
