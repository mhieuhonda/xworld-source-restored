package org.bouncycastle.pqc.crypto.hqc;

/* JADX INFO: loaded from: classes7.dex */
public class g extends e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f35901c;

    public g(f fVar, byte[] bArr) {
        super(true, fVar);
        this.f35901c = org.bouncycastle.util.a.clone(bArr);
    }

    public byte[] getEncoded() {
        return org.bouncycastle.util.a.clone(this.f35901c);
    }

    public byte[] getPrivateKey() {
        return org.bouncycastle.util.a.clone(this.f35901c);
    }
}
