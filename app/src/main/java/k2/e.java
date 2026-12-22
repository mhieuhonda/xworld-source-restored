package k2;

import android.util.Size;

/* JADX INFO: loaded from: classes.dex */
public final class e extends j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Size f29853a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f29854b;

    public e(Size size, int i10) {
        if (size == null) {
            throw new NullPointerException("Null resolution");
        }
        this.f29853a = size;
        this.f29854b = i10;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof j0) {
            j0 j0Var = (j0) obj;
            if (this.f29853a.equals(j0Var.getResolution()) && this.f29854b == j0Var.getInputFormat()) {
                return true;
            }
        }
        return false;
    }

    @Override // k2.j0
    public int getInputFormat() {
        return this.f29854b;
    }

    @Override // k2.j0
    public Size getResolution() {
        return this.f29853a;
    }

    public int hashCode() {
        return ((this.f29853a.hashCode() ^ 1000003) * 1000003) ^ this.f29854b;
    }

    public String toString() {
        return "PostviewSettings{resolution=" + this.f29853a + ", inputFormat=" + this.f29854b + "}";
    }
}
