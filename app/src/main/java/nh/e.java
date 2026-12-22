package nh;

/* JADX INFO: loaded from: classes7.dex */
public class e extends b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f33956c;

    public e(d dVar, byte[] bArr) {
        super(true, dVar);
        this.f33956c = org.bouncycastle.util.a.clone(bArr);
    }

    public byte[] getEncoded() {
        return org.bouncycastle.util.a.clone(this.f33956c);
    }

    public byte[] getPrivateKey() {
        return org.bouncycastle.util.a.clone(this.f33956c);
    }
}
