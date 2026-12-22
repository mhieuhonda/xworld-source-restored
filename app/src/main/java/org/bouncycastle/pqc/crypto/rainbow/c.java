package org.bouncycastle.pqc.crypto.rainbow;

import java.security.SecureRandom;

/* JADX INFO: loaded from: classes7.dex */
public class c {
    public short[][][] A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public short[][][] f35992B;
    public short[][][] C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public short[][][] f35993D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public short[][][] f35994E;
    public short[][][] F;
    public short[][][] G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SecureRandom f35995a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Version f35996b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public e f35997c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a f35998d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f35999e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f36000f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f36001g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public byte[] f36002h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public byte[] f36003i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public short[][] f36004j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public short[][] f36005k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public short[][] f36006l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public short[][] f36007m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public short[][] f36008n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public short[][][] f36009o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public short[][][] f36010p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public short[][][] f36011q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public short[][][] f36012r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public short[][][] f36013s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public short[][][] f36014t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public short[][][] f36015u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public short[][][] f36016v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public short[][][] f36017w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public short[][][] f36018x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public short[][][] f36019y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public short[][][] f36020z;

    public c(e eVar, SecureRandom secureRandom) {
        this.f35998d = new a();
        this.f35997c = eVar;
        this.f35995a = secureRandom;
        this.f35996b = eVar.i();
        this.f35999e = this.f35997c.h();
        this.f36000f = this.f35997c.f();
        this.f36001g = this.f35997c.g();
    }

    public final void a() {
        this.f36009o = h.cloneArray(this.f36016v);
        this.f36010p = new short[this.f36000f][][];
        for (int i10 = 0; i10 < this.f36000f; i10++) {
            this.f36010p[i10] = this.f35998d.addMatrixTranspose(this.f36016v[i10]);
            short[][][] sArr = this.f36010p;
            sArr[i10] = this.f35998d.multiplyMatrix(sArr[i10], this.f36005k);
            short[][][] sArr2 = this.f36010p;
            sArr2[i10] = this.f35998d.addMatrix(sArr2[i10], this.f36017w[i10]);
        }
        int i11 = this.f36001g;
        this.f36012r = new short[i11][][];
        this.f36013s = new short[i11][][];
        this.f36014t = new short[i11][][];
        this.f36015u = new short[i11][][];
        this.f36011q = h.cloneArray(this.f35992B);
        for (int i12 = 0; i12 < this.f36001g; i12++) {
            short[][] sArrAddMatrixTranspose = this.f35998d.addMatrixTranspose(this.f35992B[i12]);
            this.f36012r[i12] = this.f35998d.multiplyMatrix(sArrAddMatrixTranspose, this.f36005k);
            short[][][] sArr3 = this.f36012r;
            sArr3[i12] = this.f35998d.addMatrix(sArr3[i12], this.C[i12]);
            this.f36013s[i12] = this.f35998d.multiplyMatrix(sArrAddMatrixTranspose, this.f36008n);
            short[][] sArrMultiplyMatrix = this.f35998d.multiplyMatrix(this.C[i12], this.f36007m);
            short[][][] sArr4 = this.f36013s;
            sArr4[i12] = this.f35998d.addMatrix(sArr4[i12], sArrMultiplyMatrix);
            short[][][] sArr5 = this.f36013s;
            sArr5[i12] = this.f35998d.addMatrix(sArr5[i12], this.f35993D[i12]);
            short[][] sArrAddMatrix = this.f35998d.addMatrix(this.f35998d.multiplyMatrix(this.f35992B[i12], this.f36005k), this.C[i12]);
            short[][] sArrTranspose = this.f35998d.transpose(this.f36005k);
            this.f36014t[i12] = this.f35998d.multiplyMatrix(sArrTranspose, sArrAddMatrix);
            short[][][] sArr6 = this.f36014t;
            sArr6[i12] = this.f35998d.addMatrix(sArr6[i12], this.f35994E[i12]);
            short[][][] sArr7 = this.f36014t;
            sArr7[i12] = this.f35998d.to_UT(sArr7[i12]);
            this.f36015u[i12] = this.f35998d.multiplyMatrix(sArrTranspose, this.f36013s[i12]);
            a aVar = this.f35998d;
            short[][] sArrMultiplyMatrix2 = aVar.multiplyMatrix(aVar.transpose(this.C[i12]), this.f36008n);
            short[][][] sArr8 = this.f36015u;
            sArr8[i12] = this.f35998d.addMatrix(sArr8[i12], sArrMultiplyMatrix2);
            short[][] sArrMultiplyMatrix3 = this.f35998d.multiplyMatrix(this.f35998d.addMatrixTranspose(this.f35994E[i12]), this.f36007m);
            short[][][] sArr9 = this.f36015u;
            sArr9[i12] = this.f35998d.addMatrix(sArr9[i12], sArrMultiplyMatrix3);
            short[][][] sArr10 = this.f36015u;
            sArr10[i12] = this.f35998d.addMatrix(sArr10[i12], this.F[i12]);
        }
    }

