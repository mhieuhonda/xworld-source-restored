package org.spongycastle.crypto.digests;

import com.google.common.base.Ascii;
import org.bouncycastle.pqc.crypto.xmss.n;

/* JADX INFO: loaded from: classes7.dex */
public class h extends b implements a {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int[] f36792n = {1116352408, 1899447441, -1245643825, -373957723, 961987163, 1508970993, -1841331548, -1424204075, -670586216, 310598401, 607225278, 1426881987, 1925078388, -2132889090, -1680079193, -1046744716, -459576895, -272742522, 264347078, 604807628, 770255983, 1249150122, 1555081692, 1996064986, -1740746414, -1473132947, -1341970488, -1084653625, -958395405, -710438585, 113926993, 338241895, 666307205, 773529912, 1294757372, 1396182291, 1695183700, 1986661051, -2117940946, -1838011259, -1564481375, -1474664885, -1035236496, -949202525, -778901479, -694614492, -200395387, 275423344, 430227734, 506948616, 659060556, 883997877, 958139571, 1322822218, 1537002063, 1747873779, 1955562222, 2024104815, -2067236844, -1933114872, -1866530822, -1538233109, -1090935817, -965641998};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f36793d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f36794e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f36795f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f36796g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f36797h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f36798i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f36799j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f36800k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int[] f36801l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f36802m;

    public h() {
        this.f36801l = new int[64];
        reset();
    }

    private int a(int i10, int i11, int i12) {
        return ((~i10) & i12) ^ (i11 & i10);
    }

    private int b(int i10, int i11, int i12) {
        return ((i10 & i12) ^ (i10 & i11)) ^ (i11 & i12);
    }

    private int c(int i10) {
        return ((i10 << 10) | (i10 >>> 22)) ^ (((i10 >>> 2) | (i10 << 30)) ^ ((i10 >>> 13) | (i10 << 19)));
    }

    private int d(int i10) {
        return ((i10 << 7) | (i10 >>> 25)) ^ (((i10 >>> 6) | (i10 << 26)) ^ ((i10 >>> 11) | (i10 << 21)));
    }

    private int e(int i10) {
        return (i10 >>> 3) ^ (((i10 >>> 7) | (i10 << 25)) ^ ((i10 >>> 18) | (i10 << 14)));
    }

    private int f(int i10) {
        return (i10 >>> 10) ^ (((i10 >>> 17) | (i10 << 15)) ^ ((i10 >>> 19) | (i10 << 13)));
    }

    @Override // org.spongycastle.crypto.digests.b, org.spongycastle.util.h
    public org.spongycastle.util.h copy() {
        return new h(this);
    }

    @Override // org.spongycastle.crypto.digests.b, org.spongycastle.crypto.m, org.spongycastle.crypto.l
    public int doFinal(byte[] bArr, int i10) {
        finish();
        org.spongycastle.util.i.intToBigEndian(this.f36793d, bArr, i10);
        org.spongycastle.util.i.intToBigEndian(this.f36794e, bArr, i10 + 4);
        org.spongycastle.util.i.intToBigEndian(this.f36795f, bArr, i10 + 8);
        org.spongycastle.util.i.intToBigEndian(this.f36796g, bArr, i10 + 12);
        org.spongycastle.util.i.intToBigEndian(this.f36797h, bArr, i10 + 16);
        org.spongycastle.util.i.intToBigEndian(this.f36798i, bArr, i10 + 20);
        org.spongycastle.util.i.intToBigEndian(this.f36799j, bArr, i10 + 24);
        org.spongycastle.util.i.intToBigEndian(this.f36800k, bArr, i10 + 28);
        reset();
        return 32;
    }

    public final void g(h hVar) {
        super.copyIn(hVar);
        this.f36793d = hVar.f36793d;
        this.f36794e = hVar.f36794e;
        this.f36795f = hVar.f36795f;
        this.f36796g = hVar.f36796g;
        this.f36797h = hVar.f36797h;
        this.f36798i = hVar.f36798i;
        this.f36799j = hVar.f36799j;
        this.f36800k = hVar.f36800k;
        int[] iArr = hVar.f36801l;
        System.arraycopy(iArr, 0, this.f36801l, 0, iArr.length);
        this.f36802m = hVar.f36802m;
    }

