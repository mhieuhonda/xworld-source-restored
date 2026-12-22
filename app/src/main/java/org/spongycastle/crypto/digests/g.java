package org.spongycastle.crypto.digests;

import com.google.common.base.Ascii;

/* JADX INFO: loaded from: classes7.dex */
public class g extends b implements a {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int[] f36781n = {1116352408, 1899447441, -1245643825, -373957723, 961987163, 1508970993, -1841331548, -1424204075, -670586216, 310598401, 607225278, 1426881987, 1925078388, -2132889090, -1680079193, -1046744716, -459576895, -272742522, 264347078, 604807628, 770255983, 1249150122, 1555081692, 1996064986, -1740746414, -1473132947, -1341970488, -1084653625, -958395405, -710438585, 113926993, 338241895, 666307205, 773529912, 1294757372, 1396182291, 1695183700, 1986661051, -2117940946, -1838011259, -1564481375, -1474664885, -1035236496, -949202525, -778901479, -694614492, -200395387, 275423344, 430227734, 506948616, 659060556, 883997877, 958139571, 1322822218, 1537002063, 1747873779, 1955562222, 2024104815, -2067236844, -1933114872, -1866530822, -1538233109, -1090935817, -965641998};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f36782d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f36783e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f36784f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f36785g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f36786h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f36787i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f36788j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f36789k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int[] f36790l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f36791m;

    public g() {
        this.f36790l = new int[64];
        reset();
    }

    public final int a(int i10, int i11, int i12) {
        return ((~i10) & i12) ^ (i11 & i10);
    }

    public final int b(int i10, int i11, int i12) {
        return ((i10 & i12) ^ (i10 & i11)) ^ (i11 & i12);
    }

    public final int c(int i10) {
        return ((i10 << 10) | (i10 >>> 22)) ^ (((i10 >>> 2) | (i10 << 30)) ^ ((i10 >>> 13) | (i10 << 19)));
    }

    @Override // org.spongycastle.crypto.digests.b, org.spongycastle.util.h
    public org.spongycastle.util.h copy() {
        return new g(this);
    }

    public final int d(int i10) {
        return ((i10 << 7) | (i10 >>> 25)) ^ (((i10 >>> 6) | (i10 << 26)) ^ ((i10 >>> 11) | (i10 << 21)));
    }

    @Override // org.spongycastle.crypto.digests.b, org.spongycastle.crypto.m, org.spongycastle.crypto.l
    public int doFinal(byte[] bArr, int i10) {
        finish();
        org.spongycastle.util.i.intToBigEndian(this.f36782d, bArr, i10);
        org.spongycastle.util.i.intToBigEndian(this.f36783e, bArr, i10 + 4);
        org.spongycastle.util.i.intToBigEndian(this.f36784f, bArr, i10 + 8);
        org.spongycastle.util.i.intToBigEndian(this.f36785g, bArr, i10 + 12);
        org.spongycastle.util.i.intToBigEndian(this.f36786h, bArr, i10 + 16);
        org.spongycastle.util.i.intToBigEndian(this.f36787i, bArr, i10 + 20);
        org.spongycastle.util.i.intToBigEndian(this.f36788j, bArr, i10 + 24);
        reset();
        return 28;
    }

    public final int e(int i10) {
        return (i10 >>> 3) ^ (((i10 >>> 7) | (i10 << 25)) ^ ((i10 >>> 18) | (i10 << 14)));
    }

    public final int f(int i10) {
        return (i10 >>> 10) ^ (((i10 >>> 17) | (i10 << 15)) ^ ((i10 >>> 19) | (i10 << 13)));
    }

    public final void g(g gVar) {
        super.copyIn(gVar);
        this.f36782d = gVar.f36782d;
        this.f36783e = gVar.f36783e;
        this.f36784f = gVar.f36784f;
        this.f36785g = gVar.f36785g;
        this.f36786h = gVar.f36786h;
        this.f36787i = gVar.f36787i;
        this.f36788j = gVar.f36788j;
        this.f36789k = gVar.f36789k;
        int[] iArr = gVar.f36790l;
        System.arraycopy(iArr, 0, this.f36790l, 0, iArr.length);
        this.f36791m = gVar.f36791m;
    }

