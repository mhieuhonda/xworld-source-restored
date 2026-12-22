package gh;

import com.facebook.appevents.UserDataStore;
import com.google.common.base.Ascii;
import fh.c;
import hh.n;
import java.security.SecureRandom;
import org.bouncycastle.crypto.c0;
import org.bouncycastle.crypto.digests.m;
import pro.xworld.app.webview.webcreator.webindicator.WebIndicator;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes7.dex */
public abstract class c {
    public static final int PREHASH_SIZE = 64;
    public static final int PUBLIC_KEY_SIZE = 57;
    public static final int SECRET_KEY_SIZE = 57;
    public static final int SIGNATURE_SIZE = 114;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f25315a = {83, 105, 103, 69, 100, 52, 52, 56};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f25316b = {-1, -1, -1, -1, -1, -1, -1, -2, -1, -1, -1, -1, -1, -1};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f25317c = {118276190, 40534716, 9670182, 135141552, 85017403, 259173222, 68333082, 171784774, 174973732, 15824510, 73756743, 57518561, 94773951, 248652241, 107736333, 82941708};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f25318d = {36764180, 8885695, 130592152, 20104429, 163904957, 30304195, 121295871, 5901357, 125344798, 171541512, 175338348, 209069246, 3626697, 38307682, 24032956, 110359655};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f25319e = {110141154, 30892124, 160820362, 264558960, 217232225, 47722141, 19029845, 8326902, 183409749, 170134547, 90340180, 222600478, 61097333, 7431335, 198491505, 102372861};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[] f25320f = {221945828, 50763449, 132637478, 109250759, 216053960, 61612587, 50649998, 138339097, 98949899, 248139835, 186410297, 126520782, 47339196, 78164062, 198835543, 169622712};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Object f25321g = new Object();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static b[] f25322h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static b[] f25323i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static int[] f25324j = null;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int[] f25325a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int[] f25326b;

