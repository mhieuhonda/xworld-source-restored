package org.bouncycastle.pqc.crypto.hqc;

import org.bouncycastle.util.n;

/* JADX INFO: loaded from: classes7.dex */
public class d {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public int[] f35858D;
    public long F;
    public b G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f35860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f35861b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f35862c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f35863d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f35864e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f35865f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f35866g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f35867h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f35868i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f35869j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f35870k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f35871l;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f35876q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f35877r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f35878s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f35879t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f35880u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f35881v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f35882w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f35883x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f35884y;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f35872m = 40;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public byte f35873n = 3;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public byte f35874o = 4;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public byte f35875p = 5;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f35885z = 5;
    public int A = 4;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public int f35857B = 16;
    public int C = 2;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public int f35859E = 64;

    public d(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, int[] iArr) {
        this.f35860a = i10;
        this.f35863d = i13;
        this.f35864e = i15;
        this.f35865f = i16;
        this.f35866g = i17;
        this.f35867h = i18;
        this.f35861b = i11;
        this.f35862c = i12;
        int i21 = i11 * i12;
        this.f35877r = i21;
        this.f35858D = iArr;
        this.f35868i = i14;
        this.f35869j = i19;
        this.f35870k = i20;
        this.f35871l = (int) Math.ceil(i12 / 128);
        this.f35876q = l.h(i10);
        this.f35879t = i13;
        this.f35878s = l.g(i10);
        this.f35880u = l.h(i13);
        this.f35881v = l.h(i11);
        this.f35882w = l.g(i21);
        this.f35883x = l.h(i21);
        this.f35884y = l.h(i11);
        long j10 = (1 << ((int) (((long) i10) % 64))) - 1;
        this.F = j10;
        this.G = new b(this.f35878s, i10, j10);
    }

    public final void a(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, long[] jArr) {
        long[] jArr2 = new long[this.f35878s];
        l.d(jArr2, bArr3);
        int i10 = this.f35882w;
        long[] jArr3 = new long[i10];
        l.d(jArr3, bArr4);
        long[] jArr4 = new long[this.f35878s];
        System.arraycopy(jArr3, 0, jArr4, 0, i10);
        long[] jArr5 = new long[this.f35878s];
        this.G.multLongs(jArr5, jArr, jArr2);
        b.a(jArr5, jArr5, jArr4);
        int i11 = this.f35861b;
        byte[] bArr5 = new byte[i11];
        j.decode(bArr5, jArr5, i11, this.f35871l);
        k.e(bArr2, bArr5, this.f35861b, this.f35870k, this.f35864e, this.f35863d, this.f35868i);
        System.arraycopy(bArr2, 0, bArr, 0, bArr.length);
    }

    public final void b(byte[] bArr, long[] jArr, long[] jArr2, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        i iVar = new i(256);
        iVar.seedExpanderInit(bArr4, this.f35872m);
        int i10 = this.f35878s;
        long[] jArr3 = new long[i10];
        long[] jArr4 = new long[i10];
        long[] jArr5 = new long[i10];
        g(jArr4, iVar, this.f35866g);
        g(jArr5, iVar, this.f35866g);
        g(jArr3, iVar, this.f35867h);
        long[] jArr6 = new long[this.f35878s];
        this.G.multLongs(jArr6, jArr5, jArr2);
        b.a(jArr6, jArr6, jArr4);
        l.f(bArr, jArr6);
        int i11 = this.f35861b;
        byte[] bArr5 = new byte[i11];
        int i12 = this.f35882w;
        long[] jArr7 = new long[i12];
        long[] jArr8 = new long[this.f35878s];
        k.f(bArr5, bArr3, this.f35879t * 8, i11, this.f35863d, this.f35868i, this.f35858D);
        j.encode(jArr7, bArr5, this.f35861b, this.f35871l);
        System.arraycopy(jArr7, 0, jArr8, 0, i12);
        long[] jArr9 = new long[this.f35878s];
        l.d(jArr9, bArr2);
        long[] jArr10 = new long[this.f35878s];
        this.G.multLongs(jArr10, jArr5, jArr9);
        b.a(jArr10, jArr10, jArr8);
        b.a(jArr10, jArr10, jArr3);
        int i13 = this.f35877r;
        int i14 = this.f35860a;
        int i15 = this.f35882w;
        l.i(jArr, i13, jArr10, i14, i15, i15);
    }

    public final void c(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        System.arraycopy(bArr5, 0, bArr, 0, bArr.length);
        System.arraycopy(bArr5, bArr.length, bArr2, 0, bArr2.length);
        System.arraycopy(bArr5, bArr.length + bArr2.length, bArr3, 0, bArr3.length);
        System.arraycopy(bArr5, bArr.length + bArr2.length + bArr3.length, bArr4, 0, bArr4.length);
    }

