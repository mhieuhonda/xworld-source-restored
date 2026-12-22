package eg;

/* JADX INFO: loaded from: classes7.dex */
public class a0 extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b0 f24421b;

    public a0(boolean z10, b0 b0Var) {
        super(z10);
        this.f24421b = b0Var;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a0)) {
            return false;
        }
        b0 b0Var = this.f24421b;
        b0 parameters = ((a0) obj).getParameters();
        return b0Var == null ? parameters == null : b0Var.equals(parameters);
    }

    public b0 getParameters() {
        return this.f24421b;
    }

    public int hashCode() {
        b0 b0Var = this.f24421b;
        if (b0Var != null) {
            return b0Var.hashCode();
        }
        return 0;
    }
}
