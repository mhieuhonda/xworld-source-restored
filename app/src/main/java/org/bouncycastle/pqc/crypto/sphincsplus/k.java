package org.bouncycastle.pqc.crypto.sphincsplus;

/* JADX INFO: loaded from: classes7.dex */
public class k extends h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f36159c;

    public k(i iVar, byte[] bArr) {
        super(false, iVar);
        int iA = iVar.a();
        int i10 = iA * 2;
        if (bArr.length != i10) {
            throw new IllegalArgumentException("public key encoding does not match parameters");
        }
        this.f36159c = new d(org.bouncycastle.util.a.copyOfRange(bArr, 0, iA), org.bouncycastle.util.a.copyOfRange(bArr, iA, i10));
    }

    public byte[] getEncoded() {
        d dVar = this.f36159c;
        return org.bouncycastle.util.a.concatenate(dVar.f36101a, dVar.f36102b);
    }

    public byte[] getRoot() {
        return org.bouncycastle.util.a.clone(this.f36159c.f36102b);
    }

    public byte[] getSeed() {
        return org.bouncycastle.util.a.clone(this.f36159c.f36101a);
    }
}
