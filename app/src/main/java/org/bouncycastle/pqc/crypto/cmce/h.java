package org.bouncycastle.pqc.crypto.cmce;

/* JADX INFO: loaded from: classes7.dex */
public class h extends e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f35851c;

    public h(f fVar, byte[] bArr) {
        super(false, fVar);
        this.f35851c = org.bouncycastle.util.a.clone(bArr);
    }

    public byte[] getEncoded() {
        return getPublicKey();
    }

    public byte[] getPublicKey() {
        return org.bouncycastle.util.a.clone(this.f35851c);
    }
}
