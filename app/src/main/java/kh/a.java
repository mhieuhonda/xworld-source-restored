package kh;

import java.security.SecureRandom;
import kh.n;

/* JADX INFO: loaded from: classes7.dex */
public class a {
    public static final int CrhBytes = 64;
    public static final int DilithiumD = 13;
    public static final int DilithiumN = 256;
    public static final int DilithiumPolyT0PackedBytes = 416;
    public static final int DilithiumPolyT1PackedBytes = 320;
    public static final int DilithiumQ = 8380417;
    public static final int DilithiumQinv = 58728449;
    public static final int DilithiumRootOfUnity = 1753;
    public static final int RndBytes = 32;
    public static final int SeedBytes = 32;
    public static final int TrBytes = 64;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SecureRandom f30116a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final org.bouncycastle.crypto.digests.m f30117b = new org.bouncycastle.crypto.digests.m(128);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final org.bouncycastle.crypto.digests.m f30118c = new org.bouncycastle.crypto.digests.m(256);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f30119d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f30120e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f30121f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f30122g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f30123h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f30124i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f30125j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f30126k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f30127l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f30128m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f30129n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f30130o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f30131p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f30132q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f30133r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f30134s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f30135t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f30136u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final n f30137v;

    public a(int i10, SecureRandom secureRandom, boolean z10) {
        int i11;
        int i12;
        int i13;
        this.f30123h = i10;
        if (i10 != 2) {
            if (i10 == 3) {
                this.f30124i = 6;
                this.f30125j = 5;
                this.f30126k = 4;
                this.f30127l = 49;
                this.f30128m = 196;
                this.f30129n = 524288;
                this.f30130o = 261888;
                this.f30131p = 55;
                this.f30120e = 640;
                this.f30121f = 128;
                this.f30122g = 128;
                i13 = 48;
            } else {
                if (i10 != 5) {
                    throw new IllegalArgumentException("The mode " + i10 + "is not supported by Crystals Dilithium!");
                }
                this.f30124i = 8;
                this.f30125j = 7;
                this.f30126k = 2;
                this.f30127l = 60;
                this.f30128m = 120;
                this.f30129n = 524288;
                this.f30130o = 261888;
                this.f30131p = 75;
                this.f30120e = 640;
                this.f30121f = 128;
                this.f30122g = 96;
                i13 = 64;
            }
            this.f30132q = i13;
        } else {
            this.f30124i = 4;
            this.f30125j = 4;
            this.f30126k = 2;
            this.f30127l = 39;
            this.f30128m = 78;
            this.f30129n = 131072;
            this.f30130o = 95232;
            this.f30131p = 80;
            this.f30120e = 576;
            this.f30121f = 192;
            this.f30122g = 96;
            this.f30132q = 32;
        }
        this.f30137v = z10 ? new n.a() : new n.b();
        this.f30116a = secureRandom;
        int i14 = this.f30131p;
        int i15 = this.f30124i;
        int i16 = i14 + i15;
        this.f30119d = i16;
        this.f30133r = (i15 * DilithiumPolyT1PackedBytes) + 32;
        int i17 = this.f30125j;
        int i18 = this.f30122g;
        this.f30134s = (i17 * i18) + 96 + (i18 * i15) + (i15 * 416);
        this.f30135t = this.f30132q + (i17 * this.f30120e) + i16;
        int i19 = this.f30129n;
        if (i19 == 131072) {
            i11 = this.f30137v.f30171b;
            i12 = i11 + 575;
        } else {
            if (i19 != 524288) {
                throw new RuntimeException("Wrong Dilithium Gamma1!");
            }
            i11 = this.f30137v.f30171b;
            i12 = i11 + 639;
        }
        this.f30136u = i12 / i11;
    }

    public n GetSymmetric() {
        return this.f30137v;
    }

    public int a() {
        return this.f30135t;
    }

    public int b() {
        return this.f30133r;
    }

    public int c() {
        return this.f30128m;
    }

    public int d() {
        return this.f30132q;
    }

    public int e() {
        return this.f30126k;
    }

    public int f() {
        return this.f30129n;
    }

    public int g() {
        return this.f30130o;
    }