        public b() {
            this.f25325a = fh.d.create();
            this.f25326b = fh.d.create();
        }
    }

    /* JADX INFO: renamed from: gh.c$c, reason: collision with other inner class name */
    public static class C0382c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int[] f25327a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int[] f25328b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int[] f25329c;

        public C0382c() {
            this.f25327a = fh.d.create();
            this.f25328b = fh.d.create();
            this.f25329c = fh.d.create();
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int[] f25330a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int[] f25331b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int[] f25332c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int[] f25333d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int[] f25334e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int[] f25335f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int[] f25336g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int[] f25337h;

        public d() {
            this.f25330a = fh.d.create();
            this.f25331b = fh.d.create();
            this.f25332c = fh.d.create();
            this.f25333d = fh.d.create();
            this.f25334e = fh.d.create();
            this.f25335f = fh.d.create();
            this.f25336g = fh.d.create();
            this.f25337h = fh.d.create();
        }
    }

    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int[] f25338a;

        public e(int[] iArr) {
            this.f25338a = iArr;
        }
    }

    public static void A(b bVar, C0382c c0382c) {
        fh.d.copy(bVar.f25325a, 0, c0382c.f25327a, 0);
        fh.d.copy(bVar.f25326b, 0, c0382c.f25328b, 0);
        fh.d.one(c0382c.f25329c);
    }

    public static void B(C0382c c0382c, C0382c c0382c2) {
        fh.d.copy(c0382c.f25327a, 0, c0382c2.f25327a, 0);
        fh.d.copy(c0382c.f25328b, 0, c0382c2.f25328b, 0);
        fh.d.copy(c0382c.f25329c, 0, c0382c2.f25329c, 0);
    }

    public static void C(C0382c c0382c, d dVar) {
        int[] iArr = dVar.f25331b;
        int[] iArr2 = dVar.f25332c;
        int[] iArr3 = dVar.f25333d;
        int[] iArr4 = dVar.f25334e;
        int[] iArr5 = dVar.f25337h;
        int[] iArr6 = dVar.f25330a;
        fh.d.add(c0382c.f25327a, c0382c.f25328b, iArr);
        fh.d.sqr(iArr, iArr);
        fh.d.sqr(c0382c.f25327a, iArr2);
        fh.d.sqr(c0382c.f25328b, iArr3);
        fh.d.add(iArr2, iArr3, iArr4);
        fh.d.carry(iArr4);
        fh.d.sqr(c0382c.f25329c, iArr5);
        fh.d.add(iArr5, iArr5, iArr5);
        fh.d.carry(iArr5);
        fh.d.sub(iArr4, iArr5, iArr6);
        fh.d.sub(iArr, iArr4, iArr);
        fh.d.sub(iArr2, iArr3, iArr2);
        fh.d.mul(iArr, iArr6, c0382c.f25327a);
        fh.d.mul(iArr4, iArr2, c0382c.f25328b);
        fh.d.mul(iArr4, iArr6, c0382c.f25329c);
    }

    public static void D(int i10, int i11, b bVar) {
        int i12 = i10 * 512;
        for (int i13 = 0; i13 < 16; i13++) {
            int i14 = ((i13 ^ i11) - 1) >> 31;
            fh.d.cmov(i14, f25324j, i12, bVar.f25325a, 0);
            fh.d.cmov(i14, f25324j, i12 + 16, bVar.f25326b, 0);
            i12 += 32;
        }
    }

    public static void E(b bVar, C0382c[] c0382cArr, int i10, int i11, d dVar) {
        C0382c c0382c = new C0382c();
        A(bVar, c0382c);
        C(c0382c, dVar);
        C0382c c0382c2 = new C0382c();
        c0382cArr[i10] = c0382c2;
        A(bVar, c0382c2);
        for (int i12 = 1; i12 < i11; i12++) {
            int i13 = i10 + i12;
            C0382c c0382c3 = new C0382c();
            c0382cArr[i13] = c0382c3;
            B(c0382cArr[i13 - 1], c0382c3);
            x(c0382c, c0382cArr[i13], dVar);
        }
    }

    public static void F(C0382c c0382c) {
        fh.d.zero(c0382c.f25327a);
        fh.d.one(c0382c.f25328b);
        fh.d.one(c0382c.f25329c);
    }

    public static void G(byte[] bArr, int i10, byte[] bArr2) {
        System.arraycopy(bArr, i10, bArr2, 0, 56);
        bArr2[0] = (byte) (bArr2[0] & 252);
        bArr2[55] = (byte) (bArr2[55] | 128);
        bArr2[56] = 0;
    }

    public static void H(byte[] bArr, C0382c c0382c) {
        precompute();
        int[] iArr = new int[15];
        gh.e.b(bArr, iArr);
        gh.e.h(WebIndicator.MAX_DECELERATE_SPEED_DURATION, iArr, iArr);
        b bVar = new b();
        d dVar = new d();
        F(c0382c);
        int i10 = 17;
        while (true) {
            int i11 = i10;
            for (int i12 = 0; i12 < 5; i12++) {
                int i13 = 0;
                for (int i14 = 0; i14 < 5; i14++) {
                    i13 = (i13 & (~(1 << i14))) ^ ((iArr[i11 >>> 5] >>> (i11 & 31)) << i14);
                    i11 += 18;
                }
                int i15 = (i13 >>> 4) & 1;
                D(i12, ((-i15) ^ i13) & 15, bVar);
                fh.d.cnegate(i15, bVar.f25325a);
                w(bVar, c0382c, dVar);
            }
            i10--;
            if (i10 < 0) {
                return;
            } else {
                C(c0382c, dVar);
            }
        }
    }

    public static void I(byte[] bArr, byte[] bArr2, int i10) {
        C0382c c0382c = new C0382c();
        H(bArr, c0382c);
        if (m(c0382c, bArr2, i10) == 0) {
            throw new IllegalStateException();
        }
    }

    public static void J(b bVar, C0382c c0382c) {
        byte[] bArr = new byte[447];
        gh.e.c(5, bArr);
        C0382c[] c0382cArr = new C0382c[8];
        d dVar = new d();
        E(bVar, c0382cArr, 0, 8, dVar);
        F(c0382c);
        int i10 = 446;
        while (true) {
            byte b10 = bArr[i10];
            if (b10 != 0) {
                z(b10 < 0, c0382cArr[(b10 >> 1) ^ (b10 >> Ascii.US)], c0382c, dVar);
            }
            i10--;
            if (i10 < 0) {
                return;
            } else {
                C(c0382c, dVar);
            }
        }
    }

    public static void K(int[] iArr, int[] iArr2, b bVar, int[] iArr3, b bVar2, C0382c c0382c) {
        int i10;
        precompute();
        byte[] bArr = new byte[WebIndicator.MAX_DECELERATE_SPEED_DURATION];
        int i11 = 225;
        byte[] bArr2 = new byte[225];
        byte[] bArr3 = new byte[225];
        g.a(iArr, 7, bArr);
        g.a(iArr2, 5, bArr2);
        g.a(iArr3, 5, bArr3);
        C0382c[] c0382cArr = new C0382c[8];
        C0382c[] c0382cArr2 = new C0382c[8];
        d dVar = new d();
        E(bVar, c0382cArr, 0, 8, dVar);
        E(bVar2, c0382cArr2, 0, 8, dVar);
        F(c0382c);
        while (true) {
            i10 = i11 - 1;
            if (i10 < 0 || (bArr[i10] | bArr[i11 + 224] | bArr2[i10] | bArr3[i10]) != 0) {
                break;
            } else {
                i11 = i10;
            }
        }
        while (i10 >= 0) {
            byte b10 = bArr[i10];
            if (b10 != 0) {
                y(b10 < 0, f25322h[(b10 >> 1) ^ (b10 >> Ascii.US)], c0382c, dVar);
            }
            byte b11 = bArr[i10 + 225];
            if (b11 != 0) {
                y(b11 < 0, f25323i[(b11 >> 1) ^ (b11 >> Ascii.US)], c0382c, dVar);
            }
            byte b12 = bArr2[i10];
            if (b12 != 0) {
                z(b12 < 0, c0382cArr[(b12 >> 1) ^ (b12 >> Ascii.US)], c0382c, dVar);
            }
            byte b13 = bArr3[i10];
            if (b13 != 0) {
                z(b13 < 0, c0382cArr2[(b13 >> 1) ^ (b13 >> Ascii.US)], c0382c, dVar);
            }
            C(c0382c, dVar);
            i10--;
        }
        C(c0382c, dVar);
    }

    public static byte[] a(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        int[] iArr = new int[28];
        gh.e.b(bArr, iArr);
        int[] iArr2 = new int[14];
        gh.e.b(bArr2, iArr2);
        int[] iArr3 = new int[14];
        gh.e.b(bArr3, iArr3);
        n.mulAddTo(14, iArr2, iArr3, iArr);
        byte[] bArr4 = new byte[114];
        gh.a.g(iArr, 0, 28, bArr4, 0);
        return gh.e.f(bArr4);
    }

    public static boolean b(byte[] bArr) {
        return bArr != null && bArr.length < 256;
    }

    public static int c(b bVar) {
        int[] iArrCreate = fh.d.create();
        int[] iArrCreate2 = fh.d.create();
        int[] iArrCreate3 = fh.d.create();
        fh.d.sqr(bVar.f25325a, iArrCreate2);
        fh.d.sqr(bVar.f25326b, iArrCreate3);
        fh.d.mul(iArrCreate2, iArrCreate3, iArrCreate);
        fh.d.add(iArrCreate2, iArrCreate3, iArrCreate2);
        fh.d.mul(iArrCreate, 39081, iArrCreate);
        fh.d.subOne(iArrCreate);
        fh.d.add(iArrCreate, iArrCreate2, iArrCreate);
        fh.d.normalize(iArrCreate);
        fh.d.normalize(iArrCreate3);
        return fh.d.isZero(iArrCreate) & (~fh.d.isZero(iArrCreate3));
    }

    public static c0 createPrehash() {
        return i();
    }

    public static int d(C0382c c0382c) {
        int[] iArrCreate = fh.d.create();
        int[] iArrCreate2 = fh.d.create();
        int[] iArrCreate3 = fh.d.create();
        int[] iArrCreate4 = fh.d.create();
        fh.d.sqr(c0382c.f25327a, iArrCreate2);
        fh.d.sqr(c0382c.f25328b, iArrCreate3);
        fh.d.sqr(c0382c.f25329c, iArrCreate4);
        fh.d.mul(iArrCreate2, iArrCreate3, iArrCreate);
        fh.d.add(iArrCreate2, iArrCreate3, iArrCreate2);
        fh.d.mul(iArrCreate2, iArrCreate4, iArrCreate2);
        fh.d.sqr(iArrCreate4, iArrCreate4);
        fh.d.mul(iArrCreate, 39081, iArrCreate);
        fh.d.sub(iArrCreate, iArrCreate4, iArrCreate);
        fh.d.add(iArrCreate, iArrCreate2, iArrCreate);
        fh.d.normalize(iArrCreate);
        fh.d.normalize(iArrCreate3);
        fh.d.normalize(iArrCreate4);
        return fh.d.isZero(iArrCreate) & (~fh.d.isZero(iArrCreate3)) & (~fh.d.isZero(iArrCreate4));
    }

    public static boolean e(byte[] bArr) {
        if ((bArr[56] & 127) != 0) {
            return false;
        }
        int iC = gh.a.c(bArr, 52);
        int i10 = f25316b[13] ^ iC;
        for (int i11 = 12; i11 > 0; i11--) {
            int iC2 = gh.a.c(bArr, i11 * 4);
            if (i10 == 0 && iC2 - Integer.MIN_VALUE > f25316b[i11] - Integer.MIN_VALUE) {
                return false;
            }
            iC |= iC2;
            i10 |= f25316b[i11] ^ iC2;
        }
        int iC3 = gh.a.c(bArr, 0);
        if (iC != 0 || iC3 - Integer.MIN_VALUE > -2147483647) {
            return i10 != 0 || iC3 + Integer.MIN_VALUE < f25316b[0] - (-2147483647);
        }
        return false;
    }

    public static void encodePublicPoint(e eVar, byte[] bArr, int i10) {
        fh.d.encode(eVar.f25338a, 16, bArr, i10);
        bArr[i10 + 56] = (byte) ((eVar.f25338a[0] & 1) << 7);
    }

    public static boolean f(b bVar) {
        C0382c c0382c = new C0382c();
        J(bVar, c0382c);
        return v(c0382c);
    }

    public static boolean g(byte[] bArr) {
        if ((bArr[56] & 127) != 0) {
            return false;
        }
        if (gh.a.c(bArr, 52) != f25316b[13]) {
            return true;
        }
        gh.a.d(bArr, 0, new int[14], 0, 14);
        return !n.gte(14, r3, r2);
    }

    public static void generatePrivateKey(SecureRandom secureRandom, byte[] bArr) {
        if (bArr.length != 57) {
            throw new IllegalArgumentException("k");
        }
        secureRandom.nextBytes(bArr);
    }

    public static e generatePublicKey(byte[] bArr, int i10) {
        c0 c0VarI = i();
        byte[] bArr2 = new byte[114];
        c0VarI.update(bArr, i10, 57);
        c0VarI.doFinal(bArr2, 0, 114);
        byte[] bArr3 = new byte[57];
        G(bArr2, 0, bArr3);
        C0382c c0382c = new C0382c();
        H(bArr3, c0382c);
        b bVar = new b();
        u(c0382c, bVar);
        if (c(bVar) != 0) {
            return n(bVar);
        }
        throw new IllegalStateException();
    }

    public static byte[] h(byte[] bArr, int i10, int i11) {
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, i10, bArr2, 0, i11);
        return bArr2;
    }

    public static c0 i() {
        return new m(256);
    }

    public static boolean j(byte[] bArr, boolean z10, b bVar) {
        int i10 = (bArr[56] & 128) >>> 7;
        fh.d.decode(bArr, bVar.f25326b);
        int[] iArrCreate = fh.d.create();
        int[] iArrCreate2 = fh.d.create();
        fh.d.sqr(bVar.f25326b, iArrCreate);
        fh.d.mul(iArrCreate, 39081, iArrCreate2);
        fh.d.negate(iArrCreate, iArrCreate);
        fh.d.addOne(iArrCreate);
        fh.d.addOne(iArrCreate2);
        if (!fh.d.sqrtRatioVar(iArrCreate, iArrCreate2, bVar.f25325a)) {
            return false;
        }
        fh.d.normalize(bVar.f25325a);
        if (i10 == 1 && fh.d.isZeroVar(bVar.f25325a)) {
            return false;
        }
        int[] iArr = bVar.f25325a;
        if (z10 ^ (i10 != (iArr[0] & 1))) {
            fh.d.negate(iArr, iArr);
            fh.d.normalize(bVar.f25325a);
        }
        return true;
    }

    public static void k(c0 c0Var, byte b10, byte[] bArr) {
        byte[] bArr2 = f25315a;
        int length = bArr2.length;
        int i10 = length + 2;
        int length2 = bArr.length + i10;
        byte[] bArr3 = new byte[length2];
        System.arraycopy(bArr2, 0, bArr3, 0, length);
        bArr3[length] = b10;
        bArr3[length + 1] = (byte) bArr.length;
        System.arraycopy(bArr, 0, bArr3, i10, bArr.length);
        c0Var.update(bArr3, 0, length2);
    }

    public static void l(b bVar, byte[] bArr, int i10) {
        fh.d.encode(bVar.f25326b, bArr, i10);
        bArr[i10 + 56] = (byte) ((bVar.f25325a[0] & 1) << 7);
    }

    public static int m(C0382c c0382c, byte[] bArr, int i10) {
        b bVar = new b();
        u(c0382c, bVar);
        int iC = c(bVar);
        l(bVar, bArr, i10);
        return iC;
    }

    public static e n(b bVar) {
        int[] iArr = new int[32];
        fh.d.copy(bVar.f25325a, 0, iArr, 0);
        fh.d.copy(bVar.f25326b, 0, iArr, 16);
        return new e(iArr);
    }

    public static void o(c0 c0Var, byte[] bArr, byte[] bArr2, byte[] bArr3, int i10, byte[] bArr4, byte b10, byte[] bArr5, int i11, int i12, byte[] bArr6, int i13) {
        k(c0Var, b10, bArr4);
        c0Var.update(bArr, 57, 57);
        c0Var.update(bArr5, i11, i12);
        c0Var.doFinal(bArr, 0, bArr.length);
        byte[] bArrF = gh.e.f(bArr);
        byte[] bArr7 = new byte[57];
        I(bArrF, bArr7, 0);
        k(c0Var, b10, bArr4);
        c0Var.update(bArr7, 0, 57);
        c0Var.update(bArr3, i10, 57);
        c0Var.update(bArr5, i11, i12);
        c0Var.doFinal(bArr, 0, bArr.length);
        byte[] bArrA = a(bArrF, gh.e.f(bArr), bArr2);
        System.arraycopy(bArr7, 0, bArr6, i13, 57);
        System.arraycopy(bArrA, 0, bArr6, i13 + 57, 57);
    }

    public static void p(byte[] bArr, int i10, byte[] bArr2, byte b10, byte[] bArr3, int i11, int i12, byte[] bArr4, int i13) {
        if (!b(bArr2)) {
            throw new IllegalArgumentException("ctx");
        }
        c0 c0VarI = i();
        byte[] bArr5 = new byte[114];
        c0VarI.update(bArr, i10, 57);
        c0VarI.doFinal(bArr5, 0, 114);
        byte[] bArr6 = new byte[57];
        G(bArr5, 0, bArr6);
        byte[] bArr7 = new byte[57];
        I(bArr6, bArr7, 0);
        o(c0VarI, bArr5, bArr6, bArr7, 0, bArr2, b10, bArr3, i11, i12, bArr4, i13);
    }

    public static void precompute() {
        int i10;
        synchronized (f25321g) {
            try {
                if (f25324j == null) {
                    C0382c[] c0382cArr = new C0382c[IjkMediaMeta.FF_PROFILE_H264_HIGH_444];
                    d dVar = new d();
                    b bVar = new b();
                    fh.d.copy(f25317c, 0, bVar.f25325a, 0);
                    fh.d.copy(f25318d, 0, bVar.f25326b, 0);
                    E(bVar, c0382cArr, 0, 32, dVar);
                    b bVar2 = new b();
                    fh.d.copy(f25319e, 0, bVar2.f25325a, 0);
                    fh.d.copy(f25320f, 0, bVar2.f25326b, 0);
                    E(bVar2, c0382cArr, 32, 32, dVar);
                    C0382c c0382c = new C0382c();
                    A(bVar, c0382c);
                    int i11 = 5;
                    C0382c[] c0382cArr2 = new C0382c[5];
                    for (int i12 = 0; i12 < 5; i12++) {
                        c0382cArr2[i12] = new C0382c();
                    }
                    int i13 = 0;
                    int i14 = 64;
                    while (i13 < i11) {
                        int i15 = i14 + 1;
                        C0382c c0382c2 = new C0382c();
                        c0382cArr[i14] = c0382c2;
                        int i16 = 0;
                        while (true) {
                            i10 = 1;
                            if (i16 >= i11) {
                                break;
                            }
                            if (i16 == 0) {
                                B(c0382c, c0382c2);
                            } else {
                                x(c0382c, c0382c2, dVar);
                            }
                            C(c0382c, dVar);
                            B(c0382c, c0382cArr2[i16]);
                            if (i13 + i16 != 8) {
                                while (i10 < 18) {
                                    C(c0382c, dVar);
                                    i10++;
                                }
                            }
                            i16++;
                            i11 = 5;
                        }
                        int[] iArr = c0382c2.f25327a;
                        fh.d.negate(iArr, iArr);
                        int i17 = 0;
                        i14 = i15;
                        while (i17 < 4) {
                            int i18 = i10 << i17;
                            int i19 = 0;
                            while (i19 < i18) {
                                C0382c c0382c3 = new C0382c();
                                c0382cArr[i14] = c0382c3;
                                B(c0382cArr[i14 - i18], c0382c3);
                                x(c0382cArr2[i17], c0382cArr[i14], dVar);
                                i19++;
                                i14++;
                            }
                            i17++;
                            i10 = 1;
                        }
                        i13++;
                        i11 = 5;
                    }
                    t(c0382cArr);
                    f25322h = new b[32];
                    for (int i20 = 0; i20 < 32; i20++) {
                        C0382c c0382c4 = c0382cArr[i20];
                        b[] bVarArr = f25322h;
                        b bVar3 = new b();
                        bVarArr[i20] = bVar3;
                        fh.d.mul(c0382c4.f25327a, c0382c4.f25329c, bVar3.f25325a);
                        fh.d.normalize(bVar3.f25325a);
                        fh.d.mul(c0382c4.f25328b, c0382c4.f25329c, bVar3.f25326b);
                        fh.d.normalize(bVar3.f25326b);
                    }
                    f25323i = new b[32];
                    for (int i21 = 0; i21 < 32; i21++) {
                        C0382c c0382c5 = c0382cArr[32 + i21];
                        b[] bVarArr2 = f25323i;
                        b bVar4 = new b();
                        bVarArr2[i21] = bVar4;
                        fh.d.mul(c0382c5.f25327a, c0382c5.f25329c, bVar4.f25325a);
                        fh.d.normalize(bVar4.f25325a);
                        fh.d.mul(c0382c5.f25328b, c0382c5.f25329c, bVar4.f25326b);
                        fh.d.normalize(bVar4.f25326b);
                    }
                    f25324j = fh.d.createTable(160);
                    int i22 = 0;
                    for (int i23 = 64; i23 < 144; i23++) {
                        C0382c c0382c6 = c0382cArr[i23];
                        int[] iArr2 = c0382c6.f25327a;
                        fh.d.mul(iArr2, c0382c6.f25329c, iArr2);
                        fh.d.normalize(c0382c6.f25327a);
                        int[] iArr3 = c0382c6.f25328b;
                        fh.d.mul(iArr3, c0382c6.f25329c, iArr3);
                        fh.d.normalize(c0382c6.f25328b);
                        fh.d.copy(c0382c6.f25327a, 0, f25324j, i22);
                        fh.d.copy(c0382c6.f25328b, 0, f25324j, i22 + 16);
                        i22 += 32;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void q(byte[] bArr, int i10, byte[] bArr2, int i11, byte[] bArr3, byte b10, byte[] bArr4, int i12, int i13, byte[] bArr5, int i14) {
        if (!b(bArr3)) {
            throw new IllegalArgumentException("ctx");
        }
        c0 c0VarI = i();
        byte[] bArr6 = new byte[114];
        c0VarI.update(bArr, i10, 57);
        c0VarI.doFinal(bArr6, 0, 114);
        byte[] bArr7 = new byte[57];
        G(bArr6, 0, bArr7);
        o(c0VarI, bArr6, bArr7, bArr2, i11, bArr3, b10, bArr4, i12, i13, bArr5, i14);
    }

    public static boolean r(byte[] bArr, int i10, e eVar, byte[] bArr2, byte b10, byte[] bArr3, int i11, int i12) {
        if (!b(bArr2)) {
            throw new IllegalArgumentException("ctx");
        }
        byte[] bArrH = h(bArr, i10, 57);
        byte[] bArrH2 = h(bArr, i10 + 57, 57);
        if (!g(bArrH)) {
            return false;
        }
        int[] iArr = new int[14];
        if (!gh.e.a(bArrH2, iArr)) {
            return false;
        }
        b bVar = new b();
        if (!j(bArrH, true, bVar)) {
            return false;
        }
        b bVar2 = new b();
        fh.d.negate(eVar.f25338a, bVar2.f25325a);
        fh.d.copy(eVar.f25338a, 16, bVar2.f25326b, 0);
        byte[] bArr4 = new byte[57];
        encodePublicPoint(eVar, bArr4, 0);
        c0 c0VarI = i();
        byte[] bArr5 = new byte[114];
        k(c0VarI, b10, bArr2);
        c0VarI.update(bArrH, 0, 57);
        c0VarI.update(bArr4, 0, 57);
        c0VarI.update(bArr3, i11, i12);
        c0VarI.doFinal(bArr5, 0, 114);
        int[] iArr2 = new int[14];
        gh.e.b(gh.e.f(bArr5), iArr2);
        int[] iArr3 = new int[8];
        int[] iArr4 = new int[8];
        if (!gh.e.g(iArr2, iArr3, iArr4)) {
            throw new IllegalStateException();
        }
        gh.e.d(iArr, iArr4, iArr);
        C0382c c0382c = new C0382c();
        K(iArr, iArr3, bVar2, iArr4, bVar, c0382c);
        return v(c0382c);
    }

    public static boolean s(byte[] bArr, int i10, byte[] bArr2, int i11, byte[] bArr3, byte b10, byte[] bArr4, int i12, int i13) {
        if (!b(bArr3)) {
            throw new IllegalArgumentException("ctx");
        }
        byte[] bArrH = h(bArr, i10, 57);
        byte[] bArrH2 = h(bArr, i10 + 57, 57);
        byte[] bArrH3 = h(bArr2, i11, 57);
        if (!g(bArrH)) {
            return false;
        }
        int[] iArr = new int[14];
        if (!gh.e.a(bArrH2, iArr) || !e(bArrH3)) {
            return false;
        }
        b bVar = new b();
        if (!j(bArrH, true, bVar)) {
            return false;
        }
        b bVar2 = new b();
        if (!j(bArrH3, true, bVar2)) {
            return false;
        }
        c0 c0VarI = i();
        byte[] bArr5 = new byte[114];
        k(c0VarI, b10, bArr3);
        c0VarI.update(bArrH, 0, 57);
        c0VarI.update(bArrH3, 0, 57);
        c0VarI.update(bArr4, i12, i13);
        c0VarI.doFinal(bArr5, 0, 114);
        int[] iArr2 = new int[14];
        gh.e.b(gh.e.f(bArr5), iArr2);
        int[] iArr3 = new int[8];
        int[] iArr4 = new int[8];
        if (!gh.e.g(iArr2, iArr3, iArr4)) {
            throw new IllegalStateException();
        }
        gh.e.d(iArr, iArr4, iArr);
        C0382c c0382c = new C0382c();
        K(iArr, iArr3, bVar2, iArr4, bVar, c0382c);
        return v(c0382c);
    }

    public static void scalarMultBaseXY(c.a aVar, byte[] bArr, int i10, int[] iArr, int[] iArr2) {
        if (aVar == null) {
            throw new NullPointerException("This method is only for use by X448");
        }
        byte[] bArr2 = new byte[57];
        G(bArr, i10, bArr2);
        C0382c c0382c = new C0382c();
        H(bArr2, c0382c);
        if (d(c0382c) == 0) {
            throw new IllegalStateException();
        }
        fh.d.copy(c0382c.f25327a, 0, iArr, 0);
        fh.d.copy(c0382c.f25328b, 0, iArr2, 0);
    }

    public static void sign(byte[] bArr, int i10, byte[] bArr2, int i11, byte[] bArr3, byte[] bArr4, int i12, int i13, byte[] bArr5, int i14) {
        q(bArr, i10, bArr2, i11, bArr3, (byte) 0, bArr4, i12, i13, bArr5, i14);
    }

    public static void signPrehash(byte[] bArr, int i10, byte[] bArr2, int i11, byte[] bArr3, c0 c0Var, byte[] bArr4, int i12) {
        byte[] bArr5 = new byte[64];
        if (64 != c0Var.doFinal(bArr5, 0, 64)) {
            throw new IllegalArgumentException(UserDataStore.PHONE);
        }
        q(bArr, i10, bArr2, i11, bArr3, (byte) 1, bArr5, 0, 64, bArr4, i12);
    }

    public static void t(C0382c[] c0382cArr) {
        int length = c0382cArr.length;
        int[] iArrCreateTable = fh.d.createTable(length);
        int[] iArrCreate = fh.d.create();
        fh.d.copy(c0382cArr[0].f25329c, 0, iArrCreate, 0);
        fh.d.copy(iArrCreate, 0, iArrCreateTable, 0);
        int i10 = 0;
        while (true) {
            int i11 = i10 + 1;
            if (i11 >= length) {
                break;
            }
            fh.d.mul(iArrCreate, c0382cArr[i11].f25329c, iArrCreate);
            fh.d.copy(iArrCreate, 0, iArrCreateTable, i11 * 16);
            i10 = i11;
        }
        fh.d.invVar(iArrCreate, iArrCreate);
        int[] iArrCreate2 = fh.d.create();
        while (i10 > 0) {
            int i12 = i10 - 1;
            fh.d.copy(iArrCreateTable, i12 * 16, iArrCreate2, 0);
            fh.d.mul(iArrCreate2, iArrCreate, iArrCreate2);
            fh.d.mul(iArrCreate, c0382cArr[i10].f25329c, iArrCreate);
            fh.d.copy(iArrCreate2, 0, c0382cArr[i10].f25329c, 0);
            i10 = i12;
        }
        fh.d.copy(iArrCreate, 0, c0382cArr[0].f25329c, 0);
    }

    public static void u(C0382c c0382c, b bVar) {
        fh.d.inv(c0382c.f25329c, bVar.f25326b);
        fh.d.mul(bVar.f25326b, c0382c.f25327a, bVar.f25325a);
        int[] iArr = bVar.f25326b;
        fh.d.mul(iArr, c0382c.f25328b, iArr);
        fh.d.normalize(bVar.f25325a);
        fh.d.normalize(bVar.f25326b);
    }

    public static boolean v(C0382c c0382c) {
        fh.d.normalize(c0382c.f25327a);
        fh.d.normalize(c0382c.f25328b);
        fh.d.normalize(c0382c.f25329c);
        return fh.d.isZeroVar(c0382c.f25327a) && !fh.d.isZeroVar(c0382c.f25328b) && fh.d.areEqualVar(c0382c.f25328b, c0382c.f25329c);
    }

    public static boolean validatePublicKeyFull(byte[] bArr, int i10) {
        byte[] bArrH = h(bArr, i10, 57);
        if (!e(bArrH)) {
            return false;
        }
        b bVar = new b();
        if (j(bArrH, false, bVar)) {
            return f(bVar);
        }
        return false;
    }

    public static e validatePublicKeyFullExport(byte[] bArr, int i10) {
        byte[] bArrH = h(bArr, i10, 57);
        if (!e(bArrH)) {
            return null;
        }
        b bVar = new b();
        if (j(bArrH, false, bVar) && f(bVar)) {
            return n(bVar);
        }
        return null;
    }

    public static boolean validatePublicKeyPartial(byte[] bArr, int i10) {
        byte[] bArrH = h(bArr, i10, 57);
        if (e(bArrH)) {
            return j(bArrH, false, new b());
        }
        return false;
    }

    public static e validatePublicKeyPartialExport(byte[] bArr, int i10) {
        byte[] bArrH = h(bArr, i10, 57);
        if (!e(bArrH)) {
            return null;
        }
        b bVar = new b();
        if (j(bArrH, false, bVar)) {
            return n(bVar);
        }
        return null;
    }

    public static boolean verify(byte[] bArr, int i10, e eVar, byte[] bArr2, byte[] bArr3, int i11, int i12) {
        return r(bArr, i10, eVar, bArr2, (byte) 0, bArr3, i11, i12);
    }

    public static boolean verifyPrehash(byte[] bArr, int i10, e eVar, byte[] bArr2, c0 c0Var) {
        byte[] bArr3 = new byte[64];
        if (64 == c0Var.doFinal(bArr3, 0, 64)) {
            return r(bArr, i10, eVar, bArr2, (byte) 1, bArr3, 0, 64);
        }
        throw new IllegalArgumentException(UserDataStore.PHONE);
    }

    public static void w(b bVar, C0382c c0382c, d dVar) {
        int[] iArr = dVar.f25331b;
        int[] iArr2 = dVar.f25332c;
        int[] iArr3 = dVar.f25333d;
        int[] iArr4 = dVar.f25334e;
        int[] iArr5 = dVar.f25335f;
        int[] iArr6 = dVar.f25336g;
        int[] iArr7 = dVar.f25337h;
        fh.d.sqr(c0382c.f25329c, iArr);
        fh.d.mul(bVar.f25325a, c0382c.f25327a, iArr2);
        fh.d.mul(bVar.f25326b, c0382c.f25328b, iArr3);
        fh.d.mul(iArr2, iArr3, iArr4);
        fh.d.mul(iArr4, 39081, iArr4);
        fh.d.add(iArr, iArr4, iArr5);
        fh.d.sub(iArr, iArr4, iArr6);
        fh.d.add(bVar.f25326b, bVar.f25325a, iArr7);
        fh.d.add(c0382c.f25328b, c0382c.f25327a, iArr4);
        fh.d.mul(iArr7, iArr4, iArr7);
        fh.d.add(iArr3, iArr2, iArr);
        fh.d.sub(iArr3, iArr2, iArr4);
        fh.d.carry(iArr);
        fh.d.sub(iArr7, iArr, iArr7);
        fh.d.mul(iArr7, c0382c.f25329c, iArr7);
        fh.d.mul(iArr4, c0382c.f25329c, iArr4);
        fh.d.mul(iArr5, iArr7, c0382c.f25327a);
        fh.d.mul(iArr4, iArr6, c0382c.f25328b);
        fh.d.mul(iArr5, iArr6, c0382c.f25329c);
    }

    public static void x(C0382c c0382c, C0382c c0382c2, d dVar) {
        int[] iArr = dVar.f25330a;
        int[] iArr2 = dVar.f25331b;
        int[] iArr3 = dVar.f25332c;
        int[] iArr4 = dVar.f25333d;
        int[] iArr5 = dVar.f25334e;
        int[] iArr6 = dVar.f25335f;
        int[] iArr7 = dVar.f25336g;
        int[] iArr8 = dVar.f25337h;
        fh.d.mul(c0382c.f25329c, c0382c2.f25329c, iArr);
        fh.d.sqr(iArr, iArr2);
        fh.d.mul(c0382c.f25327a, c0382c2.f25327a, iArr3);
        fh.d.mul(c0382c.f25328b, c0382c2.f25328b, iArr4);
        fh.d.mul(iArr3, iArr4, iArr5);
        fh.d.mul(iArr5, 39081, iArr5);
        fh.d.add(iArr2, iArr5, iArr6);
        fh.d.sub(iArr2, iArr5, iArr7);
        fh.d.add(c0382c.f25328b, c0382c.f25327a, iArr8);
        fh.d.add(c0382c2.f25328b, c0382c2.f25327a, iArr5);
        fh.d.mul(iArr8, iArr5, iArr8);
        fh.d.add(iArr4, iArr3, iArr2);
        fh.d.sub(iArr4, iArr3, iArr5);
        fh.d.carry(iArr2);
        fh.d.sub(iArr8, iArr2, iArr8);
        fh.d.mul(iArr8, iArr, iArr8);
        fh.d.mul(iArr5, iArr, iArr5);
        fh.d.mul(iArr6, iArr8, c0382c2.f25327a);
        fh.d.mul(iArr5, iArr7, c0382c2.f25328b);
        fh.d.mul(iArr6, iArr7, c0382c2.f25329c);
    }

    public static void y(boolean z10, b bVar, C0382c c0382c, d dVar) {
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        int[] iArr4;
        int[] iArr5 = dVar.f25331b;
        int[] iArr6 = dVar.f25332c;
        int[] iArr7 = dVar.f25333d;
        int[] iArr8 = dVar.f25334e;
        int[] iArr9 = dVar.f25335f;
        int[] iArr10 = dVar.f25336g;
        int[] iArr11 = dVar.f25337h;
        if (z10) {
            fh.d.sub(bVar.f25326b, bVar.f25325a, iArr11);
            iArr2 = iArr5;
            iArr = iArr8;
            iArr4 = iArr9;
            iArr3 = iArr10;
        } else {
            fh.d.add(bVar.f25326b, bVar.f25325a, iArr11);
            iArr = iArr5;
            iArr2 = iArr8;
            iArr3 = iArr9;
            iArr4 = iArr10;
        }
        fh.d.sqr(c0382c.f25329c, iArr5);
        fh.d.mul(bVar.f25325a, c0382c.f25327a, iArr6);
        fh.d.mul(bVar.f25326b, c0382c.f25328b, iArr7);
        fh.d.mul(iArr6, iArr7, iArr8);
        fh.d.mul(iArr8, 39081, iArr8);
        fh.d.add(iArr5, iArr8, iArr3);
        fh.d.sub(iArr5, iArr8, iArr4);
        fh.d.add(c0382c.f25328b, c0382c.f25327a, iArr8);
        fh.d.mul(iArr11, iArr8, iArr11);
        fh.d.add(iArr7, iArr6, iArr);
        fh.d.sub(iArr7, iArr6, iArr2);
        fh.d.carry(iArr);
        fh.d.sub(iArr11, iArr5, iArr11);
        fh.d.mul(iArr11, c0382c.f25329c, iArr11);
        fh.d.mul(iArr8, c0382c.f25329c, iArr8);
        fh.d.mul(iArr9, iArr11, c0382c.f25327a);
        fh.d.mul(iArr8, iArr10, c0382c.f25328b);
        fh.d.mul(iArr9, iArr10, c0382c.f25329c);
    }

    public static void z(boolean z10, C0382c c0382c, C0382c c0382c2, d dVar) {
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        int[] iArr4;
        int[] iArr5 = dVar.f25330a;
        int[] iArr6 = dVar.f25331b;
        int[] iArr7 = dVar.f25332c;
        int[] iArr8 = dVar.f25333d;
        int[] iArr9 = dVar.f25334e;
        int[] iArr10 = dVar.f25335f;
        int[] iArr11 = dVar.f25336g;
        int[] iArr12 = dVar.f25337h;
        if (z10) {
            fh.d.sub(c0382c.f25328b, c0382c.f25327a, iArr12);
            iArr2 = iArr6;
            iArr = iArr9;
            iArr4 = iArr10;
            iArr3 = iArr11;
        } else {
            fh.d.add(c0382c.f25328b, c0382c.f25327a, iArr12);
            iArr = iArr6;
            iArr2 = iArr9;
            iArr3 = iArr10;
            iArr4 = iArr11;
        }
        fh.d.mul(c0382c.f25329c, c0382c2.f25329c, iArr5);
        fh.d.sqr(iArr5, iArr6);
        fh.d.mul(c0382c.f25327a, c0382c2.f25327a, iArr7);
        fh.d.mul(c0382c.f25328b, c0382c2.f25328b, iArr8);
        fh.d.mul(iArr7, iArr8, iArr9);
        fh.d.mul(iArr9, 39081, iArr9);
        fh.d.add(iArr6, iArr9, iArr3);
        fh.d.sub(iArr6, iArr9, iArr4);
        fh.d.add(c0382c2.f25328b, c0382c2.f25327a, iArr9);
        fh.d.mul(iArr12, iArr9, iArr12);
        fh.d.add(iArr8, iArr7, iArr);
        fh.d.sub(iArr8, iArr7, iArr2);
        fh.d.carry(iArr);
        fh.d.sub(iArr12, iArr6, iArr12);
        fh.d.mul(iArr12, iArr5, iArr12);
        fh.d.mul(iArr9, iArr5, iArr9);
        fh.d.mul(iArr10, iArr12, c0382c2.f25327a);
        fh.d.mul(iArr9, iArr11, c0382c2.f25328b);
        fh.d.mul(iArr10, iArr11, c0382c2.f25329c);
    }

    public static void generatePublicKey(byte[] bArr, int i10, byte[] bArr2, int i11) {
        c0 c0VarI = i();
        byte[] bArr3 = new byte[114];
        c0VarI.update(bArr, i10, 57);
        c0VarI.doFinal(bArr3, 0, 114);
        byte[] bArr4 = new byte[57];
        G(bArr3, 0, bArr4);
        I(bArr4, bArr2, i11);
    }

    public static void sign(byte[] bArr, int i10, byte[] bArr2, byte[] bArr3, int i11, int i12, byte[] bArr4, int i13) {
        p(bArr, i10, bArr2, (byte) 0, bArr3, i11, i12, bArr4, i13);
    }

    public static void signPrehash(byte[] bArr, int i10, byte[] bArr2, int i11, byte[] bArr3, byte[] bArr4, int i12, byte[] bArr5, int i13) {
        q(bArr, i10, bArr2, i11, bArr3, (byte) 1, bArr4, i12, 64, bArr5, i13);
    }

    public static boolean verify(byte[] bArr, int i10, byte[] bArr2, int i11, byte[] bArr3, byte[] bArr4, int i12, int i13) {
        return s(bArr, i10, bArr2, i11, bArr3, (byte) 0, bArr4, i12, i13);
    }

    public static boolean verifyPrehash(byte[] bArr, int i10, e eVar, byte[] bArr2, byte[] bArr3, int i11) {
        return r(bArr, i10, eVar, bArr2, (byte) 1, bArr3, i11, 64);
    }

    public static void signPrehash(byte[] bArr, int i10, byte[] bArr2, c0 c0Var, byte[] bArr3, int i11) {
        byte[] bArr4 = new byte[64];
        if (64 != c0Var.doFinal(bArr4, 0, 64)) {
            throw new IllegalArgumentException(UserDataStore.PHONE);
        }
        p(bArr, i10, bArr2, (byte) 1, bArr4, 0, 64, bArr3, i11);
    }

    public static boolean verifyPrehash(byte[] bArr, int i10, byte[] bArr2, int i11, byte[] bArr3, c0 c0Var) {
        byte[] bArr4 = new byte[64];
        if (64 == c0Var.doFinal(bArr4, 0, 64)) {
            return s(bArr, i10, bArr2, i11, bArr3, (byte) 1, bArr4, 0, 64);
        }
        throw new IllegalArgumentException(UserDataStore.PHONE);
    }

    public static void signPrehash(byte[] bArr, int i10, byte[] bArr2, byte[] bArr3, int i11, byte[] bArr4, int i12) {
        p(bArr, i10, bArr2, (byte) 1, bArr3, i11, 64, bArr4, i12);
    }

    public static boolean verifyPrehash(byte[] bArr, int i10, byte[] bArr2, int i11, byte[] bArr3, byte[] bArr4, int i12) {
        return s(bArr, i10, bArr2, i11, bArr3, (byte) 1, bArr4, i12, 64);
    }
}
