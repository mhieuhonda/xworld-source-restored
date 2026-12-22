package org.spongycastle.crypto.digests;

import org.bouncycastle.pqc.crypto.xmss.n;

/* JADX INFO: loaded from: classes7.dex */
public class k extends d {
    public k() {
    }

    @Override // org.spongycastle.crypto.digests.d, org.spongycastle.util.h
    public org.spongycastle.util.h copy() {
        return new k(this);
    }

    @Override // org.spongycastle.crypto.digests.d, org.spongycastle.crypto.m, org.spongycastle.crypto.l
    public int doFinal(byte[] bArr, int i10) {
        finish();
        org.spongycastle.util.i.longToBigEndian(this.H1, bArr, i10);
        org.spongycastle.util.i.longToBigEndian(this.H2, bArr, i10 + 8);
        org.spongycastle.util.i.longToBigEndian(this.H3, bArr, i10 + 16);
        org.spongycastle.util.i.longToBigEndian(this.H4, bArr, i10 + 24);
        org.spongycastle.util.i.longToBigEndian(this.H5, bArr, i10 + 32);
        org.spongycastle.util.i.longToBigEndian(this.H6, bArr, i10 + 40);
        org.spongycastle.util.i.longToBigEndian(this.H7, bArr, i10 + 48);
        org.spongycastle.util.i.longToBigEndian(this.H8, bArr, i10 + 56);
        reset();
        return 64;
    }

    @Override // org.spongycastle.crypto.digests.d, org.spongycastle.crypto.m, org.spongycastle.crypto.l
    public String getAlgorithmName() {
        return n.SHA_512;
    }

    @Override // org.spongycastle.crypto.digests.d, org.spongycastle.crypto.m, org.spongycastle.crypto.l
    public int getDigestSize() {
        return 64;
    }

    @Override // org.spongycastle.crypto.digests.d, org.spongycastle.crypto.digests.a
    public byte[] getEncodedState() {
        byte[] bArr = new byte[getEncodedStateSize()];
        super.populateState(bArr);
        return bArr;
    }

    @Override // org.spongycastle.crypto.digests.d, org.spongycastle.crypto.m, org.spongycastle.crypto.l
    public void reset() {
        super.reset();
        this.H1 = 7640891576956012808L;
        this.H2 = -4942790177534073029L;
        this.H3 = 4354685564936845355L;
        this.H4 = -6534734903238641935L;
        this.H5 = 5840696475078001361L;
        this.H6 = -7276294671716946913L;
        this.H7 = 2270897969802886507L;
        this.H8 = 6620516959819538809L;
    }

    public k(k kVar) {
        super(kVar);
    }

    public k(byte[] bArr) {
        restoreState(bArr);
    }

    @Override // org.spongycastle.crypto.digests.d, org.spongycastle.util.h
    public void reset(org.spongycastle.util.h hVar) {
        copyIn((k) hVar);
    }
}
