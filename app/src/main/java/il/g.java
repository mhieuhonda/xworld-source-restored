package il;

/* JADX INFO: loaded from: classes7.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f25741a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f25742b;

    public g(byte[] bArr, int i10) {
        this.f25741a = bArr;
        this.f25742b = i10;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        if (gVar.f25742b != this.f25742b) {
            return false;
        }
        return org.spongycastle.util.a.areEqual(this.f25741a, gVar.f25741a);
    }

    public int getCounter() {
        return this.f25742b;
    }

    public byte[] getSeed() {
        return this.f25741a;
    }

    public int hashCode() {
        return this.f25742b ^ org.spongycastle.util.a.hashCode(this.f25741a);
    }
}
