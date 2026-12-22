package org.bouncycastle.crypto.digests;

import org.bouncycastle.crypto.CryptoServicePurpose;

/* JADX INFO: loaded from: classes7.dex */
public class i extends e {
    public i() {
        this(CryptoServicePurpose.ANY);
    }

    @Override // org.bouncycastle.crypto.digests.e, org.bouncycastle.util.l
    public org.bouncycastle.util.l copy() {
        return new i(this);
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
        reset();
        return 48;
    }

    @Override // org.bouncycastle.crypto.digests.e, org.bouncycastle.crypto.p, org.bouncycastle.crypto.o
    public String getAlgorithmName() {
        return "SHA-384";
    }

    @Override // org.bouncycastle.crypto.digests.e, org.bouncycastle.crypto.p, org.bouncycastle.crypto.o
    public int getDigestSize() {
        return 48;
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
        this.H1 = -3766243637369397544L;
        this.H2 = 7105036623409894663L;
        this.H3 = -7973340178411365097L;
        this.H4 = 1526699215303891257L;
        this.H5 = 7436329637833083697L;
        this.H6 = -8163818279084223215L;
        this.H7 = -2662702644619276377L;
        this.H8 = 5167115440072839076L;
    }

    public i(CryptoServicePurpose cryptoServicePurpose) {
        super(cryptoServicePurpose);
        org.bouncycastle.crypto.i.checkConstraints(cryptoServiceProperties());
        reset();
    }

    @Override // org.bouncycastle.crypto.digests.e, org.bouncycastle.util.l
    public void reset(org.bouncycastle.util.l lVar) {
        super.copyIn((i) lVar);
    }

    public i(i iVar) {
        super(iVar);
        org.bouncycastle.crypto.i.checkConstraints(cryptoServiceProperties());
    }

    public i(byte[] bArr) {
        super(CryptoServicePurpose.values()[bArr[bArr.length - 1]]);
        restoreState(bArr);
        org.bouncycastle.crypto.i.checkConstraints(cryptoServiceProperties());
    }
}