    @Override // org.spongycastle.crypto.digests.b, org.spongycastle.crypto.m, org.spongycastle.crypto.l
    public String getAlgorithmName() {
        return n.SHA_256;
    }

    @Override // org.spongycastle.crypto.digests.b, org.spongycastle.crypto.m, org.spongycastle.crypto.l
    public int getDigestSize() {
        return 32;
    }

    @Override // org.spongycastle.crypto.digests.a
    public byte[] getEncodedState() {
        byte[] bArr = new byte[(this.f36802m * 4) + 52];
        super.populateState(bArr);
        org.spongycastle.util.i.intToBigEndian(this.f36793d, bArr, 16);
        org.spongycastle.util.i.intToBigEndian(this.f36794e, bArr, 20);
        org.spongycastle.util.i.intToBigEndian(this.f36795f, bArr, 24);
        org.spongycastle.util.i.intToBigEndian(this.f36796g, bArr, 28);
        org.spongycastle.util.i.intToBigEndian(this.f36797h, bArr, 32);
        org.spongycastle.util.i.intToBigEndian(this.f36798i, bArr, 36);
        org.spongycastle.util.i.intToBigEndian(this.f36799j, bArr, 40);
        org.spongycastle.util.i.intToBigEndian(this.f36800k, bArr, 44);
        org.spongycastle.util.i.intToBigEndian(this.f36802m, bArr, 48);
        for (int i10 = 0; i10 != this.f36802m; i10++) {
            org.spongycastle.util.i.intToBigEndian(this.f36801l[i10], bArr, (i10 * 4) + 52);
        }
        return bArr;
    }

    @Override // org.spongycastle.crypto.digests.b
    public void processBlock() {
        for (int i10 = 16; i10 <= 63; i10++) {
            int[] iArr = this.f36801l;
            int iF = f(iArr[i10 - 2]);
            int[] iArr2 = this.f36801l;
            iArr[i10] = iF + iArr2[i10 - 7] + e(iArr2[i10 - 15]) + this.f36801l[i10 - 16];
        }
        int iC = this.f36793d;
        int iC2 = this.f36794e;
        int iC3 = this.f36795f;
        int iC4 = this.f36796g;
        int i11 = this.f36797h;
        int i12 = this.f36798i;
        int i13 = this.f36799j;
        int i14 = this.f36800k;
        int i15 = 0;
        for (int i16 = 0; i16 < 8; i16++) {
            int iD = d(i11) + a(i11, i12, i13);
            int[] iArr3 = f36792n;
            int i17 = i14 + iD + iArr3[i15] + this.f36801l[i15];
            int i18 = iC4 + i17;
            int iC5 = i17 + c(iC) + b(iC, iC2, iC3);
            int i19 = i15 + 1;
            int iD2 = i13 + d(i18) + a(i18, i11, i12) + iArr3[i19] + this.f36801l[i19];
            int i20 = iC3 + iD2;
            int iC6 = iD2 + c(iC5) + b(iC5, iC, iC2);
            int i21 = i15 + 2;
            int iD3 = i12 + d(i20) + a(i20, i18, i11) + iArr3[i21] + this.f36801l[i21];
            int i22 = iC2 + iD3;
            int iC7 = iD3 + c(iC6) + b(iC6, iC5, iC);
            int i23 = i15 + 3;
            int iD4 = i11 + d(i22) + a(i22, i20, i18) + iArr3[i23] + this.f36801l[i23];
            int i24 = iC + iD4;
            int iC8 = iD4 + c(iC7) + b(iC7, iC6, iC5);
            int i25 = i15 + 4;
            int iD5 = i18 + d(i24) + a(i24, i22, i20) + iArr3[i25] + this.f36801l[i25];
            i14 = iC5 + iD5;
            iC4 = iD5 + c(iC8) + b(iC8, iC7, iC6);
            int i26 = i15 + 5;
            int iD6 = i20 + d(i14) + a(i14, i24, i22) + iArr3[i26] + this.f36801l[i26];
            i13 = iC6 + iD6;
            iC3 = iD6 + c(iC4) + b(iC4, iC8, iC7);
            int i27 = i15 + 6;
            int iD7 = i22 + d(i13) + a(i13, i14, i24) + iArr3[i27] + this.f36801l[i27];
            i12 = iC7 + iD7;
            iC2 = iD7 + c(iC3) + b(iC3, iC4, iC8);
            int i28 = i15 + 7;
            int iD8 = i24 + d(i12) + a(i12, i13, i14) + iArr3[i28] + this.f36801l[i28];
            i11 = iC8 + iD8;
            iC = iD8 + c(iC2) + b(iC2, iC3, iC4);
            i15 += 8;
        }
        this.f36793d += iC;
        this.f36794e += iC2;
        this.f36795f += iC3;
        this.f36796g += iC4;
        this.f36797h += i11;
        this.f36798i += i12;
        this.f36799j += i13;
        this.f36800k += i14;
        this.f36802m = 0;
        for (int i29 = 0; i29 < 16; i29++) {
            this.f36801l[i29] = 0;
        }
    }

