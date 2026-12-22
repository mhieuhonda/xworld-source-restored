package eg;

/* JADX INFO: loaded from: classes7.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f24447a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f24448b;

    public h(byte[] bArr, int i10) {
        this.f24447a = org.bouncycastle.util.a.clone(bArr);
        this.f24448b = i10;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        if (hVar.f24448b != this.f24448b) {
            return false;
        }
        return org.bouncycastle.util.a.areEqual(this.f24447a, hVar.f24447a);
    }

    public int getCounter() {
        return this.f24448b;
    }

    public byte[] getSeed() {
        return org.bouncycastle.util.a.clone(this.f24447a);
    }

    public int hashCode() {
        return this.f24448b ^ org.bouncycastle.util.a.hashCode(this.f24447a);
    }
}
