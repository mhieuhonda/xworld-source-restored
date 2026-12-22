package org.bouncycastle.crypto.digests;

import org.bouncycastle.crypto.CryptoServicePurpose;
import org.bouncycastle.crypto.o;
import org.bouncycastle.crypto.u;

/* JADX INFO: loaded from: classes7.dex */
public class h extends c implements u {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int[] f35221n = {1116352408, 1899447441, -1245643825, -373957723, 961987163, 1508970993, -1841331548, -1424204075, -670586216, 310598401, 607225278, 1426881987, 1925078388, -2132889090, -1680079193, -1046744716, -459576895, -272742522, 264347078, 604807628, 770255983, 1249150122, 1555081692, 1996064986, -1740746414, -1473132947, -1341970488, -1084653625, -958395405, -710438585, 113926993, 338241895, 666307205, 773529912, 1294757372, 1396182291, 1695183700, 1986661051, -2117940946, -1838011259, -1564481375, -1474664885, -1035236496, -949202525, -778901479, -694614492, -200395387, 275423344, 430227734, 506948616, 659060556, 883997877, 958139571, 1322822218, 1537002063, 1747873779, 1955562222, 2024104815, -2067236844, -1933114872, -1866530822, -1538233109, -1090935817, -965641998};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f35222d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f35223e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f35224f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f35225g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f35226h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f35227i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f35228j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f35229k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int[] f35230l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f35231m;

    public h() {
        this(CryptoServicePurpose.ANY);
    }

    public static int a(int i10, int i11, int i12) {
        return ((~i10) & i12) ^ (i11 & i10);
    }

    public static int b(int i10, int i11, int i12) {
        return ((i10 ^ i11) & i12) | (i10 & i11);
    }

    public static int c(int i10) {
        return ((i10 << 10) | (i10 >>> 22)) ^ (((i10 >>> 2) | (i10 << 30)) ^ ((i10 >>> 13) | (i10 << 19)));
    }

    public static int d(int i10) {
        return ((i10 << 7) | (i10 >>> 25)) ^ (((i10 >>> 6) | (i10 << 26)) ^ ((i10 >>> 11) | (i10 << 21)));
    }

    public static int e(int i10) {
        return (i10 >>> 3) ^ (((i10 >>> 7) | (i10 << 25)) ^ ((i10 >>> 18) | (i10 << 14)));
    }

    public static int f(int i10) {
        return (i10 >>> 10) ^ (((i10 >>> 17) | (i10 << 15)) ^ ((i10 >>> 19) | (i10 << 13)));
    }

    public static u newInstance() {
        return new h();
    }

    @Override // org.bouncycastle.crypto.digests.c, org.bouncycastle.util.l
    public org.bouncycastle.util.l copy() {
        return new h(this);
    }

    @Override // org.bouncycastle.crypto.digests.c
    public org.bouncycastle.crypto.g cryptoServiceProperties() {
        return n.a(this, 256, this.purpose);
    }

    @Override // org.bouncycastle.crypto.digests.c, org.bouncycastle.crypto.p, org.bouncycastle.crypto.o
    public int doFinal(byte[] bArr, int i10) {
        finish();
        org.bouncycastle.util.n.intToBigEndian(this.f35222d, bArr, i10);
        org.bouncycastle.util.n.intToBigEndian(this.f35223e, bArr, i10 + 4);
        org.bouncycastle.util.n.intToBigEndian(this.f35224f, bArr, i10 + 8);
        org.bouncycastle.util.n.intToBigEndian(this.f35225g, bArr, i10 + 12);
        org.bouncycastle.util.n.intToBigEndian(this.f35226h, bArr, i10 + 16);
        org.bouncycastle.util.n.intToBigEndian(this.f35227i, bArr, i10 + 20);
        org.bouncycastle.util.n.intToBigEndian(this.f35228j, bArr, i10 + 24);
        org.bouncycastle.util.n.intToBigEndian(this.f35229k, bArr, i10 + 28);
        reset();
        return 32;
    }

    public final void g(h hVar) {
        super.copyIn(hVar);
        this.f35222d = hVar.f35222d;
        this.f35223e = hVar.f35223e;
        this.f35224f = hVar.f35224f;
        this.f35225g = hVar.f35225g;
        this.f35226h = hVar.f35226h;
        this.f35227i = hVar.f35227i;
        this.f35228j = hVar.f35228j;
        this.f35229k = hVar.f35229k;
        int[] iArr = hVar.f35230l;
        System.arraycopy(iArr, 0, this.f35230l, 0, iArr.length);
        this.f35231m = hVar.f35231m;
    }

