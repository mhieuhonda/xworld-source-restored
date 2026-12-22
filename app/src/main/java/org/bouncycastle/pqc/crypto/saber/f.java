package org.bouncycastle.pqc.crypto.saber;

/* JADX INFO: loaded from: classes7.dex */
public class f extends c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f36087c;

    public f(d dVar, byte[] bArr) {
        super(false, dVar);
        this.f36087c = org.bouncycastle.util.a.clone(bArr);
    }

    public byte[] getEncoded() {
        return getPublicKey();
    }

    public byte[] getPublicKey() {
        return org.bouncycastle.util.a.clone(this.f36087c);
    }
}
