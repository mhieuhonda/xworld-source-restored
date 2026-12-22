package org.bouncycastle.crypto.digests;

import org.bouncycastle.crypto.CryptoServicePurpose;

/* JADX INFO: loaded from: classes7.dex */
public class g extends c implements b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f35214d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f35215e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f35216f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f35217g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f35218h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int[] f35219i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f35220j;

    public g() {
        this(CryptoServicePurpose.ANY);
    }

    public final void a(g gVar) {
        this.f35214d = gVar.f35214d;
        this.f35215e = gVar.f35215e;
        this.f35216f = gVar.f35216f;
        this.f35217g = gVar.f35217g;
        this.f35218h = gVar.f35218h;
        int[] iArr = gVar.f35219i;
        System.arraycopy(iArr, 0, this.f35219i, 0, iArr.length);
        this.f35220j = gVar.f35220j;
    }

    public final int b(int i10, int i11, int i12) {
        return ((~i10) & i12) | (i11 & i10);
    }

    public final int c(int i10, int i11, int i12) {
        return (i10 & (i11 | i12)) | (i11 & i12);
    }

    @Override // org.bouncycastle.crypto.digests.c, org.bouncycastle.util.l
    public org.bouncycastle.util.l copy() {
        return new g(this);
    }

    @Override // org.bouncycastle.crypto.digests.c
    public org.bouncycastle.crypto.g cryptoServiceProperties() {
        return n.a(this, 128, this.purpose);
    }

    public final int d(int i10, int i11, int i12) {
        return (i10 ^ i11) ^ i12;
    }

    @Override // org.bouncycastle.crypto.digests.c, org.bouncycastle.crypto.p, org.bouncycastle.crypto.o
    public int doFinal(byte[] bArr, int i10) {
        finish();
        org.bouncycastle.util.n.intToBigEndian(this.f35214d, bArr, i10);
        org.bouncycastle.util.n.intToBigEndian(this.f35215e, bArr, i10 + 4);
        org.bouncycastle.util.n.intToBigEndian(this.f35216f, bArr, i10 + 8);
        org.bouncycastle.util.n.intToBigEndian(this.f35217g, bArr, i10 + 12);
        org.bouncycastle.util.n.intToBigEndian(this.f35218h, bArr, i10 + 16);
        reset();
        return 20;
    }

    @Override // org.bouncycastle.crypto.digests.c, org.bouncycastle.crypto.p, org.bouncycastle.crypto.o
    public String getAlgorithmName() {
        return "SHA-1";
    }

    @Override // org.bouncycastle.crypto.digests.c, org.bouncycastle.crypto.p, org.bouncycastle.crypto.o
    public int getDigestSize() {
        return 20;
    }

    @Override // org.bouncycastle.crypto.digests.b
    public byte[] getEncodedState() {
        int i10 = this.f35220j * 4;
        byte[] bArr = new byte[i10 + 41];
        super.populateState(bArr);
        org.bouncycastle.util.n.intToBigEndian(this.f35214d, bArr, 16);
        org.bouncycastle.util.n.intToBigEndian(this.f35215e, bArr, 20);
        org.bouncycastle.util.n.intToBigEndian(this.f35216f, bArr, 24);
        org.bouncycastle.util.n.intToBigEndian(this.f35217g, bArr, 28);
        org.bouncycastle.util.n.intToBigEndian(this.f35218h, bArr, 32);
        org.bouncycastle.util.n.intToBigEndian(this.f35220j, bArr, 36);
        for (int i11 = 0; i11 != this.f35220j; i11++) {
            org.bouncycastle.util.n.intToBigEndian(this.f35219i[i11], bArr, (i11 * 4) + 40);
        }
        bArr[i10 + 40] = (byte) this.purpose.ordinal();
        return bArr;
    }

    @Override // org.bouncycastle.crypto.digests.c
    public void processBlock() {
        for (int i10 = 16; i10 < 80; i10++) {
            int[] iArr = this.f35219i;
            int i11 = ((iArr[i10 - 3] ^ iArr[i10 - 8]) ^ iArr[i10 - 14]) ^ iArr[i10 - 16];
            iArr[i10] = (i11 >>> 31) | (i11 << 1);
        }
        int iD = this.f35214d;
        int iD2 = this.f35215e;
        int i12 = this.f35216f;
        int i13 = this.f35217g;
        int i14 = this.f35218h;
        int i15 = 0;
        for (int i16 = 0; i16 < 4; i16++) {
            int iB = i14 + ((iD << 5) | (iD >>> 27)) + b(iD2, i12, i13) + this.f35219i[i15] + 1518500249;
            int i17 = (iD2 >>> 2) | (iD2 << 30);
            int iB2 = i13 + ((iB << 5) | (iB >>> 27)) + b(iD, i17, i12) + this.f35219i[i15 + 1] + 1518500249;
            int i18 = (iD >>> 2) | (iD << 30);
            int iB3 = i12 + ((iB2 << 5) | (iB2 >>> 27)) + b(iB, i18, i17) + this.f35219i[i15 + 2] + 1518500249;
            i14 = (iB >>> 2) | (iB << 30);
            int i19 = i15 + 4;
            iD2 = i17 + ((iB3 << 5) | (iB3 >>> 27)) + b(iB2, i14, i18) + this.f35219i[i15 + 3] + 1518500249;
            i13 = (iB2 >>> 2) | (iB2 << 30);
            i15 += 5;
            iD = i18 + ((iD2 << 5) | (iD2 >>> 27)) + b(iB3, i13, i14) + this.f35219i[i19] + 1518500249;
            i12 = (iB3 >>> 2) | (iB3 << 30);
        }
        for (int i20 = 0; i20 < 4; i20++) {
            int iD3 = i14 + ((iD << 5) | (iD >>> 27)) + d(iD2, i12, i13) + this.f35219i[i15] + 1859775393;
            int i21 = (iD2 >>> 2) | (iD2 << 30);
            int iD4 = i13 + ((iD3 << 5) | (iD3 >>> 27)) + d(iD, i21, i12) + this.f35219i[i15 + 1] + 1859775393;
            int i22 = (iD >>> 2) | (iD << 30);
            int iD5 = i12 + ((iD4 << 5) | (iD4 >>> 27)) + d(iD3, i22, i21) + this.f35219i[i15 + 2] + 1859775393;
            i14 = (iD3 >>> 2) | (iD3 << 30);
            int i23 = i15 + 4;
            iD2 = i21 + ((iD5 << 5) | (iD5 >>> 27)) + d(iD4, i14, i22) + this.f35219i[i15 + 3] + 1859775393;
            i13 = (iD4 >>> 2) | (iD4 << 30);
            i15 += 5;
            iD = i22 + ((iD2 << 5) | (iD2 >>> 27)) + d(iD5, i13, i14) + this.f35219i[i23] + 1859775393;
            i12 = (iD5 >>> 2) | (iD5 << 30);
        }
        for (int i24 = 0; i24 < 4; i24++) {
            int iC = i14 + (((((iD << 5) | (iD >>> 27)) + c(iD2, i12, i13)) + this.f35219i[i15]) - 1894007588);
            int iC2 = i13 + (((((iC << 5) | (iC >>> 27)) + c(iD, r2, i12)) + this.f35219i[i15 + 1]) - 1894007588);
            int iC3 = i12 + (((((iC2 << 5) | (iC2 >>> 27)) + c(iC, r1, r2)) + this.f35219i[i15 + 2]) - 1894007588);
            i14 = (iC >>> 2) | (iC << 30);
            int i25 = i15 + 4;
            iD2 = ((iD2 >>> 2) | (iD2 << 30)) + (((((iC3 << 5) | (iC3 >>> 27)) + c(iC2, i14, r1)) + this.f35219i[i15 + 3]) - 1894007588);
            i13 = (iC2 >>> 2) | (iC2 << 30);
            i15 += 5;
            iD = ((iD >>> 2) | (iD << 30)) + (((((iD2 << 5) | (iD2 >>> 27)) + c(iC3, i13, i14)) + this.f35219i[i25]) - 1894007588);
            i12 = (iC3 >>> 2) | (iC3 << 30);
        }
        for (int i26 = 0; i26 <= 3; i26++) {
            int iD6 = i14 + (((((iD << 5) | (iD >>> 27)) + d(iD2, i12, i13)) + this.f35219i[i15]) - 899497514);
            int iD7 = i13 + (((((iD6 << 5) | (iD6 >>> 27)) + d(iD, r2, i12)) + this.f35219i[i15 + 1]) - 899497514);
            int iD8 = i12 + (((((iD7 << 5) | (iD7 >>> 27)) + d(iD6, r1, r2)) + this.f35219i[i15 + 2]) - 899497514);
            i14 = (iD6 >>> 2) | (iD6 << 30);
            int i27 = i15 + 4;
            iD2 = ((iD2 >>> 2) | (iD2 << 30)) + (((((iD8 << 5) | (iD8 >>> 27)) + d(iD7, i14, r1)) + this.f35219i[i15 + 3]) - 899497514);
            i13 = (iD7 >>> 2) | (iD7 << 30);
            i15 += 5;
            iD = ((iD >>> 2) | (iD << 30)) + (((((iD2 << 5) | (iD2 >>> 27)) + d(iD8, i13, i14)) + this.f35219i[i27]) - 899497514);
            i12 = (iD8 >>> 2) | (iD8 << 30);
        }
        this.f35214d += iD;
        this.f35215e += iD2;
        this.f35216f += i12;
        this.f35217g += i13;
        this.f35218h += i14;
        this.f35220j = 0;
        for (int i28 = 0; i28 < 16; i28++) {
            this.f35219i[i28] = 0;
        }
    }

    @Override // org.bouncycastle.crypto.digests.c
    public void processLength(long j10) {
        if (this.f35220j > 14) {
            processBlock();
        }
        int[] iArr = this.f35219i;
        iArr[14] = (int) (j10 >>> 32);
        iArr[15] = (int) j10;
    }

    @Override // org.bouncycastle.crypto.digests.c
    public void processWord(byte[] bArr, int i10) {
        this.f35219i[this.f35220j] = org.bouncycastle.util.n.bigEndianToInt(bArr, i10);
        int i11 = this.f35220j + 1;
        this.f35220j = i11;
        if (i11 == 16) {
            processBlock();
        }
    }

    @Override // org.bouncycastle.crypto.digests.c, org.bouncycastle.crypto.p, org.bouncycastle.crypto.o
    public void reset() {
        super.reset();
        this.f35214d = 1732584193;
        this.f35215e = -271733879;
        this.f35216f = -1732584194;
        this.f35217g = 271733878;
        this.f35218h = -1009589776;
        this.f35220j = 0;
        int i10 = 0;
        while (true) {
            int[] iArr = this.f35219i;
            if (i10 == iArr.length) {
                return;
            }
            iArr[i10] = 0;
            i10++;
        }
    }

    public g(CryptoServicePurpose cryptoServicePurpose) {
        super(cryptoServicePurpose);
        this.f35219i = new int[80];
        org.bouncycastle.crypto.i.checkConstraints(cryptoServiceProperties());
        reset();
    }

    @Override // org.bouncycastle.crypto.digests.c, org.bouncycastle.util.l
    public void reset(org.bouncycastle.util.l lVar) {
        g gVar = (g) lVar;
        super.copyIn(gVar);
        a(gVar);
    }

    public g(g gVar) {
        super(gVar);
        this.f35219i = new int[80];
        org.bouncycastle.crypto.i.checkConstraints(cryptoServiceProperties());
        a(gVar);
    }

    public g(byte[] bArr) {
        super(bArr);
        this.f35219i = new int[80];
        org.bouncycastle.crypto.i.checkConstraints(cryptoServiceProperties());
        this.f35214d = org.bouncycastle.util.n.bigEndianToInt(bArr, 16);
        this.f35215e = org.bouncycastle.util.n.bigEndianToInt(bArr, 20);
        this.f35216f = org.bouncycastle.util.n.bigEndianToInt(bArr, 24);
        this.f35217g = org.bouncycastle.util.n.bigEndianToInt(bArr, 28);
        this.f35218h = org.bouncycastle.util.n.bigEndianToInt(bArr, 32);
        this.f35220j = org.bouncycastle.util.n.bigEndianToInt(bArr, 36);
        for (int i10 = 0; i10 != this.f35220j; i10++) {
            this.f35219i[i10] = org.bouncycastle.util.n.bigEndianToInt(bArr, (i10 * 4) + 40);
        }
    }
}
