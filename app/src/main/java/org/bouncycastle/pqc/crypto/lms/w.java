package org.bouncycastle.pqc.crypto.lms;

/* JADX INFO: loaded from: classes7.dex */
public class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f35984a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f35985b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final org.bouncycastle.crypto.o f35986c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f35987d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f35988e;

    public w(byte[] bArr, byte[] bArr2, org.bouncycastle.crypto.o oVar) {
        this.f35984a = bArr;
        this.f35985b = bArr2;
        this.f35986c = oVar;
    }

    public void deriveSeed(byte[] bArr, boolean z10) {
        deriveSeed(bArr, z10, 0);
    }

    public byte[] getI() {
        return this.f35984a;
    }

    public int getJ() {
        return this.f35988e;
    }

    public byte[] getMasterSeed() {
        return this.f35985b;
    }

    public int getQ() {
        return this.f35987d;
    }

    public void setJ(int i10) {
        this.f35988e = i10;
    }

    public void setQ(int i10) {
        this.f35987d = i10;
    }

    public void deriveSeed(byte[] bArr, boolean z10, int i10) {
        deriveSeed(bArr, i10);
        if (z10) {
            this.f35988e++;
        }
    }

    public byte[] deriveSeed(byte[] bArr, int i10) {
        if (bArr.length - i10 < this.f35986c.getDigestSize()) {
            throw new IllegalArgumentException("target length is less than digest size.");
        }
        org.bouncycastle.crypto.o oVar = this.f35986c;
        byte[] bArr2 = this.f35984a;
        oVar.update(bArr2, 0, bArr2.length);
        this.f35986c.update((byte) (this.f35987d >>> 24));
        this.f35986c.update((byte) (this.f35987d >>> 16));
        this.f35986c.update((byte) (this.f35987d >>> 8));
        this.f35986c.update((byte) this.f35987d);
        this.f35986c.update((byte) (this.f35988e >>> 8));
        this.f35986c.update((byte) this.f35988e);
        this.f35986c.update((byte) -1);
        org.bouncycastle.crypto.o oVar2 = this.f35986c;
        byte[] bArr3 = this.f35985b;
        oVar2.update(bArr3, 0, bArr3.length);
        this.f35986c.doFinal(bArr, i10);
        return bArr;
    }
}