    public byte[][] generateKeyPair() {
        byte[] bArr = new byte[32];
        byte[] bArr2 = new byte[128];
        byte[] bArr3 = new byte[64];
        byte[] bArr4 = new byte[32];
        byte[] bArr5 = new byte[64];
        byte[] bArr6 = new byte[32];
        k kVar = new k(this);
        j jVar = new j(this);
        i iVar = new i(this);
        i iVar2 = new i(this);
        i iVar3 = new i(this);
        this.f30116a.nextBytes(bArr);
        this.f30118c.update(bArr, 0, 32);
        this.f30118c.doFinal(bArr2, 0, 128);
        System.arraycopy(bArr2, 0, bArr4, 0, 32);
        System.arraycopy(bArr2, 32, bArr5, 0, 64);
        System.arraycopy(bArr2, 96, bArr6, 0, 32);
        kVar.expandMatrix(bArr4);
        jVar.uniformEta(bArr5, (short) 0);
        iVar.uniformEta(bArr5, (short) this.f30125j);
        j jVar2 = new j(this);
        jVar.copyPolyVecL(jVar2);
        jVar2.polyVecNtt();
        kVar.pointwiseMontgomery(iVar2, jVar2);
        iVar2.reduce();
        iVar2.invNttToMont();
        iVar2.addPolyVecK(iVar);
        iVar2.conditionalAddQ();
        iVar2.power2Round(iVar3);
        byte[] bArrA = g.a(iVar2, this);
        this.f30118c.update(bArr4, 0, 32);
        this.f30118c.update(bArrA, 0, bArrA.length);
        this.f30118c.doFinal(bArr3, 0, 64);
        byte[][] bArrB = g.b(bArr4, bArr3, bArr6, iVar3, jVar, iVar, this);
        return new byte[][]{bArrB[0], bArrB[1], bArrB[2], bArrB[3], bArrB[4], bArrB[5], bArrA};
    }

    public int h() {
        return this.f30124i;
    }

    public int i() {
        return this.f30125j;
    }

    public int j() {
        return this.f30123h;
    }

    public int k() {
        return this.f30131p;
    }

    public int l() {
        return this.f30122g;
    }

    public int m() {
        return this.f30121f;
    }

    public int n() {
        return this.f30120e;
    }

    public int o() {
        return this.f30127l;
    }

    public int p() {
        return this.f30136u;
    }

    public byte[] sign(byte[] bArr, int i10, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, byte[] bArr6, byte[] bArr7) {
        return signSignature(bArr, i10, bArr2, bArr3, bArr4, bArr5, bArr6, bArr7);
    }

    public boolean signOpen(byte[] bArr, byte[] bArr2, int i10, byte[] bArr3, byte[] bArr4) {
        return signVerify(bArr2, i10, bArr, bArr.length, bArr3, bArr4);
    }

