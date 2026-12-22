package org.bouncycastle.pqc.crypto.hqc;

/* JADX INFO: loaded from: classes7.dex */
public class h extends e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f35902c;

    public h(f fVar, byte[] bArr) {
        super(true, fVar);
        this.f35902c = org.bouncycastle.util.a.clone(bArr);
    }

    public byte[] getEncoded() {
        return getPublicKey();
    }

    public byte[] getPublicKey() {
        return org.bouncycastle.util.a.clone(this.f35902c);
    }
}
