package gh;

import com.facebook.appevents.UserDataStore;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import fh.a;
import java.security.SecureRandom;
import org.bouncycastle.crypto.digests.k;
import org.bouncycastle.crypto.o;

/* JADX INFO: loaded from: classes7.dex */
public abstract class b {
    public static final int PREHASH_SIZE = 64;
    public static final int PUBLIC_KEY_SIZE = 32;
    public static final int SECRET_KEY_SIZE = 32;
    public static final int SIGNATURE_SIZE = 64;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f25279a = {83, 105, 103, 69, 100, 50, 53, 53, 49, 57, 32, 110, 111, 32, 69, 100, 50, 53, 53, 49, 57, 32, 99, 111, 108, 108, 105, 115, 105, 111, 110, 115};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f25280b = {-19, -1, -1, -1, -1, -1, -1, Integer.MAX_VALUE};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f25281c = {1886001095, 1339575613, 1980447930, 258412557, -95215574, -959694548, 2013120334, 2047061138};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f25282d = {-1886001114, -1339575614, -1980447931, -258412558, 95215573, 959694547, -2013120335, 100422509};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f25283e = {52811034, 25909283, 8072341, 50637101, 13785486, 30858332, 20483199, 20966410, 43936626, 4379245};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[] f25284f = {40265304, 26843545, 6710886, 53687091, 13421772, 40265318, 26843545, 6710886, 53687091, 13421772};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int[] f25285g = {12052516, 1174424, 4087752, 38672185, 20040971, 21899680, 55468344, 20105554, 66708015, 9981791};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int[] f25286h = {66430571, 45040722, 4842939, 15895846, 18981244, 46308410, 4697481, 8903007, 53646190, 12474675};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[] f25287i = {56195235, 47411844, 25868126, 40503822, 57364, 58321048, 30416477, 31930572, 57760639, 10749657};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int[] f25288j = {45281625, 27714825, 18181821, 13898781, 114729, 49533232, 60832955, 30306712, 48412415, 4722099};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int[] f25289k = {23454386, 55429651, 2809210, 27797563, 229458, 31957600, 54557047, 27058993, 29715967, 9444199};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Object f25290l = new Object();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static e[] f25291m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static e[] f25292n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static int[] f25293o = null;

    /* JADX INFO: renamed from: gh.b$b, reason: collision with other inner class name */
    public static class C0381b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int[] f25294a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int[] f25295b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int[] f25296c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int[] f25297d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int[] f25298e;

        public C0381b() {
            this.f25294a = fh.b.create();
            this.f25295b = fh.b.create();
            this.f25296c = fh.b.create();
            this.f25297d = fh.b.create();
            this.f25298e = fh.b.create();
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int[] f25299a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int[] f25300b;

        public c() {
            this.f25299a = fh.b.create();
            this.f25300b = fh.b.create();
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int[] f25301a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int[] f25302b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int[] f25303c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int[] f25304d;

        public d() {
            this.f25301a = fh.b.create();
            this.f25302b = fh.b.create();
            this.f25303c = fh.b.create();
            this.f25304d = fh.b.create();
        }
    }

    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int[] f25305a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int[] f25306b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int[] f25307c;

        public e() {
            this.f25305a = fh.b.create();
            this.f25306b = fh.b.create();
            this.f25307c = fh.b.create();
        }
    }

    public static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int[] f25308a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int[] f25309b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int[] f25310c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int[] f25311d;

