package org.bouncycastle.crypto.digests;

import org.bouncycastle.crypto.CryptoServicePurpose;

/* JADX INFO: loaded from: classes7.dex */
public class k extends e {
    public k() {
        this(CryptoServicePurpose.ANY);
    }

    @Override // org.bouncycastle.crypto.digests.e, org.bouncycastle.util.l
    public org.bouncycastle.util.l copy() {
        return new k(this);
    }

    @Override // org.bouncycastle.crypto.digests.e
    public org.bouncycastle.crypto.g cryptoServiceProperties() {
        return n.a(this, 256, this.purpose);
    }

    @Override // org.bouncycastle.crypto.digests.e, org.bouncycastle.crypto.p, org.bouncycastle.crypto.o
    public int doFinal(byte[] bArr, int i10) {
        finish();
        org.bouncycastle.util.n.longToBigEndian(this.H1, bArr, i10);
        org.bouncycastle.util.n.longToBigEndian(this.H2, bArr, i10 + 8);
        org.bouncycastle.util.n.longToBigEndian(this.H3, bArr, i10 + 16);
        org.bouncycastle.util.n.longToBigEndian(this.H4, bArr, i10 + 24);
        org.bouncycastle.util.n.longToBigEndian(this.H5, bArr, i10 + 32);
        org.bouncycastle.util.n.longToBigEndian(this.H6, bArr, i10 + 40);
        org.bouncycastle.util.n.longToBigEndian(this.H7, bArr, i10 + 48);
        org.bouncycastle.util.n.longToBigEndian(this.H8, bArr, i10 + 56);
        reset();
        return 64;
    }

    @Override // org.bouncycastle.crypto.digests.e, org.bouncycastle.crypto.p, org.bouncycastle.crypto.o
    public String getAlgorithmName() {
        return org.bouncycastle.pqc.crypto.xmss.n.SHA_512;
    }

    @Override // org.bouncycastle.crypto.digests.e, org.bouncycastle.crypto.p, org.bouncycastle.crypto.o
    public int getDigestSize() {
        return 64;
    }

    @Override // org.bouncycastle.crypto.digests.e, org.bouncycastle.crypto.digests.b
    public byte[] getEncodedState() {
        int encodedStateSize = getEncodedStateSize();
        byte[] bArr = new byte[encodedStateSize + 1];
        super.populateState(bArr);
        bArr[encodedStateSize] = (byte) this.purpose.ordinal();
        return bArr;
    }

    @Override // org.bouncycastle.crypto.digests.e, org.bouncycastle.crypto.p, org.bouncycastle.crypto.o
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

    public k(CryptoServicePurpose cryptoServicePurpose) {
        super(cryptoServicePurpose);
        org.bouncycastle.crypto.i.checkConstraints(cryptoServiceProperties());
        reset();
    }

    @Override // org.bouncycastle.crypto.digests.e, org.bouncycastle.util.l
    public void reset(org.bouncycastle.util.l lVar) {
        copyIn((k) lVar);
    }

    public k(k kVar) {
        super(kVar);
        org.bouncycastle.crypto.i.checkConstraints(cryptoServiceProperties());
    }

    public k(byte[] bArr) {
        super(CryptoServicePurpose.values()[bArr[bArr.length - 1]]);
        restoreState(bArr);
        org.bouncycastle.crypto.i.checkConstraints(cryptoServiceProperties());
    }
}
