package eg;

/* JADX INFO: loaded from: classes7.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f24470a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f24471b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f24472c;

    public m(byte[] bArr, int i10) {
        this(bArr, i10, -1);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        if (mVar.f24472c != this.f24472c) {
            return false;
        }
        return org.bouncycastle.util.a.areEqual(this.f24471b, mVar.f24471b);
    }

    public int getCounter() {
        return this.f24472c;
    }

    public byte[] getSeed() {
        return org.bouncycastle.util.a.clone(this.f24471b);
    }

    public int getUsageIndex() {
        return this.f24470a;
    }

    public int hashCode() {
        return this.f24472c ^ org.bouncycastle.util.a.hashCode(this.f24471b);
    }

    public m(byte[] bArr, int i10, int i11) {
        this.f24471b = org.bouncycastle.util.a.clone(bArr);
        this.f24472c = i10;
        this.f24470a = i11;
    }
}