    public final void d(long[] jArr, long[] jArr2, byte[] bArr, byte[] bArr2) {
        int i10 = this.f35872m;
        byte[] bArr3 = new byte[i10];
        System.arraycopy(bArr2, 0, bArr3, 0, i10);
        i iVar = new i(256);
        iVar.seedExpanderInit(bArr3, i10);
        g(jArr, iVar, this.f35865f);
        g(jArr2, iVar, this.f35865f);
        System.arraycopy(bArr2, this.f35872m, bArr, 0, bArr.length);
    }

    public void decaps(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        int i10 = this.f35878s;
        long[] jArr = new long[i10];
        byte[] bArr4 = new byte[this.f35876q + 40];
        d(new long[i10], jArr, bArr4, bArr3);
        byte[] bArr5 = new byte[this.f35876q];
        byte[] bArr6 = new byte[this.f35883x];
        byte[] bArr7 = new byte[this.f35859E];
        byte[] bArr8 = new byte[this.f35857B];
        c(bArr5, bArr6, bArr7, bArr8, bArr2);
        int i11 = this.f35863d;
        byte[] bArr9 = new byte[i11];
        a(bArr9, bArr9, bArr5, bArr6, jArr);
        byte[] bArr10 = new byte[this.f35859E];
        int i12 = this.f35879t + this.f35857B + this.f35872m;
        byte[] bArr11 = new byte[i12];
        System.arraycopy(bArr9, 0, bArr11, 0, i11);
        System.arraycopy(bArr4, 0, bArr11, this.f35879t, this.f35872m);
        System.arraycopy(bArr8, 0, bArr11, this.f35879t + this.f35872m, this.f35857B);
        i iVar = new i(256);
        iVar.SHAKE256_512_ds(bArr10, bArr11, i12, new byte[]{this.f35873n});
        long[] jArr2 = new long[this.f35878s];
        byte[] bArr12 = new byte[this.f35876q];
        e(jArr2, bArr12, bArr4);
        byte[] bArr13 = new byte[this.f35876q];
        byte[] bArr14 = new byte[this.f35883x];
        long[] jArr3 = new long[this.f35882w];
        b(bArr13, jArr3, jArr2, bArr12, bArr9, bArr10);
        l.f(bArr14, jArr3);
        byte[] bArr15 = new byte[this.f35859E];
        iVar.SHAKE256_512_ds(bArr15, bArr9, i11, new byte[]{this.f35874o});
        byte[] bArr16 = new byte[this.f35879t + this.f35876q + this.f35883x];
        byte[] bArrConcatenate = org.bouncycastle.util.a.concatenate(org.bouncycastle.util.a.concatenate(bArr9, bArr5), bArr6);
        iVar.SHAKE256_512_ds(bArr, bArrConcatenate, bArrConcatenate.length, new byte[]{this.f35875p});
        boolean zAreEqual = org.bouncycastle.util.a.areEqual(bArr5, bArr13);
        if (!org.bouncycastle.util.a.areEqual(bArr6, bArr14)) {
            zAreEqual = false;
        }
        if (!org.bouncycastle.util.a.areEqual(bArr7, bArr15)) {
            zAreEqual = false;
        }
        if (zAreEqual) {
            return;
        }
        for (int i13 = 0; i13 < h(); i13++) {
            bArr[i13] = 0;
        }
    }

    public final void e(long[] jArr, byte[] bArr, byte[] bArr2) {
        int i10 = this.f35872m;
        byte[] bArr3 = new byte[i10];
        System.arraycopy(bArr2, 0, bArr3, 0, i10);
        i iVar = new i(256);
        iVar.seedExpanderInit(bArr3, i10);
        long[] jArr2 = new long[this.f35878s];
        f(jArr2, iVar);
        System.arraycopy(jArr2, 0, jArr, 0, jArr.length);
        System.arraycopy(bArr2, 40, bArr, 0, bArr.length);
    }