    public final void b() {
        short[][] sArrTranspose = this.f35998d.transpose(this.f36005k);
        short[][] sArrTranspose2 = this.f35998d.transpose(this.f36006l);
        this.f36016v = h.cloneArray(this.f36009o);
        this.f36017w = new short[this.f36000f][][];
        for (int i10 = 0; i10 < this.f36000f; i10++) {
            this.f36017w[i10] = this.f35998d.addMatrixTranspose(this.f36009o[i10]);
            short[][][] sArr = this.f36017w;
            sArr[i10] = this.f35998d.multiplyMatrix(sArr[i10], this.f36005k);
            short[][][] sArr2 = this.f36017w;
            sArr2[i10] = this.f35998d.addMatrix(sArr2[i10], this.f36010p[i10]);
        }
        d(sArrTranspose, sArrTranspose2);
        int i11 = this.f36001g;
        this.C = new short[i11][][];
        this.f35993D = new short[i11][][];
        this.f35994E = new short[i11][][];
        this.F = new short[i11][][];
        this.f35992B = h.cloneArray(this.f36011q);
        for (int i12 = 0; i12 < this.f36001g; i12++) {
            short[][] sArrAddMatrixTranspose = this.f35998d.addMatrixTranspose(this.f36011q[i12]);
            this.C[i12] = this.f35998d.multiplyMatrix(sArrAddMatrixTranspose, this.f36005k);
            short[][][] sArr3 = this.C;
            sArr3[i12] = this.f35998d.addMatrix(sArr3[i12], this.f36012r[i12]);
            this.f35993D[i12] = this.f35998d.multiplyMatrix(sArrAddMatrixTranspose, this.f36006l);
            short[][] sArrMultiplyMatrix = this.f35998d.multiplyMatrix(this.f36012r[i12], this.f36007m);
            short[][][] sArr4 = this.f35993D;
            sArr4[i12] = this.f35998d.addMatrix(sArr4[i12], sArrMultiplyMatrix);
            short[][][] sArr5 = this.f35993D;
            sArr5[i12] = this.f35998d.addMatrix(sArr5[i12], this.f36013s[i12]);
            this.f35994E[i12] = this.f35998d.multiplyMatrix(sArrTranspose, this.f35998d.addMatrix(this.f35998d.multiplyMatrix(this.f36011q[i12], this.f36005k), this.f36012r[i12]));
            short[][][] sArr6 = this.f35994E;
            sArr6[i12] = this.f35998d.addMatrix(sArr6[i12], this.f36014t[i12]);
            short[][][] sArr7 = this.f35994E;
            sArr7[i12] = this.f35998d.to_UT(sArr7[i12]);
            this.F[i12] = this.f35998d.multiplyMatrix(sArrTranspose, this.f35993D[i12]);
            a aVar = this.f35998d;
            short[][] sArrMultiplyMatrix2 = aVar.multiplyMatrix(aVar.transpose(this.f36012r[i12]), this.f36006l);
            short[][][] sArr8 = this.F;
            sArr8[i12] = this.f35998d.addMatrix(sArr8[i12], sArrMultiplyMatrix2);
            short[][] sArrMultiplyMatrix3 = this.f35998d.multiplyMatrix(this.f35998d.addMatrixTranspose(this.f36014t[i12]), this.f36007m);
            short[][][] sArr9 = this.F;
            sArr9[i12] = this.f35998d.addMatrix(sArr9[i12], sArrMultiplyMatrix3);
            short[][][] sArr10 = this.F;
            sArr10[i12] = this.f35998d.addMatrix(sArr10[i12], this.f36015u[i12]);
        }
        e(sArrTranspose2);
    }

