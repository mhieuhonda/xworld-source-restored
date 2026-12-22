package org.spongycastle.crypto.digests;

import com.google.common.base.Ascii;

/* JADX INFO: loaded from: classes7.dex */
public class f extends b implements a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f36774d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f36775e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f36776f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f36777g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f36778h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int[] f36779i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f36780j;

    public f() {
        this.f36779i = new int[80];
        reset();
    }

    public final void a(f fVar) {
        this.f36774d = fVar.f36774d;
        this.f36775e = fVar.f36775e;
        this.f36776f = fVar.f36776f;
        this.f36777g = fVar.f36777g;
        this.f36778h = fVar.f36778h;
        int[] iArr = fVar.f36779i;
        System.arraycopy(iArr, 0, this.f36779i, 0, iArr.length);
        this.f36780j = fVar.f36780j;
    }

    public final int b(int i10, int i11, int i12) {
        return ((~i10) & i12) | (i11 & i10);
    }

    public final int c(int i10, int i11, int i12) {
        return (i10 & (i11 | i12)) | (i11 & i12);
    }

    @Override // org.spongycastle.crypto.digests.b, org.spongycastle.util.h
    public org.spongycastle.util.h copy() {
        return new f(this);
    }

    public final int d(int i10, int i11, int i12) {
        return (i10 ^ i11) ^ i12;
    }

    @Override // org.spongycastle.crypto.digests.b, org.spongycastle.crypto.m, org.spongycastle.crypto.l
    public int doFinal(byte[] bArr, int i10) {
        finish();
        org.spongycastle.util.i.intToBigEndian(this.f36774d, bArr, i10);
        org.spongycastle.util.i.intToBigEndian(this.f36775e, bArr, i10 + 4);
        org.spongycastle.util.i.intToBigEndian(this.f36776f, bArr, i10 + 8);
        org.spongycastle.util.i.intToBigEndian(this.f36777g, bArr, i10 + 12);
        org.spongycastle.util.i.intToBigEndian(this.f36778h, bArr, i10 + 16);
        reset();
        return 20;
    }

    @Override // org.spongycastle.crypto.digests.b, org.spongycastle.crypto.m, org.spongycastle.crypto.l
    public String getAlgorithmName() {
        return "SHA-1";
    }

    @Override // org.spongycastle.crypto.digests.b, org.spongycastle.crypto.m, org.spongycastle.crypto.l
    public int getDigestSize() {
        return 20;
    }

    @Override // org.spongycastle.crypto.digests.a
    public byte[] getEncodedState() {
        byte[] bArr = new byte[(this.f36780j * 4) + 40];
        super.populateState(bArr);
        org.spongycastle.util.i.intToBigEndian(this.f36774d, bArr, 16);
        org.spongycastle.util.i.intToBigEndian(this.f36775e, bArr, 20);
        org.spongycastle.util.i.intToBigEndian(this.f36776f, bArr, 24);
        org.spongycastle.util.i.intToBigEndian(this.f36777g, bArr, 28);
        org.spongycastle.util.i.intToBigEndian(this.f36778h, bArr, 32);
        org.spongycastle.util.i.intToBigEndian(this.f36780j, bArr, 36);
        for (int i10 = 0; i10 != this.f36780j; i10++) {
            org.spongycastle.util.i.intToBigEndian(this.f36779i[i10], bArr, (i10 * 4) + 40);
        }
        return bArr;
    }

    @Override // org.spongycastle.crypto.digests.b
    public void processBlock() {
        for (int i10 = 16; i10 < 80; i10++) {
            int[] iArr = this.f36779i;
            int i11 = ((iArr[i10 - 3] ^ iArr[i10 - 8]) ^ iArr[i10 - 14]) ^ iArr[i10 - 16];
            iArr[i10] = (i11 >>> 31) | (i11 << 1);
        }
        int iD = this.f36774d;
        int iD2 = this.f36775e;
        int i12 = this.f36776f;
        int i13 = this.f36777g;
        int i14 = this.f36778h;
        int i15 = 0;
        for (int i16 = 0; i16 < 4; i16++) {
            int iB = i14 + ((iD << 5) | (iD >>> 27)) + b(iD2, i12, i13) + this.f36779i[i15] + 1518500249;
            int i17 = (iD2 >>> 2) | (iD2 << 30);
            int iB2 = i13 + ((iB << 5) | (iB >>> 27)) + b(iD, i17, i12) + this.f36779i[i15 + 1] + 1518500249;
            int i18 = (iD >>> 2) | (iD << 30);
            int iB3 = i12 + ((iB2 << 5) | (iB2 >>> 27)) + b(iB, i18, i17) + this.f36779i[i15 + 2] + 1518500249;
            i14 = (iB >>> 2) | (iB << 30);
            int i19 = i15 + 4;
            iD2 = i17 + ((iB3 << 5) | (iB3 >>> 27)) + b(iB2, i14, i18) + this.f36779i[i15 + 3] + 1518500249;
            i13 = (iB2 >>> 2) | (iB2 << 30);
            i15 += 5;
            iD = i18 + ((iD2 << 5) | (iD2 >>> 27)) + b(iB3, i13, i14) + this.f36779i[i19] + 1518500249;
            i12 = (iB3 >>> 2) | (iB3 << 30);
        }
        for (int i20 = 0; i20 < 4; i20++) {
            int iD3 = i14 + ((iD << 5) | (iD >>> 27)) + d(iD2, i12, i13) + this.f36779i[i15] + 1859775393;
            int i21 = (iD2 >>> 2) | (iD2 << 30);
            int iD4 = i13 + ((iD3 << 5) | (iD3 >>> 27)) + d(iD, i21, i12) + this.f36779i[i15 + 1] + 1859775393;
            int i22 = (iD >>> 2) | (iD << 30);
            int iD5 = i12 + ((iD4 << 5) | (iD4 >>> 27)) + d(iD3, i22, i21) + this.f36779i[i15 + 2] + 1859775393;
            i14 = (iD3 >>> 2) | (iD3 << 30);
            int i23 = i15 + 4;
            iD2 = i21 + ((iD5 << 5) | (iD5 >>> 27)) + d(iD4, i14, i22) + this.f36779i[i15 + 3] + 1859775393;
            i13 = (iD4 >>> 2) | (iD4 << 30);
            i15 += 5;
            iD = i22 + ((iD2 << 5) | (iD2 >>> 27)) + d(iD5, i13, i14) + this.f36779i[i23] + 1859775393;
            i12 = (iD5 >>> 2) | (iD5 << 30);
        }
        for (int i24 = 0; i24 < 4; i24++) {
            int iC = i14 + (((((iD << 5) | (iD >>> 27)) + c(iD2, i12, i13)) + this.f36779i[i15]) - 1894007588);
            int iC2 = i13 + (((((iC << 5) | (iC >>> 27)) + c(iD, r2, i12)) + this.f36779i[i15 + 1]) - 1894007588);
            int iC3 = i12 + (((((iC2 << 5) | (iC2 >>> 27)) + c(iC, r1, r2)) + this.f36779i[i15 + 2]) - 1894007588);
            i14 = (iC >>> 2) | (iC << 30);
            int i25 = i15 + 4;
            iD2 = ((iD2 >>> 2) | (iD2 << 30)) + (((((iC3 << 5) | (iC3 >>> 27)) + c(iC2, i14, r1)) + this.f36779i[i15 + 3]) - 1894007588);
            i13 = (iC2 >>> 2) | (iC2 << 30);
            i15 += 5;
            iD = ((iD >>> 2) | (iD << 30)) + (((((iD2 << 5) | (iD2 >>> 27)) + c(iC3, i13, i14)) + this.f36779i[i25]) - 1894007588);
            i12 = (iC3 >>> 2) | (iC3 << 30);
        }
        for (int i26 = 0; i26 <= 3; i26++) {
            int iD6 = i14 + (((((iD << 5) | (iD >>> 27)) + d(iD2, i12, i13)) + this.f36779i[i15]) - 899497514);
            int iD7 = i13 + (((((iD6 << 5) | (iD6 >>> 27)) + d(iD, r2, i12)) + this.f36779i[i15 + 1]) - 899497514);
            int iD8 = i12 + (((((iD7 << 5) | (iD7 >>> 27)) + d(iD6, r1, r2)) + this.f36779i[i15 + 2]) - 899497514);
            i14 = (iD6 >>> 2) | (iD6 << 30);
            int i27 = i15 + 4;
            iD2 = ((iD2 >>> 2) | (iD2 << 30)) + (((((iD8 << 5) | (iD8 >>> 27)) + d(iD7, i14, r1)) + this.f36779i[i15 + 3]) - 899497514);
            i13 = (iD7 >>> 2) | (iD7 << 30);
            i15 += 5;
            iD = ((iD >>> 2) | (iD << 30)) + (((((iD2 << 5) | (iD2 >>> 27)) + d(iD8, i13, i14)) + this.f36779i[i27]) - 899497514);
            i12 = (iD8 >>> 2) | (iD8 << 30);
        }
        this.f36774d += iD;
        this.f36775e += iD2;
        this.f36776f += i12;
        this.f36777g += i13;
        this.f36778h += i14;
        this.f36780j = 0;
        for (int i28 = 0; i28 < 16; i28++) {
            this.f36779i[i28] = 0;
        }
    }

    @Override // org.spongycastle.crypto.digests.b
    public void processLength(long j10) {
        if (this.f36780j > 14) {
            processBlock();
        }
        int[] iArr = this.f36779i;
        iArr[14] = (int) (j10 >>> 32);
        iArr[15] = (int) j10;
    }

    @Override // org.spongycastle.crypto.digests.b
    public void processWord(byte[] bArr, int i10) {
        int i11 = (bArr[i10 + 3] & 255) | (bArr[i10] << Ascii.CAN) | ((bArr[i10 + 1] & 255) << 16) | ((bArr[i10 + 2] & 255) << 8);
        int[] iArr = this.f36779i;
        int i12 = this.f36780j;
        iArr[i12] = i11;
        int i13 = i12 + 1;
        this.f36780j = i13;
        if (i13 == 16) {
            processBlock();
        }
    }

    @Override // org.spongycastle.crypto.digests.b, org.spongycastle.crypto.m, org.spongycastle.crypto.l
    public void reset() {
        super.reset();
        this.f36774d = 1732584193;
        this.f36775e = -271733879;
        this.f36776f = -1732584194;
        this.f36777g = 271733878;
        this.f36778h = -1009589776;
        this.f36780j = 0;
        int i10 = 0;
        while (true) {
            int[] iArr = this.f36779i;
            if (i10 == iArr.length) {
                return;
            }
            iArr[i10] = 0;
            i10++;
        }
    }

    public f(f fVar) {
        super(fVar);
        this.f36779i = new int[80];
        a(fVar);
    }

    public f(byte[] bArr) {
        super(bArr);
        this.f36779i = new int[80];
        this.f36774d = org.spongycastle.util.i.bigEndianToInt(bArr, 16);
        this.f36775e = org.spongycastle.util.i.bigEndianToInt(bArr, 20);
        this.f36776f = org.spongycastle.util.i.bigEndianToInt(bArr, 24);
        this.f36777g = org.spongycastle.util.i.bigEndianToInt(bArr, 28);
        this.f36778h = org.spongycastle.util.i.bigEndianToInt(bArr, 32);
        this.f36780j = org.spongycastle.util.i.bigEndianToInt(bArr, 36);
        for (int i10 = 0; i10 != this.f36780j; i10++) {
            this.f36779i[i10] = org.spongycastle.util.i.bigEndianToInt(bArr, (i10 * 4) + 40);
        }
    }

    @Override // org.spongycastle.crypto.digests.b, org.spongycastle.util.h
    public void reset(org.spongycastle.util.h hVar) {
        f fVar = (f) hVar;
        super.copyIn(fVar);
        a(fVar);
    }
}
