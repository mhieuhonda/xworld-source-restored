package org.spongycastle.crypto.digests;

/* JADX INFO: loaded from: classes7.dex */
public class e extends b implements a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f36768d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f36769e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f36770f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f36771g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int[] f36772h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f36773i;

    public e() {
        this.f36772h = new int[16];
        reset();
    }

    public final int a(int i10, int i11, int i12) {
        return ((~i10) & i12) | (i11 & i10);
    }

    public final int b(int i10, int i11, int i12) {
        return (i10 & i12) | (i11 & (~i12));
    }

    public final int c(int i10, int i11, int i12) {
        return (i10 ^ i11) ^ i12;
    }

    @Override // org.spongycastle.crypto.digests.b, org.spongycastle.util.h
    public org.spongycastle.util.h copy() {
        return new e(this);
    }

    public final int d(int i10, int i11, int i12) {
        return (i10 | (~i12)) ^ i11;
    }

    @Override // org.spongycastle.crypto.digests.b, org.spongycastle.crypto.m, org.spongycastle.crypto.l
    public int doFinal(byte[] bArr, int i10) {
        finish();
        g(this.f36768d, bArr, i10);
        g(this.f36769e, bArr, i10 + 4);
        g(this.f36770f, bArr, i10 + 8);
        g(this.f36771g, bArr, i10 + 12);
        reset();
        return 16;
    }

    public final void e(e eVar) {
        super.copyIn(eVar);
        this.f36768d = eVar.f36768d;
        this.f36769e = eVar.f36769e;
        this.f36770f = eVar.f36770f;
        this.f36771g = eVar.f36771g;
        int[] iArr = eVar.f36772h;
        System.arraycopy(iArr, 0, this.f36772h, 0, iArr.length);
        this.f36773i = eVar.f36773i;
    }

    public final int f(int i10, int i11) {
        return (i10 >>> (32 - i11)) | (i10 << i11);
    }

    public final void g(int i10, byte[] bArr, int i11) {
        bArr[i11] = (byte) i10;
        bArr[i11 + 1] = (byte) (i10 >>> 8);
        bArr[i11 + 2] = (byte) (i10 >>> 16);
        bArr[i11 + 3] = (byte) (i10 >>> 24);
    }

    @Override // org.spongycastle.crypto.digests.b, org.spongycastle.crypto.m, org.spongycastle.crypto.l
    public String getAlgorithmName() {
        return "MD5";
    }

    @Override // org.spongycastle.crypto.digests.b, org.spongycastle.crypto.m, org.spongycastle.crypto.l
    public int getDigestSize() {
        return 16;
    }

    @Override // org.spongycastle.crypto.digests.a
    public byte[] getEncodedState() {
        byte[] bArr = new byte[(this.f36773i * 4) + 36];
        super.populateState(bArr);
        org.spongycastle.util.i.intToBigEndian(this.f36768d, bArr, 16);
        org.spongycastle.util.i.intToBigEndian(this.f36769e, bArr, 20);
        org.spongycastle.util.i.intToBigEndian(this.f36770f, bArr, 24);
        org.spongycastle.util.i.intToBigEndian(this.f36771g, bArr, 28);
        org.spongycastle.util.i.intToBigEndian(this.f36773i, bArr, 32);
        for (int i10 = 0; i10 != this.f36773i; i10++) {
            org.spongycastle.util.i.intToBigEndian(this.f36772h[i10], bArr, (i10 * 4) + 36);
        }
        return bArr;
    }

    @Override // org.spongycastle.crypto.digests.b
    public void processBlock() {
        int i10 = this.f36768d;
        int i11 = this.f36769e;
        int i12 = this.f36770f;
        int i13 = this.f36771g;
        int iF = f(((i10 + a(i11, i12, i13)) + this.f36772h[0]) - 680876936, 7) + i11;
        int iF2 = f(((i13 + a(iF, i11, i12)) + this.f36772h[1]) - 389564586, 12) + iF;
        int iF3 = f(i12 + a(iF2, iF, i11) + this.f36772h[2] + 606105819, 17) + iF2;
        int iF4 = f(((i11 + a(iF3, iF2, iF)) + this.f36772h[3]) - 1044525330, 22) + iF3;
        int iF5 = f(((iF + a(iF4, iF3, iF2)) + this.f36772h[4]) - 176418897, 7) + iF4;
        int iF6 = f(iF2 + a(iF5, iF4, iF3) + this.f36772h[5] + 1200080426, 12) + iF5;
        int iF7 = f(((iF3 + a(iF6, iF5, iF4)) + this.f36772h[6]) - 1473231341, 17) + iF6;
        int iF8 = f(((iF4 + a(iF7, iF6, iF5)) + this.f36772h[7]) - 45705983, 22) + iF7;
        int iF9 = f(iF5 + a(iF8, iF7, iF6) + this.f36772h[8] + 1770035416, 7) + iF8;
        int iF10 = f(((iF6 + a(iF9, iF8, iF7)) + this.f36772h[9]) - 1958414417, 12) + iF9;
        int iF11 = f(((iF7 + a(iF10, iF9, iF8)) + this.f36772h[10]) - 42063, 17) + iF10;
        int iF12 = f(((iF8 + a(iF11, iF10, iF9)) + this.f36772h[11]) - 1990404162, 22) + iF11;
        int iF13 = f(iF9 + a(iF12, iF11, iF10) + this.f36772h[12] + 1804603682, 7) + iF12;
        int iF14 = f(((iF10 + a(iF13, iF12, iF11)) + this.f36772h[13]) - 40341101, 12) + iF13;
        int iF15 = f(((iF11 + a(iF14, iF13, iF12)) + this.f36772h[14]) - 1502002290, 17) + iF14;
        int iF16 = f(iF12 + a(iF15, iF14, iF13) + this.f36772h[15] + 1236535329, 22) + iF15;
        int iF17 = f(((iF13 + b(iF16, iF15, iF14)) + this.f36772h[1]) - 165796510, 5) + iF16;
        int iF18 = f(((iF14 + b(iF17, iF16, iF15)) + this.f36772h[6]) - 1069501632, 9) + iF17;
        int iF19 = f(iF15 + b(iF18, iF17, iF16) + this.f36772h[11] + 643717713, 14) + iF18;
        int iF20 = f(((iF16 + b(iF19, iF18, iF17)) + this.f36772h[0]) - 373897302, 20) + iF19;
        int iF21 = f(((iF17 + b(iF20, iF19, iF18)) + this.f36772h[5]) - 701558691, 5) + iF20;
        int iF22 = f(iF18 + b(iF21, iF20, iF19) + this.f36772h[10] + 38016083, 9) + iF21;
        int iF23 = f(((iF19 + b(iF22, iF21, iF20)) + this.f36772h[15]) - 660478335, 14) + iF22;
        int iF24 = f(((iF20 + b(iF23, iF22, iF21)) + this.f36772h[4]) - 405537848, 20) + iF23;
        int iF25 = f(iF21 + b(iF24, iF23, iF22) + this.f36772h[9] + 568446438, 5) + iF24;
        int iF26 = f(((iF22 + b(iF25, iF24, iF23)) + this.f36772h[14]) - 1019803690, 9) + iF25;
        int iF27 = f(((iF23 + b(iF26, iF25, iF24)) + this.f36772h[3]) - 187363961, 14) + iF26;
        int iF28 = f(iF24 + b(iF27, iF26, iF25) + this.f36772h[8] + 1163531501, 20) + iF27;
        int iF29 = f(((iF25 + b(iF28, iF27, iF26)) + this.f36772h[13]) - 1444681467, 5) + iF28;
        int iF30 = f(((iF26 + b(iF29, iF28, iF27)) + this.f36772h[2]) - 51403784, 9) + iF29;
        int iF31 = f(iF27 + b(iF30, iF29, iF28) + this.f36772h[7] + 1735328473, 14) + iF30;
        int iF32 = f(((iF28 + b(iF31, iF30, iF29)) + this.f36772h[12]) - 1926607734, 20) + iF31;
        int iF33 = f(((iF29 + c(iF32, iF31, iF30)) + this.f36772h[5]) - 378558, 4) + iF32;
        int iF34 = f(((iF30 + c(iF33, iF32, iF31)) + this.f36772h[8]) - 2022574463, 11) + iF33;
        int iF35 = f(iF31 + c(iF34, iF33, iF32) + this.f36772h[11] + 1839030562, 16) + iF34;
        int iF36 = f(((iF32 + c(iF35, iF34, iF33)) + this.f36772h[14]) - 35309556, 23) + iF35;
        int iF37 = f(((iF33 + c(iF36, iF35, iF34)) + this.f36772h[1]) - 1530992060, 4) + iF36;
        int iF38 = f(iF34 + c(iF37, iF36, iF35) + this.f36772h[4] + 1272893353, 11) + iF37;
        int iF39 = f(((iF35 + c(iF38, iF37, iF36)) + this.f36772h[7]) - 155497632, 16) + iF38;
        int iF40 = f(((iF36 + c(iF39, iF38, iF37)) + this.f36772h[10]) - 1094730640, 23) + iF39;
        int iF41 = f(iF37 + c(iF40, iF39, iF38) + this.f36772h[13] + 681279174, 4) + iF40;
        int iF42 = f(((iF38 + c(iF41, iF40, iF39)) + this.f36772h[0]) - 358537222, 11) + iF41;
        int iF43 = f(((iF39 + c(iF42, iF41, iF40)) + this.f36772h[3]) - 722521979, 16) + iF42;
        int iF44 = f(iF40 + c(iF43, iF42, iF41) + this.f36772h[6] + 76029189, 23) + iF43;
        int iF45 = f(((iF41 + c(iF44, iF43, iF42)) + this.f36772h[9]) - 640364487, 4) + iF44;
        int iF46 = f(((iF42 + c(iF45, iF44, iF43)) + this.f36772h[12]) - 421815835, 11) + iF45;
        int iF47 = f(iF43 + c(iF46, iF45, iF44) + this.f36772h[15] + 530742520, 16) + iF46;
        int iF48 = f(((iF44 + c(iF47, iF46, iF45)) + this.f36772h[2]) - 995338651, 23) + iF47;
        int iF49 = f(((iF45 + d(iF48, iF47, iF46)) + this.f36772h[0]) - 198630844, 6) + iF48;
        int iF50 = f(iF46 + d(iF49, iF48, iF47) + this.f36772h[7] + 1126891415, 10) + iF49;
        int iF51 = f(((iF47 + d(iF50, iF49, iF48)) + this.f36772h[14]) - 1416354905, 15) + iF50;
        int iF52 = f(((iF48 + d(iF51, iF50, iF49)) + this.f36772h[5]) - 57434055, 21) + iF51;
        int iF53 = f(iF49 + d(iF52, iF51, iF50) + this.f36772h[12] + 1700485571, 6) + iF52;
        int iF54 = f(((iF50 + d(iF53, iF52, iF51)) + this.f36772h[3]) - 1894986606, 10) + iF53;
        int iF55 = f(((iF51 + d(iF54, iF53, iF52)) + this.f36772h[10]) - 1051523, 15) + iF54;
        int iF56 = f(((iF52 + d(iF55, iF54, iF53)) + this.f36772h[1]) - 2054922799, 21) + iF55;
        int iF57 = f(iF53 + d(iF56, iF55, iF54) + this.f36772h[8] + 1873313359, 6) + iF56;
        int iF58 = f(((iF54 + d(iF57, iF56, iF55)) + this.f36772h[15]) - 30611744, 10) + iF57;
        int iF59 = f(((iF55 + d(iF58, iF57, iF56)) + this.f36772h[6]) - 1560198380, 15) + iF58;
        int iF60 = f(iF56 + d(iF59, iF58, iF57) + this.f36772h[13] + 1309151649, 21) + iF59;
        int iF61 = f(((iF57 + d(iF60, iF59, iF58)) + this.f36772h[4]) - 145523070, 6) + iF60;
        int iF62 = f(((iF58 + d(iF61, iF60, iF59)) + this.f36772h[11]) - 1120210379, 10) + iF61;
        int iF63 = f(iF59 + d(iF62, iF61, iF60) + this.f36772h[2] + 718787259, 15) + iF62;
        int iF64 = f(((iF60 + d(iF63, iF62, iF61)) + this.f36772h[9]) - 343485551, 21) + iF63;
        this.f36768d += iF61;
        this.f36769e += iF64;
        this.f36770f += iF63;
        this.f36771g += iF62;
        this.f36773i = 0;
        int i14 = 0;
        while (true) {
            int[] iArr = this.f36772h;
            if (i14 == iArr.length) {
                return;
            }
            iArr[i14] = 0;
            i14++;
        }
    }

    @Override // org.spongycastle.crypto.digests.b
    public void processLength(long j10) {
        if (this.f36773i > 14) {
            processBlock();
        }
        int[] iArr = this.f36772h;
        iArr[14] = (int) j10;
        iArr[15] = (int) (j10 >>> 32);
    }

    @Override // org.spongycastle.crypto.digests.b
    public void processWord(byte[] bArr, int i10) {
        int[] iArr = this.f36772h;
        int i11 = this.f36773i;
        int i12 = i11 + 1;
        this.f36773i = i12;
        iArr[i11] = ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
        if (i12 == 16) {
            processBlock();
        }
    }

    @Override // org.spongycastle.crypto.digests.b, org.spongycastle.crypto.m, org.spongycastle.crypto.l
    public void reset() {
        super.reset();
        this.f36768d = 1732584193;
        this.f36769e = -271733879;
        this.f36770f = -1732584194;
        this.f36771g = 271733878;
        this.f36773i = 0;
        int i10 = 0;
        while (true) {
            int[] iArr = this.f36772h;
            if (i10 == iArr.length) {
                return;
            }
            iArr[i10] = 0;
            i10++;
        }
    }

    public e(byte[] bArr) {
        super(bArr);
        this.f36772h = new int[16];
        this.f36768d = org.spongycastle.util.i.bigEndianToInt(bArr, 16);
        this.f36769e = org.spongycastle.util.i.bigEndianToInt(bArr, 20);
        this.f36770f = org.spongycastle.util.i.bigEndianToInt(bArr, 24);
        this.f36771g = org.spongycastle.util.i.bigEndianToInt(bArr, 28);
        this.f36773i = org.spongycastle.util.i.bigEndianToInt(bArr, 32);
        for (int i10 = 0; i10 != this.f36773i; i10++) {
            this.f36772h[i10] = org.spongycastle.util.i.bigEndianToInt(bArr, (i10 * 4) + 36);
        }
    }

    @Override // org.spongycastle.crypto.digests.b, org.spongycastle.util.h
    public void reset(org.spongycastle.util.h hVar) {
        e((e) hVar);
    }

    public e(e eVar) {
        super(eVar);
        this.f36772h = new int[16];
        e(eVar);
    }
}