    public final void c() {
        short[][] sArrTranspose = this.f35998d.transpose(this.f36005k);
        short[][] sArrTranspose2 = this.f35998d.transpose(this.f36006l);
        d(sArrTranspose, sArrTranspose2);
        e(sArrTranspose2);
    }

    public final void d(short[][] sArr, short[][] sArr2) {
        int i10 = this.f36000f;
        this.f36018x = new short[i10][][];
        this.f36019y = new short[i10][][];
        this.f36020z = new short[i10][][];
        this.A = new short[i10][][];
        for (int i11 = 0; i11 < this.f36000f; i11++) {
            short[][] sArrMultiplyMatrix = this.f35998d.multiplyMatrix(this.f36010p[i11], this.f36007m);
            this.f36018x[i11] = this.f35998d.addMatrixTranspose(this.f36009o[i11]);
            short[][][] sArr3 = this.f36018x;
            sArr3[i11] = this.f35998d.multiplyMatrix(sArr3[i11], this.f36006l);
            short[][][] sArr4 = this.f36018x;
            sArr4[i11] = this.f35998d.addMatrix(sArr4[i11], sArrMultiplyMatrix);
            this.f36019y[i11] = this.f35998d.multiplyMatrix(this.f36009o[i11], this.f36005k);
            short[][][] sArr5 = this.f36019y;
            sArr5[i11] = this.f35998d.addMatrix(sArr5[i11], this.f36010p[i11]);
            short[][][] sArr6 = this.f36019y;
            sArr6[i11] = this.f35998d.multiplyMatrix(sArr, sArr6[i11]);
            short[][][] sArr7 = this.f36019y;
            sArr7[i11] = this.f35998d.to_UT(sArr7[i11]);
            a aVar = this.f35998d;
            short[][] sArrMultiplyMatrix2 = aVar.multiplyMatrix(aVar.transpose(this.f36010p[i11]), this.f36006l);
            this.f36020z[i11] = this.f35998d.multiplyMatrix(sArr, this.f36018x[i11]);
            short[][][] sArr8 = this.f36020z;
            sArr8[i11] = this.f35998d.addMatrix(sArr8[i11], sArrMultiplyMatrix2);
            this.A[i11] = this.f35998d.addMatrix(this.f35998d.multiplyMatrix(this.f36009o[i11], this.f36006l), sArrMultiplyMatrix);
            short[][][] sArr9 = this.A;
            sArr9[i11] = this.f35998d.multiplyMatrix(sArr2, sArr9[i11]);
            short[][][] sArr10 = this.A;
            sArr10[i11] = this.f35998d.to_UT(sArr10[i11]);
        }
    }

    public final void e(short[][] sArr) {
        this.G = new short[this.f36001g][][];
        for (int i10 = 0; i10 < this.f36001g; i10++) {
            this.G[i10] = this.f35998d.multiplyMatrix(this.f36011q[i10], this.f36006l);
            short[][] sArrMultiplyMatrix = this.f35998d.multiplyMatrix(this.f36012r[i10], this.f36007m);
            short[][][] sArr2 = this.G;
            sArr2[i10] = this.f35998d.addMatrix(sArr2[i10], sArrMultiplyMatrix);
            short[][][] sArr3 = this.G;
            sArr3[i10] = this.f35998d.addMatrix(sArr3[i10], this.f36013s[i10]);
            short[][][] sArr4 = this.G;
            sArr4[i10] = this.f35998d.multiplyMatrix(sArr, sArr4[i10]);
            short[][] sArrAddMatrix = this.f35998d.addMatrix(this.f35998d.multiplyMatrix(this.f36014t[i10], this.f36007m), this.f36015u[i10]);
            a aVar = this.f35998d;
            short[][] sArrMultiplyMatrix2 = aVar.multiplyMatrix(aVar.transpose(this.f36007m), sArrAddMatrix);
            short[][][] sArr5 = this.G;
            sArr5[i10] = this.f35998d.addMatrix(sArr5[i10], sArrMultiplyMatrix2);
            short[][][] sArr6 = this.G;
            sArr6[i10] = this.f35998d.to_UT(sArr6[i10]);
        }
    }