    @Override // org.bouncycastle.crypto.digests.c, org.bouncycastle.crypto.p, org.bouncycastle.crypto.o
    public String getAlgorithmName() {
        return org.bouncycastle.pqc.crypto.xmss.n.SHA_256;
    }

    @Override // org.bouncycastle.crypto.digests.c, org.bouncycastle.crypto.p, org.bouncycastle.crypto.o
    public int getDigestSize() {
        return 32;
    }

    @Override // org.bouncycastle.crypto.u, org.bouncycastle.crypto.digests.b
    public byte[] getEncodedState() {
        int i10 = this.f35231m * 4;
        byte[] bArr = new byte[i10 + 53];
        super.populateState(bArr);
        org.bouncycastle.util.n.intToBigEndian(this.f35222d, bArr, 16);
        org.bouncycastle.util.n.intToBigEndian(this.f35223e, bArr, 20);
        org.bouncycastle.util.n.intToBigEndian(this.f35224f, bArr, 24);
        org.bouncycastle.util.n.intToBigEndian(this.f35225g, bArr, 28);
        org.bouncycastle.util.n.intToBigEndian(this.f35226h, bArr, 32);
        org.bouncycastle.util.n.intToBigEndian(this.f35227i, bArr, 36);
        org.bouncycastle.util.n.intToBigEndian(this.f35228j, bArr, 40);
        org.bouncycastle.util.n.intToBigEndian(this.f35229k, bArr, 44);
        org.bouncycastle.util.n.intToBigEndian(this.f35231m, bArr, 48);
        for (int i11 = 0; i11 != this.f35231m; i11++) {
            org.bouncycastle.util.n.intToBigEndian(this.f35230l[i11], bArr, (i11 * 4) + 52);
        }
        bArr[i10 + 52] = (byte) this.purpose.ordinal();
        return bArr;
    }

    @Override // org.bouncycastle.crypto.digests.c
    public void processBlock() {
        for (int i10 = 16; i10 <= 63; i10++) {
            int[] iArr = this.f35230l;
            int iF = f(iArr[i10 - 2]);
            int[] iArr2 = this.f35230l;
            iArr[i10] = iF + iArr2[i10 - 7] + e(iArr2[i10 - 15]) + this.f35230l[i10 - 16];
        }
        int iC = this.f35222d;
        int iC2 = this.f35223e;
        int iC3 = this.f35224f;
        int iC4 = this.f35225g;
        int i11 = this.f35226h;
        int i12 = this.f35227i;
        int i13 = this.f35228j;
        int i14 = this.f35229k;
        int i15 = 0;
        for (int i16 = 0; i16 < 8; i16++) {
            int iD = d(i11) + a(i11, i12, i13);
            int[] iArr3 = f35221n;
            int i17 = i14 + iD + iArr3[i15] + this.f35230l[i15];
            int i18 = iC4 + i17;
            int iC5 = i17 + c(iC) + b(iC, iC2, iC3);
            int i19 = i15 + 1;
            int iD2 = i13 + d(i18) + a(i18, i11, i12) + iArr3[i19] + this.f35230l[i19];
            int i20 = iC3 + iD2;
            int iC6 = iD2 + c(iC5) + b(iC5, iC, iC2);
            int i21 = i15 + 2;
            int iD3 = i12 + d(i20) + a(i20, i18, i11) + iArr3[i21] + this.f35230l[i21];
            int i22 = iC2 + iD3;
            int iC7 = iD3 + c(iC6) + b(iC6, iC5, iC);
            int i23 = i15 + 3;
            int iD4 = i11 + d(i22) + a(i22, i20, i18) + iArr3[i23] + this.f35230l[i23];
            int i24 = iC + iD4;
            int iC8 = iD4 + c(iC7) + b(iC7, iC6, iC5);
            int i25 = i15 + 4;
            int iD5 = i18 + d(i24) + a(i24, i22, i20) + iArr3[i25] + this.f35230l[i25];
            i14 = iC5 + iD5;
            iC4 = iD5 + c(iC8) + b(iC8, iC7, iC6);
            int i26 = i15 + 5;
            int iD6 = i20 + d(i14) + a(i14, i24, i22) + iArr3[i26] + this.f35230l[i26];
            i13 = iC6 + iD6;
            iC3 = iD6 + c(iC4) + b(iC4, iC8, iC7);
            int i27 = i15 + 6;
            int iD7 = i22 + d(i13) + a(i13, i14, i24) + iArr3[i27] + this.f35230l[i27];
            i12 = iC7 + iD7;
            iC2 = iD7 + c(iC3) + b(iC3, iC4, iC8);
            int i28 = i15 + 7;
            int iD8 = i24 + d(i12) + a(i12, i13, i14) + iArr3[i28] + this.f35230l[i28];
            i11 = iC8 + iD8;
            iC = iD8 + c(iC2) + b(iC2, iC3, iC4);
            i15 += 8;
        }
        this.f35222d += iC;
        this.f35223e += iC2;
        this.f35224f += iC3;
        this.f35225g += iC4;
        this.f35226h += i11;
        this.f35227i += i12;
        this.f35228j += i13;
        this.f35229k += i14;
        this.f35231m = 0;
        for (int i29 = 0; i29 < 16; i29++) {
            this.f35230l[i29] = 0;
        }
    }