    public void encaps(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, byte[] bArr6, byte[] bArr7) {
        int i10 = this.f35879t;
        byte[] bArr8 = new byte[i10];
        byte[] bArr9 = new byte[this.f35872m];
        i iVar = new i(256);
        iVar.randomGeneratorInit(bArr6, null, bArr6.length, 0);
        iVar.squeeze(bArr9, 40);
        iVar.squeeze(new byte[this.f35872m], 40);
        iVar.squeeze(bArr8, this.f35879t);
        byte[] bArr10 = new byte[this.f35859E];
        int i11 = this.f35879t + this.f35872m;
        int i12 = this.f35857B;
        int i13 = i11 + i12;
        byte[] bArr11 = new byte[i13];
        iVar.squeeze(bArr7, i12);
        System.arraycopy(bArr8, 0, bArr11, 0, i10);
        System.arraycopy(bArr5, 0, bArr11, this.f35879t, this.f35872m);
        System.arraycopy(bArr7, 0, bArr11, this.f35879t + this.f35872m, this.f35857B);
        i iVar2 = new i(256);
        iVar2.SHAKE256_512_ds(bArr10, bArr11, i13, new byte[]{this.f35873n});
        long[] jArr = new long[this.f35878s];
        byte[] bArr12 = new byte[this.f35876q];
        e(jArr, bArr12, bArr5);
        long[] jArr2 = new long[this.f35882w];
        b(bArr, jArr2, jArr, bArr12, bArr8, bArr10);
        l.f(bArr2, jArr2);
        iVar2.SHAKE256_512_ds(bArr4, bArr8, i10, new byte[]{this.f35874o});
        byte[] bArr13 = new byte[this.f35879t + this.f35876q + this.f35883x];
        byte[] bArrConcatenate = org.bouncycastle.util.a.concatenate(org.bouncycastle.util.a.concatenate(bArr8, bArr), bArr2);
        iVar2.SHAKE256_512_ds(bArr3, bArrConcatenate, bArrConcatenate.length, new byte[]{this.f35875p});
    }

    public void f(long[] jArr, i iVar) {
        int i10 = this.f35876q;
        byte[] bArr = new byte[i10];
        iVar.expandSeed(bArr, i10);
        long[] jArr2 = new long[this.f35878s];
        l.d(jArr2, bArr);
        int i11 = this.f35878s - 1;
        jArr2[i11] = jArr2[i11] & l.a(this.f35860a, 64L);
        System.arraycopy(jArr2, 0, jArr, 0, jArr.length);
    }

    public final void g(long[] jArr, i iVar, int i10) {
        int i11 = this.f35866g;
        int[] iArr = new int[i11];
        byte[] bArr = new byte[i11 * 4];
        int[] iArr2 = new int[i11];
        int[] iArr3 = new int[i11];
        long[] jArr2 = new long[i11];
        iVar.expandSeed(bArr, i10 * 4);
        n.littleEndianToInt(bArr, 0, iArr, 0, i11);
        for (int i12 = 0; i12 < i10; i12++) {
            iArr2[i12] = (int) (((long) i12) + ((((long) iArr[i12]) & 4294967295L) % ((long) (this.f35860a - i12))));
        }
        for (int i13 = i10 - 1; i13 >= 0; i13--) {
            int i14 = 0;
            for (int i15 = i13 + 1; i15 < i10; i15++) {
                if (iArr2[i15] == iArr2[i13]) {
                    i14 = 1;
                }
            }
            int i16 = -i14;
            iArr2[i13] = ((~i16) & iArr2[i13]) ^ (i16 & i13);
        }
        for (int i17 = 0; i17 < i10; i17++) {
            iArr3[i17] = iArr2[i17] >>> 6;
            jArr2[i17] = 1 << (iArr2[i17] & 63);
        }
        for (int i18 = 0; i18 < this.f35878s; i18++) {
            long j10 = 0;
            for (int i19 = 0; i19 < i10; i19++) {
                int i20 = i18 - iArr3[i19];
                j10 |= ((long) (-(((i20 | (-i20)) >>> 31) ^ 1))) & jArr2[i19];
            }
            jArr[i18] = j10 | jArr[i18];
        }
    }

    public void genKeyPair(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        int i10 = this.f35872m;
        byte[] bArr4 = new byte[i10];
        i iVar = new i(256);
        iVar.randomGeneratorInit(bArr3, null, bArr3.length, 0);
        iVar.squeeze(bArr4, 40);
        i iVar2 = new i(256);
        iVar2.seedExpanderInit(bArr4, i10);
        int i11 = this.f35878s;
        long[] jArr = new long[i11];
        long[] jArr2 = new long[i11];
        g(jArr, iVar2, this.f35865f);
        g(jArr2, iVar2, this.f35865f);
        int i12 = this.f35872m;
        byte[] bArr5 = new byte[i12];
        iVar.squeeze(bArr5, 40);
        i iVar3 = new i(256);
        iVar3.seedExpanderInit(bArr5, i12);
        long[] jArr3 = new long[this.f35878s];
        f(jArr3, iVar3);
        long[] jArr4 = new long[this.f35878s];
        this.G.multLongs(jArr4, jArr2, jArr3);
        b.a(jArr4, jArr4, jArr);
        byte[] bArr6 = new byte[this.f35876q];
        l.f(bArr6, jArr4);
        byte[] bArrConcatenate = org.bouncycastle.util.a.concatenate(bArr5, bArr6);
        byte[] bArrConcatenate2 = org.bouncycastle.util.a.concatenate(bArr4, bArrConcatenate);
        System.arraycopy(bArrConcatenate, 0, bArr, 0, bArrConcatenate.length);
        System.arraycopy(bArrConcatenate2, 0, bArr2, 0, bArrConcatenate2.length);
    }

    public int h() {
        return this.f35859E;
    }
}