    public final void f() {
        this.f36008n = this.f35998d.addMatrix(this.f35998d.multiplyMatrix(this.f36005k, this.f36007m), this.f36006l);
    }

    public final void g() {
        byte[] bArr = new byte[this.f35997c.c()];
        this.f36002h = bArr;
        this.f35995a.nextBytes(bArr);
        RainbowDRBG rainbowDRBG = new RainbowDRBG(this.f36002h, this.f35997c.a());
        l(rainbowDRBG);
        int i10 = this.f36000f;
        int i11 = this.f35999e;
        this.f36009o = h.generate_random(rainbowDRBG, i10, i11, i11, true);
        int i12 = this.f36000f;
        this.f36010p = h.generate_random(rainbowDRBG, i12, this.f35999e, i12, false);
        int i13 = this.f36001g;
        int i14 = this.f35999e;
        this.f36011q = h.generate_random(rainbowDRBG, i13, i14, i14, true);
        this.f36012r = h.generate_random(rainbowDRBG, this.f36001g, this.f35999e, this.f36000f, false);
        int i15 = this.f36001g;
        this.f36013s = h.generate_random(rainbowDRBG, i15, this.f35999e, i15, false);
        int i16 = this.f36001g;
        int i17 = this.f36000f;
        this.f36014t = h.generate_random(rainbowDRBG, i16, i17, i17, true);
        int i18 = this.f36001g;
        this.f36015u = h.generate_random(rainbowDRBG, i18, this.f36000f, i18, false);
        b();
        f();
        this.f36016v = this.f35998d.obfuscate_l1_polys(this.f36004j, this.f35992B, this.f36016v);
        this.f36017w = this.f35998d.obfuscate_l1_polys(this.f36004j, this.C, this.f36017w);
        this.f36018x = this.f35998d.obfuscate_l1_polys(this.f36004j, this.f35993D, this.f36018x);
        this.f36019y = this.f35998d.obfuscate_l1_polys(this.f36004j, this.f35994E, this.f36019y);
        this.f36020z = this.f35998d.obfuscate_l1_polys(this.f36004j, this.F, this.f36020z);
        this.A = this.f35998d.obfuscate_l1_polys(this.f36004j, this.G, this.A);
    }

    public org.bouncycastle.crypto.a genKeyPairCircumzenithal() {
        h();
        g gVar = new g(this.f35997c, this.f36003i, this.f36018x, this.f36019y, this.f36020z, this.A, this.G);
        return new org.bouncycastle.crypto.a((eg.b) gVar, (eg.b) new f(this.f35997c, this.f36002h, this.f36004j, this.f36005k, this.f36007m, this.f36008n, this.f36009o, this.f36010p, this.f36011q, this.f36012r, this.f36013s, this.f36014t, this.f36015u, gVar.getEncoded()));
    }

    public org.bouncycastle.crypto.a genKeyPairClassical() {
        g();
        g gVar = new g(this.f35997c, this.f36016v, this.f36017w, this.f36018x, this.f36019y, this.f36020z, this.A, this.f35992B, this.C, this.f35993D, this.f35994E, this.F, this.G);
        return new org.bouncycastle.crypto.a((eg.b) gVar, (eg.b) new f(this.f35997c, this.f36002h, this.f36004j, this.f36005k, this.f36007m, this.f36008n, this.f36009o, this.f36010p, this.f36011q, this.f36012r, this.f36013s, this.f36014t, this.f36015u, gVar.getEncoded()));
    }

