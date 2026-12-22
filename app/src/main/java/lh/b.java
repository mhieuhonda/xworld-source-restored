package lh;

import java.security.SecureRandom;

/* JADX INFO: loaded from: classes7.dex */
public class b {
    public static final int KyberN = 256;
    public static final int KyberPolyBytes = 384;
    public static final int KyberQ = 3329;
    public static final int KyberQinv = 62209;
    public static final int KyberSymBytes = 32;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SecureRandom f32931a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c f32932b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f32933c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f32934d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f32935e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f32936f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f32937g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f32938h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f32939i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f32940j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f32941k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f32942l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f32943m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f32944n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f32945o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f32946p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f32947q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f32948r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final l f32949s;

    /* JADX WARN: Removed duplicated region for block: B:16:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public b(int r5, boolean r6) {
        /*
            r4 = this;
            r4.<init>()
            r4.f32933c = r5
            r0 = 128(0x80, float:1.8E-43)
            r1 = 3
            r2 = 32
            r3 = 2
            if (r5 == r3) goto L42
            if (r5 == r1) goto L3b
            r0 = 4
            if (r5 != r0) goto L1f
            r4.f32937g = r3
            r0 = 160(0xa0, float:2.24E-43)
            r4.f32935e = r0
            int r0 = r5 * 352
        L1a:
            r4.f32936f = r0
            r4.f32948r = r2
            goto L45
        L1f:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "K: "
            r0.append(r1)
            r0.append(r5)
            java.lang.String r5 = " is not supported for Crystals Kyber"
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            r6.<init>(r5)
            throw r6
        L3b:
            r4.f32937g = r3
        L3d:
            r4.f32935e = r0
            int r0 = r5 * 320
            goto L1a
        L42:
            r4.f32937g = r1
            goto L3d
        L45:
            int r5 = r5 * 384
            r4.f32934d = r5
            int r0 = r5 + 32
            r4.f32938h = r0
            r4.f32939i = r5
            int r1 = r4.f32936f
            int r3 = r4.f32935e
            int r1 = r1 + r3
            r4.f32940j = r1
            r4.f32941k = r0
            int r5 = r5 + r0
            int r5 = r5 + 64
            r4.f32942l = r5
            r4.f32943m = r1
            r4.f32944n = r2
            r4.f32945o = r5
            r4.f32946p = r0
            r4.f32947q = r1
            if (r6 == 0) goto L71
            lh.l$a r5 = new lh.l$a
            r5.<init>()
        L6e:
            r4.f32949s = r5
            goto L77
        L71:
            lh.l$b r5 = new lh.l$b
            r5.<init>()
            goto L6e
        L77:
            lh.c r5 = new lh.c
            r5.<init>(r4)
            r4.f32932b = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: lh.b.<init>(int, boolean):void");
    }

    public static int getKyberEta2() {
        return 2;
    }

    public static int getKyberIndCpaMsgBytes() {
        return 32;
    }

    public final void a(byte[] bArr, byte[] bArr2, int i10, boolean z10) {
        if (z10) {
            System.arraycopy(bArr2, 0, bArr, 0, i10);
        } else {
            System.arraycopy(bArr, 0, bArr, 0, i10);
        }
    }

    public byte[][] generateKemKeyPair() {
        byte[][] bArrA = this.f32932b.a();
        int i10 = this.f32939i;
        byte[] bArr = new byte[i10];
        System.arraycopy(bArrA[1], 0, bArr, 0, i10);
        byte[] bArr2 = new byte[32];
        this.f32949s.b(bArr2, bArrA[0], 0);
        byte[] bArr3 = new byte[32];
        this.f32931a.nextBytes(bArr3);
        int i11 = this.f32938h;
        byte[] bArr4 = new byte[i11];
        System.arraycopy(bArrA[0], 0, bArr4, 0, i11);
        int i12 = i11 - 32;
        return new byte[][]{org.bouncycastle.util.a.copyOfRange(bArr4, 0, i12), org.bouncycastle.util.a.copyOfRange(bArr4, i12, i11), bArr, bArr2, bArr3};
    }

    public int getCryptoBytes() {
        return this.f32944n;
    }

    public int getCryptoCipherTextBytes() {
        return this.f32947q;
    }

    public int getCryptoPublicKeyBytes() {
        return this.f32946p;
    }

    public int getCryptoSecretKeyBytes() {
        return this.f32945o;
    }

    public int getKyberCipherTextBytes() {
        return this.f32943m;
    }

    public int getKyberEta1() {
        return this.f32937g;
    }

    public int getKyberIndCpaBytes() {
        return this.f32940j;
    }

    public int getKyberIndCpaPublicKeyBytes() {
        return this.f32938h;
    }

    public int getKyberIndCpaSecretKeyBytes() {
        return this.f32939i;
    }

    public int getKyberK() {
        return this.f32933c;
    }

    public int getKyberPolyCompressedBytes() {
        return this.f32935e;
    }

    public int getKyberPolyVecBytes() {
        return this.f32934d;
    }

    public int getKyberPolyVecCompressedBytes() {
        return this.f32936f;
    }

    public int getKyberPublicKeyBytes() {
        return this.f32941k;
    }

    public int getKyberSecretKeyBytes() {
        return this.f32942l;
    }

    public void getRandomBytes(byte[] bArr) {
        this.f32931a.nextBytes(bArr);
    }

    public l getSymmetric() {
        return this.f32949s;
    }

    public void init(SecureRandom secureRandom) {
        this.f32931a = secureRandom;
    }

    public byte[] kemDecrypt(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[64];
        byte[] bArr4 = new byte[64];
        byte[] bArrCopyOfRange = org.bouncycastle.util.a.copyOfRange(bArr2, this.f32939i, bArr2.length);
        System.arraycopy(this.f32932b.decrypt(bArr, bArr2), 0, bArr3, 0, 32);
        System.arraycopy(bArr2, this.f32942l - 64, bArr3, 32, 32);
        this.f32949s.a(bArr4, bArr3);
        boolean z10 = !org.bouncycastle.util.a.constantTimeAreEqual(bArr, this.f32932b.encrypt(org.bouncycastle.util.a.copyOfRange(bArr3, 0, 32), bArrCopyOfRange, org.bouncycastle.util.a.copyOfRange(bArr4, 32, 64)));
        this.f32949s.b(bArr4, bArr, 32);
        int i10 = this.f32942l;
        a(bArr4, org.bouncycastle.util.a.copyOfRange(bArr2, i10 - 32, i10), 32, z10);
        return org.bouncycastle.util.a.copyOfRange(bArr4, 0, this.f32948r);
    }

    public byte[][] kemEncrypt(byte[] bArr) {
        if (bArr.length != this.f32938h) {
            throw new IllegalArgumentException("Input validation Error: Type check failed for ml-kem encapsulation");
        }
        j jVar = new j(this);
        if (!org.bouncycastle.util.a.areEqual(this.f32932b.packPublicKey(jVar, this.f32932b.unpackPublicKey(jVar, bArr)), bArr)) {
            throw new IllegalArgumentException("Input validation: Modulus check failed for ml-kem encapsulation");
        }
        byte[] bArr2 = new byte[64];
        byte[] bArr3 = new byte[64];
        byte[] bArr4 = new byte[32];
        this.f32931a.nextBytes(bArr4);
        System.arraycopy(bArr4, 0, bArr2, 0, 32);
        this.f32949s.b(bArr2, bArr, 32);
        this.f32949s.a(bArr3, bArr2);
        byte[] bArrEncrypt = this.f32932b.encrypt(org.bouncycastle.util.a.copyOfRange(bArr2, 0, 32), bArr, org.bouncycastle.util.a.copyOfRange(bArr3, 32, 64));
        int i10 = this.f32948r;
        byte[] bArr5 = new byte[i10];
        System.arraycopy(bArr3, 0, bArr5, 0, i10);
        return new byte[][]{bArr5, bArrEncrypt};
    }
}