    @Override // org.spongycastle.crypto.digests.b
    public void processLength(long j10) {
        if (this.f36802m > 14) {
            processBlock();
        }
        int[] iArr = this.f36801l;
        iArr[14] = (int) (j10 >>> 32);
        iArr[15] = (int) j10;
    }

    @Override // org.spongycastle.crypto.digests.b
    public void processWord(byte[] bArr, int i10) {
        int i11 = (bArr[i10 + 3] & 255) | (bArr[i10] << Ascii.CAN) | ((bArr[i10 + 1] & 255) << 16) | ((bArr[i10 + 2] & 255) << 8);
        int[] iArr = this.f36801l;
        int i12 = this.f36802m;
        iArr[i12] = i11;
        int i13 = i12 + 1;
        this.f36802m = i13;
        if (i13 == 16) {
            processBlock();
        }
    }

    @Override // org.spongycastle.crypto.digests.b, org.spongycastle.crypto.m, org.spongycastle.crypto.l
    public void reset() {
        super.reset();
        this.f36793d = 1779033703;
        this.f36794e = -1150833019;
        this.f36795f = 1013904242;
        this.f36796g = -1521486534;
        this.f36797h = 1359893119;
        this.f36798i = -1694144372;
        this.f36799j = 528734635;
        this.f36800k = 1541459225;
        this.f36802m = 0;
        int i10 = 0;
        while (true) {
            int[] iArr = this.f36801l;
            if (i10 == iArr.length) {
                return;
            }
            iArr[i10] = 0;
            i10++;
        }
    }

    public h(h hVar) {
        super(hVar);
        this.f36801l = new int[64];
        g(hVar);
    }

    public h(byte[] bArr) {
        super(bArr);
        this.f36801l = new int[64];
        this.f36793d = org.spongycastle.util.i.bigEndianToInt(bArr, 16);
        this.f36794e = org.spongycastle.util.i.bigEndianToInt(bArr, 20);
        this.f36795f = org.spongycastle.util.i.bigEndianToInt(bArr, 24);
        this.f36796g = org.spongycastle.util.i.bigEndianToInt(bArr, 28);
        this.f36797h = org.spongycastle.util.i.bigEndianToInt(bArr, 32);
        this.f36798i = org.spongycastle.util.i.bigEndianToInt(bArr, 36);
        this.f36799j = org.spongycastle.util.i.bigEndianToInt(bArr, 40);
        this.f36800k = org.spongycastle.util.i.bigEndianToInt(bArr, 44);
        this.f36802m = org.spongycastle.util.i.bigEndianToInt(bArr, 48);
        for (int i10 = 0; i10 != this.f36802m; i10++) {
            this.f36801l[i10] = org.spongycastle.util.i.bigEndianToInt(bArr, (i10 * 4) + 52);
        }
    }

    @Override // org.spongycastle.crypto.digests.b, org.spongycastle.util.h
    public void reset(org.spongycastle.util.h hVar) {
        g((h) hVar);
    }
}