    public org.bouncycastle.crypto.a genKeyPairCompressed() {
        h();
        g gVar = new g(this.f35997c, this.f36003i, this.f36018x, this.f36019y, this.f36020z, this.A, this.G);
        return new org.bouncycastle.crypto.a((eg.b) gVar, (eg.b) new f(this.f35997c, this.f36003i, this.f36002h, gVar.getEncoded()));
    }

    public final void h() {
        byte[] bArr = new byte[this.f35997c.c()];
        this.f36002h = bArr;
        this.f35995a.nextBytes(bArr);
        byte[] bArr2 = new byte[this.f35997c.b()];
        this.f36003i = bArr2;
        this.f35995a.nextBytes(bArr2);
        i();
        c();
        this.f36018x = this.f35998d.obfuscate_l1_polys(this.f36004j, this.f35993D, this.f36018x);
        this.f36019y = this.f35998d.obfuscate_l1_polys(this.f36004j, this.f35994E, this.f36019y);
        this.f36020z = this.f35998d.obfuscate_l1_polys(this.f36004j, this.F, this.f36020z);
        this.A = this.f35998d.obfuscate_l1_polys(this.f36004j, this.G, this.A);
    }

    public final void i() {
        RainbowDRBG rainbowDRBG = new RainbowDRBG(this.f36002h, this.f35997c.a());
        RainbowDRBG rainbowDRBG2 = new RainbowDRBG(this.f36003i, this.f35997c.a());
        l(rainbowDRBG);
        f();
        k(rainbowDRBG2);
        this.f36016v = this.f35998d.obfuscate_l1_polys(this.f36004j, this.f35992B, this.f36016v);
        this.f36017w = this.f35998d.obfuscate_l1_polys(this.f36004j, this.C, this.f36017w);
        a();
    }

    public f j() {
        this.f36002h = org.bouncycastle.util.a.clone(this.f36002h);
        this.f36003i = org.bouncycastle.util.a.clone(this.f36003i);
        i();
        return new f(this.f35997c, this.f36002h, this.f36004j, this.f36005k, this.f36007m, this.f36008n, this.f36009o, this.f36010p, this.f36011q, this.f36012r, this.f36013s, this.f36014t, this.f36015u, null);
    }

    public final void k(SecureRandom secureRandom) {
        int i10 = this.f36000f;
        int i11 = this.f35999e;
        this.f36016v = h.generate_random(secureRandom, i10, i11, i11, true);
        int i12 = this.f36000f;
        this.f36017w = h.generate_random(secureRandom, i12, this.f35999e, i12, false);
        int i13 = this.f36001g;
        int i14 = this.f35999e;
        this.f35992B = h.generate_random(secureRandom, i13, i14, i14, true);
        this.C = h.generate_random(secureRandom, this.f36001g, this.f35999e, this.f36000f, false);
        int i15 = this.f36001g;
        this.f35993D = h.generate_random(secureRandom, i15, this.f35999e, i15, false);
        int i16 = this.f36001g;
        int i17 = this.f36000f;
        this.f35994E = h.generate_random(secureRandom, i16, i17, i17, true);
        int i18 = this.f36001g;
        this.F = h.generate_random(secureRandom, i18, this.f36000f, i18, false);
    }

    public final void l(SecureRandom secureRandom) {
        this.f36004j = h.generate_random_2d(secureRandom, this.f36000f, this.f36001g);
        this.f36005k = h.generate_random_2d(secureRandom, this.f35999e, this.f36000f);
        this.f36006l = h.generate_random_2d(secureRandom, this.f35999e, this.f36001g);
        this.f36007m = h.generate_random_2d(secureRandom, this.f36000f, this.f36001g);
    }

    public c(e eVar, byte[] bArr, byte[] bArr2) {
        this.f35998d = new a();
        this.f35997c = eVar;
        this.f35995a = null;
        this.f35996b = eVar.i();
        this.f36003i = bArr;
        this.f36002h = bArr2;
        this.f35999e = this.f35997c.h();
        this.f36000f = this.f35997c.f();
        this.f36001g = this.f35997c.g();
    }
}
