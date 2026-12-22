package nh;

/* JADX INFO: loaded from: classes7.dex */
public class f extends b {
    public byte[] publicKey;

    public f(d dVar, byte[] bArr) {
        super(false, dVar);
        this.publicKey = org.bouncycastle.util.a.clone(bArr);
    }

    public byte[] getEncoded() {
        return getPublicKey();
    }

    public byte[] getPublicKey() {
        return org.bouncycastle.util.a.clone(this.publicKey);
    }
}
