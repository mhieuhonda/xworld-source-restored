package org.spongycastle.crypto.digests;

/* JADX INFO: loaded from: classes7.dex */
public class i extends d {
    public i() {
    }

    @Override // org.spongycastle.crypto.digests.d, org.spongycastle.util.h
    public org.spongycastle.util.h copy() {
        return new i(this);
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
        reset();
        return 48;
    }

    @Override // org.spongycastle.crypto.digests.d, org.spongycastle.crypto.m, org.spongycastle.crypto.l
    public String getAlgorithmName() {
        return "SHA-384";
    }

    @Override // org.spongycastle.crypto.digests.d, org.spongycastle.crypto.m, org.spongycastle.crypto.l
    public int getDigestSize() {
        return 48;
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
        this.H1 = -3766243637369397544L;
        this.H2 = 7105036623409894663L;
        this.H3 = -7973340178411365097L;
        this.H4 = 1526699215303891257L;
        this.H5 = 7436329637833083697L;
        this.H6 = -8163818279084223215L;
        this.H7 = -2662702644619276377L;
        this.H8 = 5167115440072839076L;
    }

    public i(i iVar) {
        super(iVar);
    }

    public i(byte[] bArr) {
        restoreState(bArr);
    }

    @Override // org.spongycastle.crypto.digests.d, org.spongycastle.util.h
    public void reset(org.spongycastle.util.h hVar) {
        super.copyIn((i) hVar);
    }
}
