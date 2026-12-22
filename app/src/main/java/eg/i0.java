package eg;

/* JADX INFO: loaded from: classes7.dex */
public class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f24451a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f24452b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f24453c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f24454d;

    public i0(int i10, int i11) {
        this.f24451a = i10;
        this.f24452b = i11;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof i0)) {
            return false;
        }
        i0 i0Var = (i0) obj;
        return i0Var.f24452b == this.f24452b && i0Var.f24451a == this.f24451a && i0Var.f24454d == this.f24454d && i0Var.f24453c == this.f24453c;
    }

    public int getC() {
        return this.f24452b;
    }

    public long getCL() {
        return this.f24454d;
    }

    public int getX0() {
        return this.f24451a;
    }

    public long getX0L() {
        return this.f24453c;
    }

    public int hashCode() {
        int i10 = this.f24451a ^ this.f24452b;
        long j10 = this.f24453c;
        int i11 = (i10 ^ ((int) j10)) ^ ((int) (j10 >> 32));
        long j11 = this.f24454d;
        return (i11 ^ ((int) j11)) ^ ((int) (j11 >> 32));
    }

    public i0(long j10, long j11) {
        this.f24453c = j10;
        this.f24454d = j11;
    }
}