    @Override // org.spongycastle.crypto.digests.b, org.spongycastle.crypto.m, org.spongycastle.crypto.l
    public String getAlgorithmName() {
        return "SHA-224";
    }

    @Override // org.spongycastle.crypto.digests.b, org.spongycastle.crypto.m, org.spongycastle.crypto.l
    public int getDigestSize() {
        return 28;
    }

    @Override // org.spongycastle.crypto.digests.a
    public byte[] getEncodedState() {
        byte[] bArr = new byte[(this.f36791m * 4) + 52];
        super.populateState(bArr);
        org.spongycastle.util.i.intToBigEndian(this.f36782d, bArr, 16);
        org.spongycastle.util.i.intToBigEndian(this.f36783e, bArr, 20);
        org.spongycastle.util.i.intToBigEndian(this.f36784f, bArr, 24);
        org.spongycastle.util.i.intToBigEndian(this.f36785g, bArr, 28);
        org.spongycastle.util.i.intToBigEndian(this.f36786h, bArr, 32);
        org.spongycastle.util.i.intToBigEndian(this.f36787i, bArr, 36);
        org.spongycastle.util.i.intToBigEndian(this.f36788j, bArr, 40);
        org.spongycastle.util.i.intToBigEndian(this.f36789k, bArr, 44);
        org.spongycastle.util.i.intToBigEndian(this.f36791m, bArr, 48);
        for (int i10 = 0; i10 != this.f36791m; i10++) {
            org.spongycastle.util.i.intToBigEndian(this.f36790l[i10], bArr, (i10 * 4) + 52);
        }
        return bArr;
    }

    @Override // org.spongycastle.crypto.digests.b
    public void processBlock() {
        for (int i10 = 16; i10 <= 63; i10++) {
            int[] iArr = this.f36790l;
            int iF = f(iArr[i10 - 2]);
            int[] iArr2 = this.f36790l;
            iArr[i10] = iF + iArr2[i10 - 7] + e(iArr2[i10 - 15]) + this.f36790l[i10 - 16];
        }
        int iC = this.f36782d;
        int iC2 = this.f36783e;
        int iC3 = this.f36784f;
        int iC4 = this.f36785g;
        int i11 = this.f36786h;
        int i12 = this.f36787i;
        int i13 = this.f36788j;
        int i14 = this.f36789k;
        int i15 = 0;
        for (int i16 = 0; i16 < 8; i16++) {
            int iD = d(i11) + a(i11, i12, i13);
            int[] iArr3 = f36781n;
            int i17 = i14 + iD + iArr3[i15] + this.f36790l[i15];
            int i18 = iC4 + i17;
            int iC5 = i17 + c(iC) + b(iC, iC2, iC3);
            int i19 = i15 + 1;
            int iD2 = i13 + d(i18) + a(i18, i11, i12) + iArr3[i19] + this.f36790l[i19];
            int i20 = iC3 + iD2;
            int iC6 = iD2 + c(iC5) + b(iC5, iC, iC2);
            int i21 = i15 + 2;
            int iD3 = i12 + d(i20) + a(i20, i18, i11) + iArr3[i21] + this.f36790l[i21];
            int i22 = iC2 + iD3;
            int iC7 = iD3 + c(iC6) + b(iC6, iC5, iC);
            int i23 = i15 + 3;
            int iD4 = i11 + d(i22) + a(i22, i20, i18) + iArr3[i23] + this.f36790l[i23];
            int i24 = iC + iD4;
            int iC8 = iD4 + c(iC7) + b(iC7, iC6, iC5);
            int i25 = i15 + 4;
            int iD5 = i18 + d(i24) + a(i24, i22, i20) + iArr3[i25] + this.f36790l[i25];
            i14 = iC5 + iD5;
            iC4 = iD5 + c(iC8) + b(iC8, iC7, iC6);
            int i26 = i15 + 5;
            int iD6 = i20 + d(i14) + a(i14, i24, i22) + iArr3[i26] + this.f36790l[i26];
            i13 = iC6 + iD6;
            iC3 = iD6 + c(iC4) + b(iC4, iC8, iC7);
            int i27 = i15 + 6;
            int iD7 = i22 + d(i13) + a(i13, i14, i24) + iArr3[i27] + this.f36790l[i27];
            i12 = iC7 + iD7;
            iC2 = iD7 + c(iC3) + b(iC3, iC4, iC8);
            int i28 = i15 + 7;
            int iD8 = i24 + d(i12) + a(i12, i13, i14) + iArr3[i28] + this.f36790l[i28];
            i11 = iC8 + iD8;
            iC = iD8 + c(iC2) + b(iC2, iC3, iC4);
            i15 += 8;
        }
        this.f36782d += iC;
        this.f36783e += iC2;
        this.f36784f += iC3;
        this.f36785g += iC4;
        this.f36786h += i11;
        this.f36787i += i12;
        this.f36788j += i13;
        this.f36789k += i14;
        this.f36791m = 0;
        for (int i29 = 0; i29 < 16; i29++) {
            this.f36790l[i29] = 0;
        }
    }