    @Override // org.bouncycastle.crypto.digests.c
    public void processLength(long j10) {
        if (this.f35231m > 14) {
            processBlock();
        }
        int[] iArr = this.f35230l;
        iArr[14] = (int) (j10 >>> 32);
        iArr[15] = (int) j10;
    }

    @Override // org.bouncycastle.crypto.digests.c
    public void processWord(byte[] bArr, int i10) {
        this.f35230l[this.f35231m] = org.bouncycastle.util.n.bigEndianToInt(bArr, i10);
        int i11 = this.f35231m + 1;
        this.f35231m = i11;
        if (i11 == 16) {
            processBlock();
        }
    }

    @Override // org.bouncycastle.crypto.digests.c, org.bouncycastle.crypto.p, org.bouncycastle.crypto.o
    public void reset() {
        super.reset();
        this.f35222d = 1779033703;
        this.f35223e = -1150833019;
        this.f35224f = 1013904242;
        this.f35225g = -1521486534;
        this.f35226h = 1359893119;
        this.f35227i = -1694144372;
        this.f35228j = 528734635;
        this.f35229k = 1541459225;
        this.f35231m = 0;
        int i10 = 0;
        while (true) {
            int[] iArr = this.f35230l;
            if (i10 == iArr.length) {
                return;
            }
            iArr[i10] = 0;
            i10++;
        }
    }

    public h(CryptoServicePurpose cryptoServicePurpose) {
        super(cryptoServicePurpose);
        this.f35230l = new int[64];
        org.bouncycastle.crypto.i.checkConstraints(cryptoServiceProperties());
        reset();
    }

    public static u newInstance(CryptoServicePurpose cryptoServicePurpose) {
        return new h(cryptoServicePurpose);
    }

    @Override // org.bouncycastle.crypto.digests.c, org.bouncycastle.util.l
    public void reset(org.bouncycastle.util.l lVar) {
        g((h) lVar);
    }

    public h(h hVar) {
        super(hVar);
        this.f35230l = new int[64];
        g(hVar);
    }

    public static u newInstance(o oVar) {
        if (oVar instanceof h) {
            return new h((h) oVar);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("receiver digest not available for input type ");
        sb2.append(oVar != null ? oVar.getClass().getName() : kotlinx.serialization.json.internal.b.NULL);
        throw new IllegalArgumentException(sb2.toString());
    }

    public h(byte[] bArr) {
        super(bArr);
        this.f35230l = new int[64];
        this.f35222d = org.bouncycastle.util.n.bigEndianToInt(bArr, 16);
        this.f35223e = org.bouncycastle.util.n.bigEndianToInt(bArr, 20);
        this.f35224f = org.bouncycastle.util.n.bigEndianToInt(bArr, 24);
        this.f35225g = org.bouncycastle.util.n.bigEndianToInt(bArr, 28);
        this.f35226h = org.bouncycastle.util.n.bigEndianToInt(bArr, 32);
        this.f35227i = org.bouncycastle.util.n.bigEndianToInt(bArr, 36);
        this.f35228j = org.bouncycastle.util.n.bigEndianToInt(bArr, 40);
        this.f35229k = org.bouncycastle.util.n.bigEndianToInt(bArr, 44);
        this.f35231m = org.bouncycastle.util.n.bigEndianToInt(bArr, 48);
        for (int i10 = 0; i10 != this.f35231m; i10++) {
            this.f35230l[i10] = org.bouncycastle.util.n.bigEndianToInt(bArr, (i10 * 4) + 52);
        }
    }

    public static u newInstance(byte[] bArr) {
        return new h(bArr);
    }
}