    public byte[] signSignature(byte[] bArr, int i10, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, byte[] bArr6, byte[] bArr7) {
        i iVar;
        byte[] bArr8 = new byte[this.f30135t + i10];
        byte[] bArr9 = new byte[64];
        byte[] bArr10 = new byte[64];
        j jVar = new j(this);
        j jVar2 = new j(this);
        j jVar3 = new j(this);
        i iVar2 = new i(this);
        i iVar3 = new i(this);
        i iVar4 = new i(this);
        i iVar5 = new i(this);
        i iVar6 = new i(this);
        h hVar = new h(this);
        k kVar = new k(this);
        i iVar7 = iVar6;
        h hVar2 = hVar;
        g.e(iVar2, jVar, iVar3, bArr5, bArr6, bArr7, this);
        this.f30118c.update(bArr4, 0, 64);
        this.f30118c.update(bArr, 0, i10);
        this.f30118c.doFinal(bArr9, 0, 64);
        byte[] bArr11 = new byte[32];
        SecureRandom secureRandom = this.f30116a;
        if (secureRandom != null) {
            secureRandom.nextBytes(bArr11);
        }
        byte[] bArrCopyOf = org.bouncycastle.util.a.copyOf(bArr3, 128);
        System.arraycopy(bArr11, 0, bArrCopyOf, 32, 32);
        System.arraycopy(bArr9, 0, bArrCopyOf, 64, 64);
        this.f30118c.update(bArrCopyOf, 0, 128);
        this.f30118c.doFinal(bArr10, 0, 64);
        k kVar2 = kVar;
        kVar2.expandMatrix(bArr2);
        jVar.polyVecNtt();
        iVar3.polyVecNtt();
        iVar2.polyVecNtt();
        int i11 = 0;
        short s10 = 0;
        while (i11 < 1000) {
            int i12 = i11 + 1;
            short s11 = (short) (s10 + 1);
            jVar2.uniformGamma1(bArr10, s10);
            jVar2.copyPolyVecL(jVar3);
            jVar3.polyVecNtt();
            kVar2.pointwiseMontgomery(iVar4, jVar3);
            iVar4.reduce();
            iVar4.invNttToMont();
            iVar4.conditionalAddQ();
            iVar4.decompose(iVar5);
            System.arraycopy(iVar4.packW1(), 0, bArr8, 0, this.f30124i * this.f30121f);
            this.f30118c.update(bArr9, 0, 64);
            k kVar3 = kVar2;
            this.f30118c.update(bArr8, 0, this.f30124i * this.f30121f);
            this.f30118c.doFinal(bArr8, 0, this.f30132q);
            h hVar3 = hVar2;
            hVar3.challenge(org.bouncycastle.util.a.copyOfRange(bArr8, 0, 32));
            hVar3.polyNtt();
            jVar3.pointwisePolyMontgomery(hVar3, jVar);
            jVar3.invNttToMont();
            jVar3.addPolyVecL(jVar2);
            jVar3.reduce();
            if (jVar3.checkNorm(this.f30129n - this.f30128m)) {
                iVar = iVar7;
            } else {
                iVar = iVar7;
                iVar.pointwisePolyMontgomery(hVar3, iVar3);
                iVar.invNttToMont();
                iVar5.subtract(iVar);
                iVar5.reduce();
                if (iVar5.checkNorm(this.f30130o - this.f30128m)) {
                    continue;
                } else {
                    iVar.pointwisePolyMontgomery(hVar3, iVar2);
                    iVar.invNttToMont();
                    iVar.reduce();
                    if (iVar.checkNorm(this.f30130o)) {
                        continue;
                    } else {
                        iVar5.addPolyVecK(iVar);
                        iVar5.conditionalAddQ();
                        if (iVar.makeHint(iVar5, iVar4) <= this.f30131p) {
                            return g.c(bArr8, jVar3, iVar, this);
                        }
                    }
                }
            }
            iVar7 = iVar;
            hVar2 = hVar3;
            s10 = s11;
            kVar2 = kVar3;
            i11 = i12;
        }
        return null;
    }

    public boolean signVerify(byte[] bArr, int i10, byte[] bArr2, int i11, byte[] bArr3, byte[] bArr4) {
        byte[] bArr5 = new byte[64];
        byte[] bArr6 = new byte[this.f30132q];
        h hVar = new h(this);
        k kVar = new k(this);
        j jVar = new j(this);
        i iVar = new i(this);
        i iVar2 = new i(this);
        i iVar3 = new i(this);
        if (i10 != this.f30135t) {
            return false;
        }
        i iVarD = g.d(iVar, bArr4, this);
        if (!g.f(jVar, iVar3, bArr, this)) {
            return false;
        }
        byte[] bArrCopyOfRange = org.bouncycastle.util.a.copyOfRange(bArr, 0, this.f30132q);
        if (jVar.checkNorm(f() - c())) {
            return false;
        }
        this.f30118c.update(bArr3, 0, bArr3.length);
        this.f30118c.update(bArr4, 0, bArr4.length);
        this.f30118c.doFinal(bArr5, 0, 64);
        this.f30118c.update(bArr5, 0, 64);
        this.f30118c.update(bArr2, 0, i11);
        this.f30118c.doFinal(bArr5, 0);
        hVar.challenge(org.bouncycastle.util.a.copyOfRange(bArrCopyOfRange, 0, 32));
        kVar.expandMatrix(bArr3);
        jVar.polyVecNtt();
        kVar.pointwiseMontgomery(iVar2, jVar);
        hVar.polyNtt();
        iVarD.shiftLeft();
        iVarD.polyVecNtt();
        iVarD.pointwisePolyMontgomery(hVar, iVarD);
        iVar2.subtract(iVarD);
        iVar2.reduce();
        iVar2.invNttToMont();
        iVar2.conditionalAddQ();
        iVar2.useHint(iVar2, iVar3);
        byte[] bArrPackW1 = iVar2.packW1();
        org.bouncycastle.crypto.digests.m mVar = new org.bouncycastle.crypto.digests.m(256);
        mVar.update(bArr5, 0, 64);
        mVar.update(bArrPackW1, 0, this.f30124i * this.f30121f);
        mVar.doFinal(bArr6, 0, this.f30132q);
        for (int i12 = 0; i12 < this.f30132q; i12++) {
            if (bArrCopyOfRange[i12] != bArr6[i12]) {
                return false;
            }
        }
        return true;
    }
}