        public f() {
            this.f25308a = fh.b.create();
            this.f25309b = fh.b.create();
            this.f25310c = fh.b.create();
            this.f25311d = fh.b.create();
        }
    }

    public static class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int[] f25312a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int[] f25313b;

        public g() {
            this.f25312a = fh.b.create();
            this.f25313b = fh.b.create();
        }
    }

    public static final class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int[] f25314a;

        public h(int[] iArr) {
            this.f25314a = iArr;
        }
    }

    public static void A(boolean z10, f fVar, C0381b c0381b, g gVar) {
        int[] iArr;
        int[] iArr2;
        int[] iArr3 = c0381b.f25294a;
        int[] iArr4 = c0381b.f25295b;
        int[] iArr5 = gVar.f25312a;
        int[] iArr6 = c0381b.f25296c;
        int[] iArr7 = c0381b.f25297d;
        int[] iArr8 = c0381b.f25298e;
        if (z10) {
            iArr2 = iArr3;
            iArr = iArr4;
        } else {
            iArr = iArr3;
            iArr2 = iArr4;
        }
        fh.b.apm(iArr4, iArr3, iArr4, iArr3);
        fh.b.mul(iArr, fVar.f25308a, iArr);
        fh.b.mul(iArr2, fVar.f25309b, iArr2);
        fh.b.mul(c0381b.f25297d, c0381b.f25298e, iArr5);
        fh.b.mul(iArr5, fVar.f25310c, iArr5);
        fh.b.mul(c0381b.f25296c, fVar.f25311d, iArr6);
        fh.b.apm(iArr4, iArr3, iArr8, iArr7);
        fh.b.apm(iArr6, iArr5, iArr2, iArr);
        fh.b.mul(iArr3, iArr4, c0381b.f25296c);
        fh.b.mul(iArr3, iArr7, c0381b.f25294a);
        fh.b.mul(iArr4, iArr8, c0381b.f25295b);
    }

    public static void B(C0381b c0381b, d dVar) {
        fh.b.copy(c0381b.f25294a, 0, dVar.f25301a, 0);
        fh.b.copy(c0381b.f25295b, 0, dVar.f25302b, 0);
        fh.b.copy(c0381b.f25296c, 0, dVar.f25303c, 0);
        fh.b.mul(c0381b.f25297d, c0381b.f25298e, dVar.f25304d);
    }

    public static void C(c cVar, d dVar) {
        fh.b.copy(cVar.f25299a, 0, dVar.f25301a, 0);
        fh.b.copy(cVar.f25300b, 0, dVar.f25302b, 0);
        fh.b.one(dVar.f25303c);
        fh.b.mul(cVar.f25299a, cVar.f25300b, dVar.f25304d);
    }

    public static void D(d dVar, f fVar) {
        fh.b.apm(dVar.f25302b, dVar.f25301a, fVar.f25309b, fVar.f25308a);
        fh.b.mul(dVar.f25304d, f25288j, fVar.f25310c);
        int[] iArr = dVar.f25303c;
        fh.b.add(iArr, iArr, fVar.f25311d);
    }

    public static void E(C0381b c0381b) {
        int[] iArr = c0381b.f25294a;
        int[] iArr2 = c0381b.f25295b;
        int[] iArr3 = c0381b.f25296c;
        int[] iArr4 = c0381b.f25297d;
        int[] iArr5 = c0381b.f25298e;
        fh.b.add(iArr, iArr2, iArr4);
        fh.b.sqr(c0381b.f25294a, iArr);
        fh.b.sqr(c0381b.f25295b, iArr2);
        fh.b.sqr(c0381b.f25296c, iArr3);
        fh.b.add(iArr3, iArr3, iArr3);
        fh.b.apm(iArr, iArr2, iArr5, iArr2);
        fh.b.sqr(iArr4, iArr4);
        fh.b.sub(iArr5, iArr4, iArr4);
        fh.b.add(iArr3, iArr2, iArr);
        fh.b.carry(iArr);
        fh.b.mul(iArr, iArr2, c0381b.f25296c);
        fh.b.mul(iArr, iArr4, c0381b.f25294a);
        fh.b.mul(iArr2, iArr5, c0381b.f25295b);
    }

    public static void F(int i10, int i11, e eVar) {
        int i12 = i10 * 240;
        for (int i13 = 0; i13 < 8; i13++) {
            int i14 = ((i13 ^ i11) - 1) >> 31;
            fh.b.cmov(i14, f25293o, i12, eVar.f25305a, 0);
            fh.b.cmov(i14, f25293o, i12 + 10, eVar.f25306b, 0);
            fh.b.cmov(i14, f25293o, i12 + 20, eVar.f25307c, 0);
            i12 += 30;
        }
    }

    public static void G(c cVar, d[] dVarArr, int i10, int i11, g gVar) {
        d dVar = new d();
        dVarArr[i10] = dVar;
        C(cVar, dVar);
        d dVar2 = new d();
        d dVar3 = dVarArr[i10];
        x(dVar3, dVar3, dVar2, gVar);
        for (int i12 = 1; i12 < i11; i12++) {
            int i13 = i10 + i12;
            d dVar4 = dVarArr[i13 - 1];
            d dVar5 = new d();
            dVarArr[i13] = dVar5;
            x(dVar4, dVar2, dVar5, gVar);
        }
    }

    public static void H(c cVar, f[] fVarArr, int i10, g gVar) {
        d dVar = new d();
        C(cVar, dVar);
        d dVar2 = new d();
        x(dVar, dVar, dVar2, gVar);
        int i11 = 0;
        while (true) {
            f fVar = new f();
            fVarArr[i11] = fVar;
            D(dVar, fVar);
            i11++;
            if (i11 == i10) {
                return;
            } else {
                x(dVar, dVar2, dVar, gVar);
            }
        }
    }

    public static void I(C0381b c0381b) {
        fh.b.zero(c0381b.f25294a);
        fh.b.one(c0381b.f25295b);
        fh.b.one(c0381b.f25296c);
        fh.b.zero(c0381b.f25297d);
        fh.b.one(c0381b.f25298e);
    }

    public static void J(byte[] bArr, int i10, byte[] bArr2) {
        System.arraycopy(bArr, i10, bArr2, 0, 32);
        bArr2[0] = (byte) (bArr2[0] & 248);
        byte b10 = (byte) (bArr2[31] & 127);
        bArr2[31] = b10;
        bArr2[31] = (byte) (b10 | SignedBytes.MAX_POWER_OF_TWO);
    }

    public static void K(byte[] bArr, C0381b c0381b) {
        precompute();
        int[] iArr = new int[8];
        gh.d.b(bArr, iArr);
        gh.d.h(256, iArr);
        o(iArr);
        e eVar = new e();
        g gVar = new g();
        I(c0381b);
        int i10 = 28;
        int i11 = 0;
        while (true) {
            int i12 = 0;
            while (i12 < 8) {
                int i13 = iArr[i12] >>> i10;
                int i14 = (i13 >>> 3) & 1;
                F(i12, (i13 ^ (-i14)) & 7, eVar);
                int i15 = i11 ^ i14;
                fh.b.cnegate(i15, c0381b.f25294a);
                fh.b.cnegate(i15, c0381b.f25297d);
                y(eVar, c0381b, gVar);
                i12++;
                i11 = i14;
            }
            i10 -= 4;
            if (i10 < 0) {
                fh.b.cnegate(i11, c0381b.f25294a);
                fh.b.cnegate(i11, c0381b.f25297d);
                return;
            }
            E(c0381b);
        }
    }

    public static void L(byte[] bArr, byte[] bArr2, int i10) {
        C0381b c0381b = new C0381b();
        K(bArr, c0381b);
        if (m(c0381b, bArr2, i10) == 0) {
            throw new IllegalStateException();
        }
    }

    public static void M(c cVar, C0381b c0381b) {
        byte[] bArr = new byte[253];
        gh.d.c(4, bArr);
        f[] fVarArr = new f[4];
        g gVar = new g();
        H(cVar, fVarArr, 4, gVar);
        I(c0381b);
        int i10 = 252;
        while (true) {
            byte b10 = bArr[i10];
            if (b10 != 0) {
                A(b10 < 0, fVarArr[(b10 >> 1) ^ (b10 >> Ascii.US)], c0381b, gVar);
            }
            i10--;
            if (i10 < 0) {
                return;
            } else {
                E(c0381b);
            }
        }
    }

    public static void N(int[] iArr, int[] iArr2, c cVar, int[] iArr3, c cVar2, C0381b c0381b) {
        int i10;
        precompute();
        byte[] bArr = new byte[256];
        int i11 = 128;
        byte[] bArr2 = new byte[128];
        byte[] bArr3 = new byte[128];
        gh.g.a(iArr, 6, bArr);
        gh.g.a(iArr2, 4, bArr2);
        gh.g.a(iArr3, 4, bArr3);
        f[] fVarArr = new f[4];
        f[] fVarArr2 = new f[4];
        g gVar = new g();
        H(cVar, fVarArr, 4, gVar);
        H(cVar2, fVarArr2, 4, gVar);
        I(c0381b);
        while (true) {
            i10 = i11 - 1;
            if (i10 < 0 || (bArr[i10] | bArr[i11 + 127] | bArr2[i10] | bArr3[i10]) != 0) {
                break;
            } else {
                i11 = i10;
            }
        }
        while (i10 >= 0) {
            byte b10 = bArr[i10];
            if (b10 != 0) {
                z(b10 < 0, f25291m[(b10 >> 1) ^ (b10 >> Ascii.US)], c0381b, gVar);
            }
            byte b11 = bArr[i10 + 128];
            if (b11 != 0) {
                z(b11 < 0, f25292n[(b11 >> 1) ^ (b11 >> Ascii.US)], c0381b, gVar);
            }
            byte b12 = bArr2[i10];
            if (b12 != 0) {
                A(b12 < 0, fVarArr[(b12 >> 1) ^ (b12 >> Ascii.US)], c0381b, gVar);
            }
            byte b13 = bArr3[i10];
            if (b13 != 0) {
                A(b13 < 0, fVarArr2[(b13 >> 1) ^ (b13 >> Ascii.US)], c0381b, gVar);
            }
            E(c0381b);
            i10--;
        }
        E(c0381b);
        E(c0381b);
    }

    public static byte[] a(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        int[] iArr = new int[16];
        gh.d.b(bArr, iArr);
        int[] iArr2 = new int[8];
        gh.d.b(bArr2, iArr2);
        int[] iArr3 = new int[8];
        gh.d.b(bArr3, iArr3);
        hh.h.mulAddTo(iArr2, iArr3, iArr);
        byte[] bArr4 = new byte[64];
        gh.a.g(iArr, 0, 16, bArr4, 0);
        return gh.d.f(bArr4);
    }

    public static boolean b(byte[] bArr, byte b10) {
        if (bArr == null && b10 == 0) {
            return true;
        }
        return bArr != null && bArr.length < 256;
    }

    public static int c(C0381b c0381b) {
        int[] iArrCreate = fh.b.create();
        int[] iArrCreate2 = fh.b.create();
        int[] iArrCreate3 = fh.b.create();
        int[] iArrCreate4 = fh.b.create();
        fh.b.sqr(c0381b.f25294a, iArrCreate2);
        fh.b.sqr(c0381b.f25295b, iArrCreate3);
        fh.b.sqr(c0381b.f25296c, iArrCreate4);
        fh.b.mul(iArrCreate2, iArrCreate3, iArrCreate);
        fh.b.sub(iArrCreate2, iArrCreate3, iArrCreate2);
        fh.b.mul(iArrCreate2, iArrCreate4, iArrCreate2);
        fh.b.sqr(iArrCreate4, iArrCreate4);
        fh.b.mul(iArrCreate, f25287i, iArrCreate);
        fh.b.add(iArrCreate, iArrCreate4, iArrCreate);
        fh.b.add(iArrCreate, iArrCreate2, iArrCreate);
        fh.b.normalize(iArrCreate);
        fh.b.normalize(iArrCreate3);
        fh.b.normalize(iArrCreate4);
        return fh.b.isZero(iArrCreate) & (~fh.b.isZero(iArrCreate3)) & (~fh.b.isZero(iArrCreate4));
    }

    public static o createPrehash() {
        return i();
    }

    public static int d(c cVar) {
        int[] iArrCreate = fh.b.create();
        int[] iArrCreate2 = fh.b.create();
        int[] iArrCreate3 = fh.b.create();
        fh.b.sqr(cVar.f25299a, iArrCreate2);
        fh.b.sqr(cVar.f25300b, iArrCreate3);
        fh.b.mul(iArrCreate2, iArrCreate3, iArrCreate);
        fh.b.sub(iArrCreate2, iArrCreate3, iArrCreate2);
        fh.b.mul(iArrCreate, f25287i, iArrCreate);
        fh.b.addOne(iArrCreate);
        fh.b.add(iArrCreate, iArrCreate2, iArrCreate);
        fh.b.normalize(iArrCreate);
        fh.b.normalize(iArrCreate3);
        return fh.b.isZero(iArrCreate) & (~fh.b.isZero(iArrCreate3));
    }

    public static boolean e(byte[] bArr) {
        int iC = gh.a.c(bArr, 28) & Integer.MAX_VALUE;
        int i10 = f25280b[7] ^ iC;
        int i11 = f25281c[7] ^ iC;
        int i12 = f25282d[7] ^ iC;
        for (int i13 = 6; i13 > 0; i13--) {
            int iC2 = gh.a.c(bArr, i13 * 4);
            iC |= iC2;
            i10 |= f25280b[i13] ^ iC2;
            i11 |= f25281c[i13] ^ iC2;
            i12 |= iC2 ^ f25282d[i13];
        }
        int iC3 = gh.a.c(bArr, 0);
        if (iC == 0 && iC3 - Integer.MIN_VALUE <= -2147483647) {
            return false;
        }
        if (i10 == 0 && Integer.MIN_VALUE + iC3 >= f25280b[0] - (-2147483647)) {
            return false;
        }
        return (((f25281c[0] ^ iC3) | i11) != 0) & (((iC3 ^ f25282d[0]) | i12) != 0);
    }

    public static void encodePublicPoint(h hVar, byte[] bArr, int i10) {
        fh.b.encode(hVar.f25314a, 10, bArr, i10);
        int i11 = i10 + 31;
        bArr[i11] = (byte) (((hVar.f25314a[0] & 1) << 7) | bArr[i11]);
    }

    public static boolean f(c cVar) {
        C0381b c0381b = new C0381b();
        M(cVar, c0381b);
        return w(c0381b);
    }

    public static boolean g(byte[] bArr) {
        if ((gh.a.c(bArr, 28) & Integer.MAX_VALUE) < f25280b[7]) {
            return true;
        }
        int[] iArr = new int[8];
        gh.a.d(bArr, 0, iArr, 0, 8);
        iArr[7] = iArr[7] & Integer.MAX_VALUE;
        return !hh.h.gte(iArr, r2);
    }

    public static void generatePrivateKey(SecureRandom secureRandom, byte[] bArr) {
        if (bArr.length != 32) {
            throw new IllegalArgumentException("k");
        }
        secureRandom.nextBytes(bArr);
    }

    public static h generatePublicKey(byte[] bArr, int i10) {
        o oVarI = i();
        byte[] bArr2 = new byte[64];
        oVarI.update(bArr, i10, 32);
        oVarI.doFinal(bArr2, 0);
        byte[] bArr3 = new byte[32];
        J(bArr2, 0, bArr3);
        C0381b c0381b = new C0381b();
        K(bArr3, c0381b);
        c cVar = new c();
        v(c0381b, cVar);
        if (d(cVar) != 0) {
            return n(cVar);
        }
        throw new IllegalStateException();
    }

    public static byte[] h(byte[] bArr, int i10, int i11) {
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, i10, bArr2, 0, i11);
        return bArr2;
    }

    public static o i() {
        k kVar = new k();
        if (kVar.getDigestSize() == 64) {
            return kVar;
        }
        throw new IllegalStateException();
    }

    public static boolean j(byte[] bArr, boolean z10, c cVar) {
        int i10 = (bArr[31] & 128) >>> 7;
        fh.b.decode(bArr, cVar.f25300b);
        int[] iArrCreate = fh.b.create();
        int[] iArrCreate2 = fh.b.create();
        fh.b.sqr(cVar.f25300b, iArrCreate);
        fh.b.mul(f25287i, iArrCreate, iArrCreate2);
        fh.b.subOne(iArrCreate);
        fh.b.addOne(iArrCreate2);
        if (!fh.b.sqrtRatioVar(iArrCreate, iArrCreate2, cVar.f25299a)) {
            return false;
        }
        fh.b.normalize(cVar.f25299a);
        if (i10 == 1 && fh.b.isZeroVar(cVar.f25299a)) {
            return false;
        }
        int[] iArr = cVar.f25299a;
        if (z10 ^ (i10 != (iArr[0] & 1))) {
            fh.b.negate(iArr, iArr);
            fh.b.normalize(cVar.f25299a);
        }
        return true;
    }

    public static void k(o oVar, byte b10, byte[] bArr) {
        byte[] bArr2 = f25279a;
        int length = bArr2.length;
        int i10 = length + 2;
        int length2 = bArr.length + i10;
        byte[] bArr3 = new byte[length2];
        System.arraycopy(bArr2, 0, bArr3, 0, length);
        bArr3[length] = b10;
        bArr3[length + 1] = (byte) bArr.length;
        System.arraycopy(bArr, 0, bArr3, i10, bArr.length);
        oVar.update(bArr3, 0, length2);
    }

    public static void l(c cVar, byte[] bArr, int i10) {
        fh.b.encode(cVar.f25300b, bArr, i10);
        int i11 = i10 + 31;
        bArr[i11] = (byte) (((cVar.f25299a[0] & 1) << 7) | bArr[i11]);
    }

    public static int m(C0381b c0381b, byte[] bArr, int i10) {
        c cVar = new c();
        v(c0381b, cVar);
        int iD = d(cVar);
        l(cVar, bArr, i10);
        return iD;
    }

    public static h n(c cVar) {
        int[] iArr = new int[20];
        fh.b.copy(cVar.f25299a, 0, iArr, 0);
        fh.b.copy(cVar.f25300b, 0, iArr, 10);
        return new h(iArr);
    }

    public static void o(int[] iArr) {
        for (int i10 = 0; i10 < iArr.length; i10++) {
            iArr[i10] = hh.b.shuffle2(iArr[i10]);
        }
    }

    public static void p(o oVar, byte[] bArr, byte[] bArr2, byte[] bArr3, int i10, byte[] bArr4, byte b10, byte[] bArr5, int i11, int i12, byte[] bArr6, int i13) {
        if (bArr4 != null) {
            k(oVar, b10, bArr4);
        }
        oVar.update(bArr, 32, 32);
        oVar.update(bArr5, i11, i12);
        oVar.doFinal(bArr, 0);
        byte[] bArrF = gh.d.f(bArr);
        byte[] bArr7 = new byte[32];
        L(bArrF, bArr7, 0);
        if (bArr4 != null) {
            k(oVar, b10, bArr4);
        }
        oVar.update(bArr7, 0, 32);
        oVar.update(bArr3, i10, 32);
        oVar.update(bArr5, i11, i12);
        oVar.doFinal(bArr, 0);
        byte[] bArrA = a(bArrF, gh.d.f(bArr), bArr2);
        System.arraycopy(bArr7, 0, bArr6, i13, 32);
        System.arraycopy(bArrA, 0, bArr6, i13 + 32, 32);
    }

    public static void precompute() {
        synchronized (f25290l) {
            try {
                if (f25293o == null) {
                    d[] dVarArr = new d[96];
                    g gVar = new g();
                    c cVar = new c();
                    int[] iArr = f25283e;
                    int i10 = 0;
                    fh.b.copy(iArr, 0, cVar.f25299a, 0);
                    int[] iArr2 = f25284f;
                    fh.b.copy(iArr2, 0, cVar.f25300b, 0);
                    G(cVar, dVarArr, 0, 16, gVar);
                    c cVar2 = new c();
                    fh.b.copy(f25285g, 0, cVar2.f25299a, 0);
                    fh.b.copy(f25286h, 0, cVar2.f25300b, 0);
                    G(cVar2, dVarArr, 16, 16, gVar);
                    C0381b c0381b = new C0381b();
                    fh.b.copy(iArr, 0, c0381b.f25294a, 0);
                    fh.b.copy(iArr2, 0, c0381b.f25295b, 0);
                    fh.b.one(c0381b.f25296c);
                    fh.b.copy(c0381b.f25294a, 0, c0381b.f25297d, 0);
                    fh.b.copy(c0381b.f25295b, 0, c0381b.f25298e, 0);
                    int i11 = 4;
                    d[] dVarArr2 = new d[4];
                    for (int i12 = 0; i12 < 4; i12++) {
                        dVarArr2[i12] = new d();
                    }
                    d dVar = new d();
                    int i13 = 0;
                    int i14 = 32;
                    while (i13 < 8) {
                        int i15 = i14 + 1;
                        d dVar2 = new d();
                        dVarArr[i14] = dVar2;
                        int i16 = i10;
                        while (i16 < i11) {
                            if (i16 == 0) {
                                B(c0381b, dVar2);
                            } else {
                                B(c0381b, dVar);
                                x(dVar2, dVar, dVar2, gVar);
                            }
                            E(c0381b);
                            B(c0381b, dVarArr2[i16]);
                            if (i13 + i16 != 10) {
                                for (int i17 = 1; i17 < 8; i17++) {
                                    E(c0381b);
                                }
                            }
                            i16++;
                            i11 = 4;
                        }
                        int[] iArr3 = dVar2.f25301a;
                        fh.b.negate(iArr3, iArr3);
                        int[] iArr4 = dVar2.f25304d;
                        fh.b.negate(iArr4, iArr4);
                        i14 = i15;
                        for (int i18 = 0; i18 < 3; i18++) {
                            int i19 = 1 << i18;
                            int i20 = 0;
                            while (i20 < i19) {
                                d dVar3 = new d();
                                dVarArr[i14] = dVar3;
                                x(dVarArr[i14 - i19], dVarArr2[i18], dVar3, gVar);
                                i20++;
                                i14++;
                            }
                        }
                        i13++;
                        i11 = 4;
                        i10 = 0;
                    }
                    u(dVarArr);
                    f25291m = new e[16];
                    for (int i21 = 0; i21 < 16; i21++) {
                        d dVar4 = dVarArr[i21];
                        e[] eVarArr = f25291m;
                        e eVar = new e();
                        eVarArr[i21] = eVar;
                        int[] iArr5 = dVar4.f25301a;
                        fh.b.mul(iArr5, dVar4.f25303c, iArr5);
                        int[] iArr6 = dVar4.f25302b;
                        fh.b.mul(iArr6, dVar4.f25303c, iArr6);
                        fh.b.apm(dVar4.f25302b, dVar4.f25301a, eVar.f25306b, eVar.f25305a);
                        fh.b.mul(dVar4.f25301a, dVar4.f25302b, eVar.f25307c);
                        int[] iArr7 = eVar.f25307c;
                        fh.b.mul(iArr7, f25289k, iArr7);
                        fh.b.normalize(eVar.f25305a);
                        fh.b.normalize(eVar.f25306b);
                        fh.b.normalize(eVar.f25307c);
                    }
                    f25292n = new e[16];
                    for (int i22 = 0; i22 < 16; i22++) {
                        d dVar5 = dVarArr[16 + i22];
                        e[] eVarArr2 = f25292n;
                        e eVar2 = new e();
                        eVarArr2[i22] = eVar2;
                        int[] iArr8 = dVar5.f25301a;
                        fh.b.mul(iArr8, dVar5.f25303c, iArr8);
                        int[] iArr9 = dVar5.f25302b;
                        fh.b.mul(iArr9, dVar5.f25303c, iArr9);
                        fh.b.apm(dVar5.f25302b, dVar5.f25301a, eVar2.f25306b, eVar2.f25305a);
                        fh.b.mul(dVar5.f25301a, dVar5.f25302b, eVar2.f25307c);
                        int[] iArr10 = eVar2.f25307c;
                        fh.b.mul(iArr10, f25289k, iArr10);
                        fh.b.normalize(eVar2.f25305a);
                        fh.b.normalize(eVar2.f25306b);
                        fh.b.normalize(eVar2.f25307c);
                    }
                    f25293o = fh.b.createTable(192);
                    e eVar3 = new e();
                    int i23 = 0;
                    for (int i24 = 32; i24 < 96; i24++) {
                        d dVar6 = dVarArr[i24];
                        int[] iArr11 = dVar6.f25301a;
                        fh.b.mul(iArr11, dVar6.f25303c, iArr11);
                        int[] iArr12 = dVar6.f25302b;
                        fh.b.mul(iArr12, dVar6.f25303c, iArr12);
                        fh.b.apm(dVar6.f25302b, dVar6.f25301a, eVar3.f25306b, eVar3.f25305a);
                        fh.b.mul(dVar6.f25301a, dVar6.f25302b, eVar3.f25307c);
                        int[] iArr13 = eVar3.f25307c;
                        fh.b.mul(iArr13, f25289k, iArr13);
                        fh.b.normalize(eVar3.f25305a);
                        fh.b.normalize(eVar3.f25306b);
                        fh.b.normalize(eVar3.f25307c);
                        fh.b.copy(eVar3.f25305a, 0, f25293o, i23);
                        fh.b.copy(eVar3.f25306b, 0, f25293o, i23 + 10);
                        fh.b.copy(eVar3.f25307c, 0, f25293o, i23 + 20);
                        i23 += 30;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void q(byte[] bArr, int i10, byte[] bArr2, byte b10, byte[] bArr3, int i11, int i12, byte[] bArr4, int i13) {
        if (!b(bArr2, b10)) {
            throw new IllegalArgumentException("ctx");
        }
        o oVarI = i();
        byte[] bArr5 = new byte[64];
        oVarI.update(bArr, i10, 32);
        oVarI.doFinal(bArr5, 0);
        byte[] bArr6 = new byte[32];
        J(bArr5, 0, bArr6);
        byte[] bArr7 = new byte[32];
        L(bArr6, bArr7, 0);
        p(oVarI, bArr5, bArr6, bArr7, 0, bArr2, b10, bArr3, i11, i12, bArr4, i13);
    }

    public static void r(byte[] bArr, int i10, byte[] bArr2, int i11, byte[] bArr3, byte b10, byte[] bArr4, int i12, int i13, byte[] bArr5, int i14) {
        if (!b(bArr3, b10)) {
            throw new IllegalArgumentException("ctx");
        }
        o oVarI = i();
        byte[] bArr6 = new byte[64];
        oVarI.update(bArr, i10, 32);
        oVarI.doFinal(bArr6, 0);
        byte[] bArr7 = new byte[32];
        J(bArr6, 0, bArr7);
        p(oVarI, bArr6, bArr7, bArr2, i11, bArr3, b10, bArr4, i12, i13, bArr5, i14);
    }

    public static boolean s(byte[] bArr, int i10, h hVar, byte[] bArr2, byte b10, byte[] bArr3, int i11, int i12) {
        if (!b(bArr2, b10)) {
            throw new IllegalArgumentException("ctx");
        }
        byte[] bArrH = h(bArr, i10, 32);
        byte[] bArrH2 = h(bArr, i10 + 32, 32);
        if (!g(bArrH)) {
            return false;
        }
        int[] iArr = new int[8];
        if (!gh.d.a(bArrH2, iArr)) {
            return false;
        }
        c cVar = new c();
        if (!j(bArrH, true, cVar)) {
            return false;
        }
        c cVar2 = new c();
        fh.b.negate(hVar.f25314a, cVar2.f25299a);
        fh.b.copy(hVar.f25314a, 10, cVar2.f25300b, 0);
        byte[] bArr4 = new byte[32];
        encodePublicPoint(hVar, bArr4, 0);
        o oVarI = i();
        byte[] bArr5 = new byte[64];
        if (bArr2 != null) {
            k(oVarI, b10, bArr2);
        }
        oVarI.update(bArrH, 0, 32);
        oVarI.update(bArr4, 0, 32);
        oVarI.update(bArr3, i11, i12);
        oVarI.doFinal(bArr5, 0);
        int[] iArr2 = new int[8];
        gh.d.b(gh.d.f(bArr5), iArr2);
        int[] iArr3 = new int[4];
        int[] iArr4 = new int[4];
        if (!gh.d.g(iArr2, iArr3, iArr4)) {
            throw new IllegalStateException();
        }
        gh.d.d(iArr, iArr4, iArr);
        C0381b c0381b = new C0381b();
        N(iArr, iArr3, cVar2, iArr4, cVar, c0381b);
        return w(c0381b);
    }

    public static void scalarMultBaseYZ(a.C0375a c0375a, byte[] bArr, int i10, int[] iArr, int[] iArr2) {
        if (c0375a == null) {
            throw new NullPointerException("This method is only for use by X25519");
        }
        byte[] bArr2 = new byte[32];
        J(bArr, i10, bArr2);
        C0381b c0381b = new C0381b();
        K(bArr2, c0381b);
        if (c(c0381b) == 0) {
            throw new IllegalStateException();
        }
        fh.b.copy(c0381b.f25295b, 0, iArr, 0);
        fh.b.copy(c0381b.f25296c, 0, iArr2, 0);
    }

    public static void sign(byte[] bArr, int i10, byte[] bArr2, int i11, int i12, byte[] bArr3, int i13) {
        q(bArr, i10, null, (byte) 0, bArr2, i11, i12, bArr3, i13);
    }

    public static void signPrehash(byte[] bArr, int i10, byte[] bArr2, int i11, byte[] bArr3, o oVar, byte[] bArr4, int i12) {
        byte[] bArr5 = new byte[64];
        if (64 != oVar.doFinal(bArr5, 0)) {
            throw new IllegalArgumentException(UserDataStore.PHONE);
        }
        r(bArr, i10, bArr2, i11, bArr3, (byte) 1, bArr5, 0, 64, bArr4, i12);
    }

    public static boolean t(byte[] bArr, int i10, byte[] bArr2, int i11, byte[] bArr3, byte b10, byte[] bArr4, int i12, int i13) {
        if (!b(bArr3, b10)) {
            throw new IllegalArgumentException("ctx");
        }
        byte[] bArrH = h(bArr, i10, 32);
        byte[] bArrH2 = h(bArr, i10 + 32, 32);
        byte[] bArrH3 = h(bArr2, i11, 32);
        if (!g(bArrH)) {
            return false;
        }
        int[] iArr = new int[8];
        if (!gh.d.a(bArrH2, iArr) || !e(bArrH3)) {
            return false;
        }
        c cVar = new c();
        if (!j(bArrH, true, cVar)) {
            return false;
        }
        c cVar2 = new c();
        if (!j(bArrH3, true, cVar2)) {
            return false;
        }
        o oVarI = i();
        byte[] bArr5 = new byte[64];
        if (bArr3 != null) {
            k(oVarI, b10, bArr3);
        }
        oVarI.update(bArrH, 0, 32);
        oVarI.update(bArrH3, 0, 32);
        oVarI.update(bArr4, i12, i13);
        oVarI.doFinal(bArr5, 0);
        int[] iArr2 = new int[8];
        gh.d.b(gh.d.f(bArr5), iArr2);
        int[] iArr3 = new int[4];
        int[] iArr4 = new int[4];
        if (!gh.d.g(iArr2, iArr3, iArr4)) {
            throw new IllegalStateException();
        }
        gh.d.d(iArr, iArr4, iArr);
        C0381b c0381b = new C0381b();
        N(iArr, iArr3, cVar2, iArr4, cVar, c0381b);
        return w(c0381b);
    }

    public static void u(d[] dVarArr) {
        int length = dVarArr.length;
        int[] iArrCreateTable = fh.b.createTable(length);
        int[] iArrCreate = fh.b.create();
        fh.b.copy(dVarArr[0].f25303c, 0, iArrCreate, 0);
        fh.b.copy(iArrCreate, 0, iArrCreateTable, 0);
        int i10 = 0;
        while (true) {
            int i11 = i10 + 1;
            if (i11 >= length) {
                break;
            }
            fh.b.mul(iArrCreate, dVarArr[i11].f25303c, iArrCreate);
            fh.b.copy(iArrCreate, 0, iArrCreateTable, i11 * 10);
            i10 = i11;
        }
        fh.b.add(iArrCreate, iArrCreate, iArrCreate);
        fh.b.invVar(iArrCreate, iArrCreate);
        int[] iArrCreate2 = fh.b.create();
        while (i10 > 0) {
            int i12 = i10 - 1;
            fh.b.copy(iArrCreateTable, i12 * 10, iArrCreate2, 0);
            fh.b.mul(iArrCreate2, iArrCreate, iArrCreate2);
            fh.b.mul(iArrCreate, dVarArr[i10].f25303c, iArrCreate);
            fh.b.copy(iArrCreate2, 0, dVarArr[i10].f25303c, 0);
            i10 = i12;
        }
        fh.b.copy(iArrCreate, 0, dVarArr[0].f25303c, 0);
    }

    public static void v(C0381b c0381b, c cVar) {
        fh.b.inv(c0381b.f25296c, cVar.f25300b);
        fh.b.mul(cVar.f25300b, c0381b.f25294a, cVar.f25299a);
        int[] iArr = cVar.f25300b;
        fh.b.mul(iArr, c0381b.f25295b, iArr);
        fh.b.normalize(cVar.f25299a);
        fh.b.normalize(cVar.f25300b);
    }

    public static boolean validatePublicKeyFull(byte[] bArr, int i10) {
        byte[] bArrH = h(bArr, i10, 32);
        if (!e(bArrH)) {
            return false;
        }
        c cVar = new c();
        if (j(bArrH, false, cVar)) {
            return f(cVar);
        }
        return false;
    }

    public static h validatePublicKeyFullExport(byte[] bArr, int i10) {
        byte[] bArrH = h(bArr, i10, 32);
        if (!e(bArrH)) {
            return null;
        }
        c cVar = new c();
        if (j(bArrH, false, cVar) && f(cVar)) {
            return n(cVar);
        }
        return null;
    }

    public static boolean validatePublicKeyPartial(byte[] bArr, int i10) {
        byte[] bArrH = h(bArr, i10, 32);
        if (e(bArrH)) {
            return j(bArrH, false, new c());
        }
        return false;
    }

    public static h validatePublicKeyPartialExport(byte[] bArr, int i10) {
        byte[] bArrH = h(bArr, i10, 32);
        if (!e(bArrH)) {
            return null;
        }
        c cVar = new c();
        if (j(bArrH, false, cVar)) {
            return n(cVar);
        }
        return null;
    }

    public static boolean verify(byte[] bArr, int i10, h hVar, byte[] bArr2, int i11, int i12) {
        return s(bArr, i10, hVar, null, (byte) 0, bArr2, i11, i12);
    }

    public static boolean verifyPrehash(byte[] bArr, int i10, h hVar, byte[] bArr2, o oVar) {
        byte[] bArr3 = new byte[64];
        if (64 == oVar.doFinal(bArr3, 0)) {
            return s(bArr, i10, hVar, bArr2, (byte) 1, bArr3, 0, 64);
        }
        throw new IllegalArgumentException(UserDataStore.PHONE);
    }

    public static boolean w(C0381b c0381b) {
        fh.b.normalize(c0381b.f25294a);
        fh.b.normalize(c0381b.f25295b);
        fh.b.normalize(c0381b.f25296c);
        return fh.b.isZeroVar(c0381b.f25294a) && !fh.b.isZeroVar(c0381b.f25295b) && fh.b.areEqualVar(c0381b.f25295b, c0381b.f25296c);
    }

    public static void x(d dVar, d dVar2, d dVar3, g gVar) {
        int[] iArr = dVar3.f25301a;
        int[] iArr2 = dVar3.f25302b;
        int[] iArr3 = gVar.f25312a;
        int[] iArr4 = gVar.f25313b;
        fh.b.apm(dVar.f25302b, dVar.f25301a, iArr2, iArr);
        fh.b.apm(dVar2.f25302b, dVar2.f25301a, iArr4, iArr3);
        fh.b.mul(iArr, iArr3, iArr);
        fh.b.mul(iArr2, iArr4, iArr2);
        fh.b.mul(dVar.f25304d, dVar2.f25304d, iArr3);
        fh.b.mul(iArr3, f25288j, iArr3);
        int[] iArr5 = dVar.f25303c;
        fh.b.add(iArr5, iArr5, iArr4);
        fh.b.mul(iArr4, dVar2.f25303c, iArr4);
        fh.b.apm(iArr2, iArr, iArr2, iArr);
        fh.b.apm(iArr4, iArr3, iArr4, iArr3);
        fh.b.mul(iArr, iArr2, dVar3.f25304d);
        fh.b.mul(iArr3, iArr4, dVar3.f25303c);
        fh.b.mul(iArr, iArr3, dVar3.f25301a);
        fh.b.mul(iArr2, iArr4, dVar3.f25302b);
    }

    public static void y(e eVar, C0381b c0381b, g gVar) {
        int[] iArr = c0381b.f25294a;
        int[] iArr2 = c0381b.f25295b;
        int[] iArr3 = gVar.f25312a;
        int[] iArr4 = c0381b.f25297d;
        int[] iArr5 = c0381b.f25298e;
        fh.b.apm(iArr2, iArr, iArr2, iArr);
        fh.b.mul(iArr, eVar.f25305a, iArr);
        fh.b.mul(iArr2, eVar.f25306b, iArr2);
        fh.b.mul(c0381b.f25297d, c0381b.f25298e, iArr3);
        fh.b.mul(iArr3, eVar.f25307c, iArr3);
        fh.b.apm(iArr2, iArr, iArr5, iArr4);
        fh.b.apm(c0381b.f25296c, iArr3, iArr2, iArr);
        fh.b.mul(iArr, iArr2, c0381b.f25296c);
        fh.b.mul(iArr, iArr4, c0381b.f25294a);
        fh.b.mul(iArr2, iArr5, c0381b.f25295b);
    }

    public static void z(boolean z10, e eVar, C0381b c0381b, g gVar) {
        int[] iArr;
        int[] iArr2;
        int[] iArr3 = c0381b.f25294a;
        int[] iArr4 = c0381b.f25295b;
        int[] iArr5 = gVar.f25312a;
        int[] iArr6 = c0381b.f25297d;
        int[] iArr7 = c0381b.f25298e;
        if (z10) {
            iArr2 = iArr3;
            iArr = iArr4;
        } else {
            iArr = iArr3;
            iArr2 = iArr4;
        }
        fh.b.apm(iArr4, iArr3, iArr4, iArr3);
        fh.b.mul(iArr, eVar.f25305a, iArr);
        fh.b.mul(iArr2, eVar.f25306b, iArr2);
        fh.b.mul(c0381b.f25297d, c0381b.f25298e, iArr5);
        fh.b.mul(iArr5, eVar.f25307c, iArr5);
        fh.b.apm(iArr4, iArr3, iArr7, iArr6);
        fh.b.apm(c0381b.f25296c, iArr5, iArr2, iArr);
        fh.b.mul(iArr3, iArr4, c0381b.f25296c);
        fh.b.mul(iArr3, iArr6, c0381b.f25294a);
        fh.b.mul(iArr4, iArr7, c0381b.f25295b);
    }

    public static void generatePublicKey(byte[] bArr, int i10, byte[] bArr2, int i11) {
        o oVarI = i();
        byte[] bArr3 = new byte[64];
        oVarI.update(bArr, i10, 32);
        oVarI.doFinal(bArr3, 0);
        byte[] bArr4 = new byte[32];
        J(bArr3, 0, bArr4);
        L(bArr4, bArr2, i11);
    }

    public static void sign(byte[] bArr, int i10, byte[] bArr2, int i11, byte[] bArr3, int i12, int i13, byte[] bArr4, int i14) {
        r(bArr, i10, bArr2, i11, null, (byte) 0, bArr3, i12, i13, bArr4, i14);
    }

    public static void signPrehash(byte[] bArr, int i10, byte[] bArr2, int i11, byte[] bArr3, byte[] bArr4, int i12, byte[] bArr5, int i13) {
        r(bArr, i10, bArr2, i11, bArr3, (byte) 1, bArr4, i12, 64, bArr5, i13);
    }

    public static boolean verify(byte[] bArr, int i10, h hVar, byte[] bArr2, byte[] bArr3, int i11, int i12) {
        return s(bArr, i10, hVar, bArr2, (byte) 0, bArr3, i11, i12);
    }

    public static boolean verifyPrehash(byte[] bArr, int i10, h hVar, byte[] bArr2, byte[] bArr3, int i11) {
        return s(bArr, i10, hVar, bArr2, (byte) 1, bArr3, i11, 64);
    }

    public static void sign(byte[] bArr, int i10, byte[] bArr2, int i11, byte[] bArr3, byte[] bArr4, int i12, int i13, byte[] bArr5, int i14) {
        r(bArr, i10, bArr2, i11, bArr3, (byte) 0, bArr4, i12, i13, bArr5, i14);
    }

    public static void signPrehash(byte[] bArr, int i10, byte[] bArr2, o oVar, byte[] bArr3, int i11) {
        byte[] bArr4 = new byte[64];
        if (64 != oVar.doFinal(bArr4, 0)) {
            throw new IllegalArgumentException(UserDataStore.PHONE);
        }
        q(bArr, i10, bArr2, (byte) 1, bArr4, 0, 64, bArr3, i11);
    }

    public static boolean verify(byte[] bArr, int i10, byte[] bArr2, int i11, byte[] bArr3, int i12, int i13) {
        return t(bArr, i10, bArr2, i11, null, (byte) 0, bArr3, i12, i13);
    }

    public static boolean verifyPrehash(byte[] bArr, int i10, byte[] bArr2, int i11, byte[] bArr3, o oVar) {
        byte[] bArr4 = new byte[64];
        if (64 == oVar.doFinal(bArr4, 0)) {
            return t(bArr, i10, bArr2, i11, bArr3, (byte) 1, bArr4, 0, 64);
        }
        throw new IllegalArgumentException(UserDataStore.PHONE);
    }

    public static void sign(byte[] bArr, int i10, byte[] bArr2, byte[] bArr3, int i11, int i12, byte[] bArr4, int i13) {
        q(bArr, i10, bArr2, (byte) 0, bArr3, i11, i12, bArr4, i13);
    }

    public static void signPrehash(byte[] bArr, int i10, byte[] bArr2, byte[] bArr3, int i11, byte[] bArr4, int i12) {
        q(bArr, i10, bArr2, (byte) 1, bArr3, i11, 64, bArr4, i12);
    }

    public static boolean verify(byte[] bArr, int i10, byte[] bArr2, int i11, byte[] bArr3, byte[] bArr4, int i12, int i13) {
        return t(bArr, i10, bArr2, i11, bArr3, (byte) 0, bArr4, i12, i13);
    }

    public static boolean verifyPrehash(byte[] bArr, int i10, byte[] bArr2, int i11, byte[] bArr3, byte[] bArr4, int i12) {
        return t(bArr, i10, bArr2, i11, bArr3, (byte) 1, bArr4, i12, 64);
    }
}
