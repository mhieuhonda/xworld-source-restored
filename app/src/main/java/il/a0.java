package il;

/* JADX INFO: loaded from: classes7.dex */
public class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25714a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f25715b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f25716c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f25717d;

    public a0(int i10, int i11) {
        this.f25714a = i10;
        this.f25715b = i11;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) obj;
        return a0Var.f25715b == this.f25715b && a0Var.f25714a == this.f25714a && a0Var.f25717d == this.f25717d && a0Var.f25716c == this.f25716c;
    }

    public int getC() {
        return this.f25715b;
    }

    public long getCL() {
        return this.f25717d;
    }

    public int getX0() {
        return this.f25714a;
    }

    public long getX0L() {
        return this.f25716c;
    }

    public int hashCode() {
        int i10 = this.f25714a ^ this.f25715b;
        long j10 = this.f25716c;
        int i11 = (i10 ^ ((int) j10)) ^ ((int) (j10 >> 32));
        long j11 = this.f25717d;
        return (i11 ^ ((int) j11)) ^ ((int) (j11 >> 32));
    }

    public a0(long j10, long j11) {
        this.f25716c = j10;
        this.f25717d = j11;
    }
}
