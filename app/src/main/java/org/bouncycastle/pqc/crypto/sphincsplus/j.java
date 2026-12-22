package org.bouncycastle.pqc.crypto.sphincsplus;

/* JADX INFO: loaded from: classes7.dex */
public class j extends h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f36157c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f36158d;

    public j(i iVar, byte[] bArr) {
        super(true, iVar);
        int iA = iVar.a();
        int i10 = iA * 4;
        if (bArr.length != i10) {
            throw new IllegalArgumentException("private key encoding does not match parameters");
        }
        int i11 = iA * 2;
        this.f36157c = new e(org.bouncycastle.util.a.copyOfRange(bArr, 0, iA), org.bouncycastle.util.a.copyOfRange(bArr, iA, i11));
        int i12 = iA * 3;
        this.f36158d = new d(org.bouncycastle.util.a.copyOfRange(bArr, i11, i12), org.bouncycastle.util.a.copyOfRange(bArr, i12, i10));
    }

    public byte[] getEncoded() {
        e eVar = this.f36157c;
        byte[] bArr = eVar.f36103a;
        byte[] bArr2 = eVar.f36104b;
        d dVar = this.f36158d;
        return org.bouncycastle.util.a.concatenate(new byte[][]{bArr, bArr2, dVar.f36101a, dVar.f36102b});
    }

    public byte[] getEncodedPublicKey() {
        d dVar = this.f36158d;
        return org.bouncycastle.util.a.concatenate(dVar.f36101a, dVar.f36102b);
    }

    public byte[] getPrf() {
        return org.bouncycastle.util.a.clone(this.f36157c.f36104b);
    }

    public byte[] getPublicKey() {
        d dVar = this.f36158d;
        return org.bouncycastle.util.a.concatenate(dVar.f36101a, dVar.f36102b);
    }

    public byte[] getPublicSeed() {
        return org.bouncycastle.util.a.clone(this.f36158d.f36101a);
    }

    public byte[] getRoot() {
        return org.bouncycastle.util.a.clone(this.f36158d.f36102b);
    }

    public byte[] getSeed() {
        return org.bouncycastle.util.a.clone(this.f36157c.f36103a);
    }

    public j(i iVar, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        super(true, iVar);
        this.f36157c = new e(bArr, bArr2);
        this.f36158d = new d(bArr3, bArr4);
    }
}
