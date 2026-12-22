package org.bouncycastle.pqc.crypto.saber;

/* JADX INFO: loaded from: classes7.dex */
public class e extends c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f36086c;

    public e(d dVar, byte[] bArr) {
        super(true, dVar);
        this.f36086c = org.bouncycastle.util.a.clone(bArr);
    }

    public byte[] getEncoded() {
        return org.bouncycastle.util.a.clone(this.f36086c);
    }

    public byte[] getPrivateKey() {
        return org.bouncycastle.util.a.clone(this.f36086c);
    }
}
