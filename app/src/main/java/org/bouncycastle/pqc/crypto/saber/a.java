package org.bouncycastle.pqc.crypto.saber;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f36053a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f36054b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f36055c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f36056d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f36057e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b f36058f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final h f36059g;

    public a(b bVar) {
        this.f36058f = bVar;
        this.f36057e = bVar.getSABER_L();
        int saber_n = bVar.getSABER_N();
        this.f36056d = saber_n;
        this.f36053a = saber_n << 1;
        this.f36054b = saber_n >> 2;
        this.f36055c = (r0 * 2) - 1;
        this.f36059g = bVar.getUtils();
    }

    public void GenMatrix(short[][][] sArr, byte[] bArr) {
        int saber_polyvecbytes = this.f36057e * this.f36058f.getSABER_POLYVECBYTES();
        byte[] bArr2 = new byte[saber_polyvecbytes];
        b bVar = this.f36058f;
        bVar.symmetric.c(bArr2, bArr, bVar.getSABER_SEEDBYTES(), saber_polyvecbytes);
        for (int i10 = 0; i10 < this.f36057e; i10++) {
            this.f36059g.BS2POLVECq(bArr2, this.f36058f.getSABER_POLYVECBYTES() * i10, sArr[i10]);
        }
    }

    public void GenSecret(short[][] sArr, byte[] bArr) {
        int saber_polycoinbytes = this.f36057e * this.f36058f.getSABER_POLYCOINBYTES();
        byte[] bArr2 = new byte[saber_polycoinbytes];
        b bVar = this.f36058f;
        bVar.symmetric.c(bArr2, bArr, bVar.getSABER_NOISE_SEEDBYTES(), saber_polycoinbytes);
        for (int i10 = 0; i10 < this.f36057e; i10++) {
            b bVar2 = this.f36058f;
            if (bVar2.usingEffectiveMasking) {
                for (int i11 = 0; i11 < this.f36056d / 4; i11++) {
                    int i12 = i11 * 4;
                    sArr[i10][i12] = (short) (((bArr2[(this.f36058f.getSABER_POLYCOINBYTES() * i10) + i11] & 3) ^ 2) - 2);
                    sArr[i10][i12 + 1] = (short) ((((bArr2[(this.f36058f.getSABER_POLYCOINBYTES() * i10) + i11] >>> 2) & 3) ^ 2) - 2);
                    sArr[i10][i12 + 2] = (short) ((((bArr2[(this.f36058f.getSABER_POLYCOINBYTES() * i10) + i11] >>> 4) & 3) ^ 2) - 2);
                    sArr[i10][i12 + 3] = (short) ((((bArr2[(this.f36058f.getSABER_POLYCOINBYTES() * i10) + i11] >>> 6) & 3) ^ 2) - 2);
                }
            } else {
                b(sArr[i10], bArr2, bVar2.getSABER_POLYCOINBYTES() * i10);
            }
        }
    }

    public void InnerProd(short[][] sArr, short[][] sArr2, short[] sArr3) {
        for (int i10 = 0; i10 < this.f36057e; i10++) {
            e(sArr[i10], sArr2[i10], sArr3);
        }
    }

    public void MatrixVectorMul(short[][][] sArr, short[][] sArr2, short[][] sArr3, int i10) {
        for (int i11 = 0; i11 < this.f36057e; i11++) {
            for (int i12 = 0; i12 < this.f36057e; i12++) {
                if (i10 == 1) {
                    e(sArr[i12][i11], sArr2[i12], sArr3[i11]);
                } else {
                    e(sArr[i11][i12], sArr2[i12], sArr3[i11]);
                }
            }
        }
    }

    public final short a(int i10, int i11) {
        return (short) (i10 * i11);
    }

    public final void b(short[] sArr, byte[] bArr, int i10) {
        int i11 = 4;
        int[] iArr = new int[4];
        char c10 = 2;
        if (this.f36058f.getSABER_MU() == 6) {
            for (int i12 = 0; i12 < this.f36056d / 4; i12++) {
                int iD = (int) d(bArr, i10 + (i12 * 3), 3);
                int i13 = 0;
                for (int i14 = 0; i14 < 3; i14++) {
                    i13 += (iD >> i14) & 2396745;
                }
                iArr[0] = i13 & 7;
                iArr[1] = (i13 >>> 6) & 7;
                iArr[2] = (i13 >>> 12) & 7;
                iArr[3] = (i13 >>> 18) & 7;
                int i15 = i12 * 4;
                sArr[i15] = (short) (iArr[0] - ((i13 >>> 3) & 7));
                sArr[i15 + 1] = (short) (iArr[1] - ((i13 >>> 9) & 7));
                sArr[i15 + 2] = (short) (iArr[2] - ((i13 >>> 15) & 7));
                sArr[i15 + 3] = (short) (iArr[3] - (i13 >>> 21));
            }
            return;
        }
        if (this.f36058f.getSABER_MU() == 8) {
            for (int i16 = 0; i16 < this.f36056d / 4; i16++) {
                int i17 = i16 * 4;
                int iD2 = (int) d(bArr, i10 + i17, 4);
                int i18 = 0;
                for (int i19 = 0; i19 < 4; i19++) {
                    i18 += (iD2 >>> i19) & 286331153;
                }
                iArr[0] = i18 & 15;
                iArr[1] = (i18 >>> 8) & 15;
                iArr[2] = (i18 >>> 16) & 15;
                iArr[3] = (i18 >>> 24) & 15;
                sArr[i17] = (short) (iArr[0] - ((i18 >>> 4) & 15));
                sArr[i17 + 1] = (short) (iArr[1] - ((i18 >>> 12) & 15));
                sArr[i17 + 2] = (short) (iArr[2] - ((i18 >>> 20) & 15));
                sArr[i17 + 3] = (short) (iArr[3] - (i18 >>> 28));
            }
            return;
        }
        char c11 = '\n';
        if (this.f36058f.getSABER_MU() == 10) {
            int i20 = 0;
            while (i20 < this.f36056d / i11) {
                long jD = d(bArr, i10 + (i20 * 5), 5);
                long j10 = 0;
                for (int i21 = 0; i21 < 5; i21++) {
                    j10 += (jD >>> i21) & 35468117025L;
                }
                int[] iArr2 = iArr;
                iArr2[0] = (int) (j10 & 31);
                char c12 = c10;
                iArr2[1] = (int) ((j10 >>> c11) & 31);
                int i22 = i20;
                iArr2[c12] = (int) ((j10 >>> 20) & 31);
                iArr2[3] = (int) ((j10 >>> 30) & 31);
                int i23 = i22 * 4;
                sArr[i23] = (short) (iArr2[0] - ((int) ((j10 >>> 5) & 31)));
                sArr[i23 + 1] = (short) (iArr2[1] - ((int) ((j10 >>> 15) & 31)));
                sArr[i23 + 2] = (short) (iArr2[c12] - ((int) ((j10 >>> 25) & 31)));
                sArr[i23 + 3] = (short) (iArr2[3] - ((int) (j10 >>> 35)));
                i20 = i22 + 1;
                iArr = iArr2;
                c10 = c12;
                i11 = 4;
                c11 = '\n';
            }
        }
    }

    public final void c(int[] iArr, int[] iArr2, int[] iArr3) {
        int i10 = 31;
        int[] iArr4 = new int[31];
        int[] iArr5 = new int[31];
        int[] iArr6 = new int[31];
        int[] iArr7 = new int[63];
        int i11 = 0;
        while (true) {
            if (i11 >= 16) {
                break;
            }
            int i12 = iArr[i11];
            int i13 = iArr[i11 + 16];
            int i14 = iArr[i11 + 32];
            int i15 = iArr[i11 + 48];
            int i16 = 0;
            for (int i17 = 16; i16 < i17; i17 = 16) {
                int i18 = iArr2[i16];
                int i19 = iArr2[i16 + 16];
                int i20 = i11 + i16;
                iArr3[i20] = iArr3[i20] + a(i12, i18);
                int i21 = i20 + 32;
                iArr3[i21] = iArr3[i21] + a(i13, i19);
                int[] iArr8 = iArr4;
                iArr8[i20] = (int) (((long) iArr4[i20]) + (((long) (i12 + i13)) * ((long) (i18 + i19))));
                int i22 = iArr2[i16 + 32];
                int i23 = iArr2[i16 + 48];
                int i24 = i20 + 64;
                iArr3[i24] = iArr3[i24] + a(i22, i14);
                int i25 = i20 + 96;
                iArr3[i25] = iArr3[i25] + a(i23, i15);
                iArr6[i20] = iArr6[i20] + a(i14 + i15, i22 + i23);
                int i26 = i18 + i22;
                int i27 = i12 + i14;
                iArr7[i20] = iArr7[i20] + a(i26, i27);
                int i28 = i19 + i23;
                int i29 = i13 + i15;
                iArr7[i21] = iArr7[i21] + a(i28, i29);
                iArr5[i20] = iArr5[i20] + a(i26 + i28, i27 + i29);
                i16++;
                iArr4 = iArr8;
            }
            i11++;
            i10 = 31;
        }
        int[] iArr9 = iArr4;
        int i30 = i10;
        int i31 = 0;
        while (i31 < i30) {
            int i32 = i31 + 32;
            iArr5[i31] = (iArr5[i31] - iArr7[i31]) - iArr7[i32];
            iArr9[i31] = (iArr9[i31] - iArr3[i31]) - iArr3[i32];
            iArr6[i31] = (iArr6[i31] - iArr3[i31 + 64]) - iArr3[i31 + 96];
            i31++;
            i30 = 31;
        }
        for (int i33 = 0; i33 < i30; i33++) {
            int i34 = i33 + 16;
            iArr7[i34] = iArr7[i34] + iArr5[i33];
            iArr3[i34] = iArr3[i34] + iArr9[i33];
            int i35 = i33 + 80;
            iArr3[i35] = iArr3[i35] + iArr6[i33];
        }
        for (int i36 = 0; i36 < 63; i36++) {
            iArr7[i36] = (iArr7[i36] - iArr3[i36]) - iArr3[i36 + 64];
        }
        for (int i37 = 0; i37 < 63; i37++) {
            int i38 = i37 + 32;
            iArr3[i38] = iArr3[i38] + iArr7[i37];
        }
    }

    public final long d(byte[] bArr, int i10, int i11) {
        long j10 = bArr[i10] & 255;
        for (int i12 = 1; i12 < i11; i12++) {
            j10 |= ((long) (bArr[i10 + i12] & 255)) << (i12 * 8);
        }
        return j10;
    }

    public final void e(short[] sArr, short[] sArr2, short[] sArr3) {
        short[] sArr4 = new short[this.f36056d * 2];
        f(sArr, sArr2, sArr4);
        int i10 = this.f36056d;
        while (true) {
            int i11 = this.f36056d;
            if (i10 >= i11 * 2) {
                return;
            }
            int i12 = i10 - i11;
            sArr3[i12] = (short) (sArr3[i12] + (sArr4[i10 - i11] - sArr4[i10]));
            i10++;
        }
    }

    public final void f(short[] sArr, short[] sArr2, short[] sArr3) {
        int i10 = this.f36054b;
        int[] iArr = new int[i10];
        int[] iArr2 = new int[i10];
        int[] iArr3 = new int[i10];
        int[] iArr4 = new int[i10];
        int[] iArr5 = new int[i10];
        int[] iArr6 = new int[i10];
        int[] iArr7 = new int[i10];
        int[] iArr8 = new int[i10];
        int[] iArr9 = new int[i10];
        int[] iArr10 = new int[i10];
        int[] iArr11 = new int[i10];
        int[] iArr12 = new int[i10];
        int[] iArr13 = new int[i10];
        int[] iArr14 = new int[i10];
        int i11 = this.f36055c;
        int[] iArr15 = new int[i11];
        int[] iArr16 = new int[i11];
        int[] iArr17 = new int[i11];
        int[] iArr18 = new int[i11];
        int[] iArr19 = new int[i11];
        int[] iArr20 = new int[i11];
        int[] iArr21 = new int[i11];
        int i12 = 0;
        while (true) {
            int i13 = this.f36054b;
            if (i12 >= i13) {
                break;
            }
            short s10 = sArr[i12];
            short s11 = sArr[i12 + i13];
            short s12 = sArr[i12 + (i13 * 2)];
            short s13 = sArr[(i13 * 3) + i12];
            short s14 = (short) (s10 + s12);
            short s15 = (short) (s11 + s13);
            iArr3[i12] = (short) (s14 + s15);
            iArr4[i12] = (short) (s14 - s15);
            short s16 = (short) (((s10 << 2) + s12) << 1);
            short s17 = (short) ((s11 << 2) + s13);
            iArr5[i12] = (short) (s16 + s17);
            iArr6[i12] = (short) (s16 - s17);
            iArr2[i12] = (short) ((s13 << 3) + (s12 << 2) + (s11 << 1) + s10);
            iArr7[i12] = s10;
            iArr[i12] = s13;
            i12++;
        }
        int i14 = 0;
        while (true) {
            int i15 = this.f36054b;
            if (i14 >= i15) {
                break;
            }
            short s18 = sArr2[i14];
            short s19 = sArr2[i14 + i15];
            short s20 = sArr2[i14 + (i15 * 2)];
            short s21 = sArr2[(i15 * 3) + i14];
            int i16 = s18 + s20;
            int i17 = s19 + s21;
            iArr10[i14] = i16 + i17;
            iArr11[i14] = i16 - i17;
            int i18 = ((s18 << 2) + s20) << 1;
            int i19 = (s19 << 2) + s21;
            iArr12[i14] = i18 + i19;
            iArr13[i14] = i18 - i19;
            iArr9[i14] = (s21 << 3) + (s20 << 2) + (s19 << 1) + s18;
            iArr14[i14] = s18;
            iArr8[i14] = s21;
            i14++;
        }
        c(iArr, iArr8, iArr15);
        c(iArr2, iArr9, iArr16);
        c(iArr3, iArr10, iArr17);
        c(iArr4, iArr11, iArr18);
        c(iArr5, iArr12, iArr19);
        c(iArr6, iArr13, iArr20);
        c(iArr7, iArr14, iArr21);
        for (int i20 = 0; i20 < this.f36055c; i20++) {
            int i21 = iArr15[i20];
            int i22 = iArr16[i20];
            int i23 = iArr17[i20];
            int i24 = iArr18[i20];
            int i25 = iArr19[i20];
            int i26 = iArr20[i20];
            int i27 = iArr21[i20];
            int i28 = i26 - i25;
            int i29 = ((i24 & 65535) - (i23 & 65535)) >>> 1;
            int i30 = i23 + i29;
            int i31 = ((i22 + i25) - (i30 << 6)) - i30;
            int i32 = (i30 - i27) - i21;
            int i33 = i31 + (i32 * 45);
            int i34 = (((((((i25 - i21) - (i27 << 6)) << 1) + i28) & 65535) - (i32 << 3)) * 43691) >> 3;
            int i35 = i28 + i33;
            int i36 = (((i33 & 65535) + ((i29 & 65535) << 4)) * 36409) >> 1;
            int i37 = -(i29 + i36);
            int i38 = ((((i36 & 65535) * 30) - (i35 & 65535)) * 61167) >> 2;
            int i39 = i32 - i34;
            int i40 = i36 - i38;
            sArr3[i20] = (short) (sArr3[i20] + (i27 & 65535));
            int i41 = i20 + 64;
            sArr3[i41] = (short) (sArr3[i41] + (i38 & 65535));
            int i42 = i20 + 128;
            sArr3[i42] = (short) (sArr3[i42] + (i34 & 65535));
            int i43 = i20 + 192;
            sArr3[i43] = (short) (sArr3[i43] + (i37 & 65535));
            int i44 = i20 + 256;
            sArr3[i44] = (short) (sArr3[i44] + (i39 & 65535));
            int i45 = i20 + kh.a.DilithiumPolyT1PackedBytes;
            sArr3[i45] = (short) (sArr3[i45] + (i40 & 65535));
            int i46 = i20 + lh.b.KyberPolyBytes;
            sArr3[i46] = (short) (sArr3[i46] + (i21 & 65535));
        }
    }
}