    @Override // org.spongycastle.crypto.digests.b
    public void processLength(long j10) {
        if (this.f36791m > 14) {
            processBlock();
        }
        int[] iArr = this.f36790l;
        iArr[14] = (int) (j10 >>> 32);
        iArr[15] = (int) j10;
    }

    @Override // org.spongycastle.crypto.digests.b
    public void processWord(byte[] bArr, int i10) {
        int i11 = (bArr[i10 + 3] & 255) | (bArr[i10] << Ascii.CAN) | ((bArr[i10 + 1] & 255) << 16) | ((bArr[i10 + 2] & 255) << 8);
        int[] iArr = this.f36790l;
        int i12 = this.f36791m;
        iArr[i12] = i11;
        int i13 = i12 + 1;
        this.f36791m = i13;
        if (i13 == 16) {
            processBlock();
        }
    }

    @Override // org.spongycastle.crypto.digests.b, org.spongycastle.crypto.m, org.spongycastle.crypto.l
    public void reset() {
        super.reset();
        this.f36782d = -1056596264;
        this.f36783e = 914150663;
        this.f36784f = 812702999;
        this.f36785g = -150054599;
        this.f36786h = -4191439;
        this.f36787i = 1750603025;
        this.f36788j = 1694076839;
        this.f36789k = -1090891868;
        this.f36791m = 0;
        int i10 = 0;
        while (true) {
            int[] iArr = this.f36790l;
            if (i10 == iArr.length) {
                return;
            }
            iArr[i10] = 0;
            i10++;
        }
    }

    public g(g gVar) {
        super(gVar);
        this.f36790l = new int[64];
        g(gVar);
    }

    public g(byte[] bArr) {
        super(bArr);
        this.f36790l = new int[64];
        this.f36782d = org.spongycastle.util.i.bigEndianToInt(bArr, 16);
        this.f36783e = org.spongycastle.util.i.bigEndianToInt(bArr, 20);
        this.f36784f = org.spongycastle.util.i.bigEndianToInt(bArr, 24);
        this.f36785g = org.spongycastle.util.i.bigEndianToInt(bArr, 28);
        this.f36786h = org.spongycastle.util.i.bigEndianToInt(bArr, 32);
        this.f36787i = org.spongycastle.util.i.bigEndianToInt(bArr, 36);
        this.f36788j = org.spongycastle.util.i.bigEndianToInt(bArr, 40);
        this.f36789k = org.spongycastle.util.i.bigEndianToInt(bArr, 44);
        this.f36791m = org.spongycastle.util.i.bigEndianToInt(bArr, 48);
        for (int i10 = 0; i10 != this.f36791m; i10++) {
            this.f36790l[i10] = org.spongycastle.util.i.bigEndianToInt(bArr, (i10 * 4) + 52);
        }
    }

    @Override // org.spongycastle.crypto.digests.b, org.spongycastle.util.h
    public void reset(org.spongycastle.util.h hVar) {
        g((g) hVar);
    }
}
