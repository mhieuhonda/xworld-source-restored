package jh;

import java.security.SecureRandom;
import org.bouncycastle.crypto.digests.j;
import org.bouncycastle.crypto.digests.m;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f29704a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f29705b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f29706c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f29707d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f29708e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f29709f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final f f29710g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f29711h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f29712i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f29713j;

    public a(int i10, int i11, int i12, int i13, int i14, int i15) {
        this.f29704a = i10;
        this.f29705b = i11;
        this.f29707d = i12;
        this.f29708e = i14;
        this.f29709f = i15;
        this.f29706c = i11 / 2;
        this.f29711h = i13 / 8;
        this.f29712i = (i10 + 7) >>> 3;
        this.f29713j = ((i10 * 2) + 7) >>> 3;
        this.f29710g = new f(i10);
    }

    public static int p(int i10, double d10, double d11, int i11) {
        return Math.max(i11, (int) Math.floor((d10 * ((double) i10)) + d11));
    }

    public final void a(byte[] bArr, byte[] bArr2, int i10, int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        h(iArr3, bArr, bArr5);
        int i11 = bArr5[0] & 255;
        int i12 = ((i11 - i10) >> 31) + 1;
        int i13 = ((i11 - (i10 - this.f29709f)) >> 31) + 1;
        byte b10 = (byte) i12;
        bArr2[0] = (byte) (bArr2[0] ^ b10);
        bArr3[0] = b10;
        bArr4[0] = (byte) i13;
        int i14 = 1;
        while (true) {
            int i15 = this.f29704a;
            if (i14 >= i15) {
                break;
            }
            int i16 = bArr5[i14] & 255;
            int i17 = ((i16 - i10) >> 31) + 1;
            int i18 = ((i16 - (i10 - this.f29709f)) >> 31) + 1;
            int i19 = i15 - i14;
            byte b11 = (byte) i17;
            bArr2[i19] = (byte) (bArr2[i19] ^ b11);
            bArr3[i14] = b11;
            bArr4[i14] = (byte) i18;
            i14++;
        }
        h(iArr4, bArr, bArr5);
        int i20 = bArr5[0] & 255;
        int i21 = ((i20 - i10) >> 31) + 1;
        int i22 = ((i20 - (i10 - this.f29709f)) >> 31) + 1;
        int i23 = this.f29704a;
        byte b12 = (byte) i21;
        bArr2[i23] = (byte) (bArr2[i23] ^ b12);
        bArr3[i23] = b12;
        bArr4[i23] = (byte) i22;
        int i24 = 1;
        while (true) {
            int i25 = this.f29704a;
            if (i24 >= i25) {
                break;
            }
            int i26 = bArr5[i24] & 255;
            int i27 = ((i26 - i10) >> 31) + 1;
            int i28 = ((i26 - (i10 - this.f29709f)) >> 31) + 1;
            int i29 = (i25 + i25) - i24;
            byte b13 = (byte) i27;
            bArr2[i29] = (byte) (bArr2[i29] ^ b13);
            bArr3[i25 + i24] = b13;
            bArr4[i25 + i24] = (byte) i28;
            i24++;
        }
        for (int i30 = 0; i30 < this.f29704a * 2; i30++) {
            m(bArr, i30, iArr, iArr2, bArr3[i30] != 0);
        }
    }

    public final void b(byte[] bArr, byte[] bArr2, int i10, int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, byte[] bArr3) {
        int[] iArr5 = new int[this.f29704a * 2];
        h(iArr3, bArr, bArr3);
        int i11 = (((bArr3[0] & 255) - i10) >> 31) + 1;
        bArr2[0] = (byte) (bArr2[0] ^ ((byte) i11));
        iArr5[0] = i11;
        int i12 = 1;
        while (true) {
            int i13 = this.f29704a;
            if (i12 >= i13) {
                break;
            }
            int i14 = (((bArr3[i12] & 255) - i10) >> 31) + 1;
            int i15 = i13 - i12;
            bArr2[i15] = (byte) (bArr2[i15] ^ ((byte) i14));
            iArr5[i12] = i14;
            i12++;
        }
        h(iArr4, bArr, bArr3);
        int i16 = (((bArr3[0] & 255) - i10) >> 31) + 1;
        int i17 = this.f29704a;
        bArr2[i17] = (byte) (bArr2[i17] ^ ((byte) i16));
        iArr5[i17] = i16;
        int i18 = 1;
        while (true) {
            int i19 = this.f29704a;
            if (i18 >= i19) {
                break;
            }
            int i20 = (((bArr3[i18] & 255) - i10) >> 31) + 1;
            int i21 = (i19 + i19) - i18;
            bArr2[i21] = (byte) (bArr2[i21] ^ ((byte) i20));
            iArr5[i19 + i18] = i20;
            i18++;
        }
        for (int i22 = 0; i22 < this.f29704a * 2; i22++) {
            m(bArr, i22, iArr, iArr2, iArr5[i22] == 1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v2 */
    public final void c(byte[] bArr, byte[] bArr2, byte[] bArr3, int i10, int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4) {
        int[] iArr5 = new int[this.f29704a * 2];
        int i11 = 0;
        while (true) {
            if (i11 >= this.f29704a) {
                break;
            }
            if (bArr3[i11] == 1) {
                ?? r42 = g(iArr3, bArr, i11) < i10 ? 0 : 1;
                q(bArr2, i11, r42);
                iArr5[i11] = r42;
            }
            i11++;
        }
        int i12 = 0;
        while (true) {
            int i13 = this.f29704a;
            if (i12 >= i13) {
                break;
            }
            if (bArr3[i13 + i12] == 1) {
                ?? r22 = g(iArr4, bArr, i12) >= i10 ? 1 : 0;
                q(bArr2, this.f29704a + i12, r22);
                iArr5[this.f29704a + i12] = r22;
            }
            i12++;
        }
        int i14 = 0;
        while (i14 < this.f29704a * 2) {
            int[] iArr6 = iArr;
            int[] iArr7 = iArr2;
            byte[] bArr4 = bArr;
            m(bArr4, i14, iArr6, iArr7, iArr5[i14] == 1);
            i14++;
            bArr = bArr4;
            iArr2 = iArr7;
            iArr = iArr6;
        }
    }

    public final byte[] d(byte[] bArr, int[] iArr, int[] iArr2) {
        byte[] bArr2 = new byte[this.f29704a * 2];
        int[] iArrL = l(iArr);
        int[] iArrL2 = l(iArr2);
        int i10 = this.f29704a;
        byte[] bArr3 = new byte[i10 * 2];
        byte[] bArr4 = new byte[i10];
        byte[] bArr5 = new byte[i10 * 2];
        a aVar = this;
        aVar.a(bArr, bArr2, o(g.c(bArr), this.f29704a), iArr, iArr2, iArrL, iArrL2, bArr3, bArr5, bArr4);
        int i11 = 1;
        aVar.c(bArr, bArr2, bArr3, ((aVar.f29706c + 1) / 2) + 1, iArr, iArr2, iArrL, iArrL2);
        aVar.c(bArr, bArr2, bArr5, ((aVar.f29706c + 1) / 2) + 1, iArr, iArr2, iArrL, iArrL2);
        while (i11 < aVar.f29708e) {
            org.bouncycastle.util.a.fill(bArr3, (byte) 0);
            aVar.b(bArr, bArr2, o(g.c(bArr), aVar.f29704a), iArr, iArr2, iArrL, iArrL2, bArr4);
            i11++;
            aVar = this;
        }
        if (g.c(bArr) == 0) {
            return bArr2;
        }
        return null;
    }

    public void decaps(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, byte[] bArr6) {
        int i10 = this.f29706c;
        int[] iArr = new int[i10];
        int[] iArr2 = new int[i10];
        f(iArr, bArr2);
        f(iArr2, bArr3);
        byte[] bArrD = d(e(bArr5, bArr2), iArr, iArr2);
        byte[] bArr7 = new byte[this.f29712i * 2];
        g.a(bArr7, bArrD, 0, this.f29704a * 2);
        int i11 = this.f29712i;
        byte[] bArr8 = new byte[i11];
        byte[] bArr9 = new byte[i11];
        n(bArr7, bArr8, bArr9);
        byte[] bArr10 = new byte[this.f29711h];
        k(bArr8, bArr9, bArr10);
        org.bouncycastle.util.c.xorTo(this.f29711h, bArr6, bArr10);
        byte[] bArrI = i(bArr10);
        int i12 = this.f29713j;
        if (org.bouncycastle.util.a.areEqual(bArr7, 0, i12, bArrI, 0, i12)) {
            j(bArr10, bArr5, bArr6, bArr);
        } else {
            j(bArr4, bArr5, bArr6, bArr);
        }
    }

    public final byte[] e(byte[] bArr, byte[] bArr2) {
        long[] jArrD = this.f29710g.d();
        long[] jArrD2 = this.f29710g.d();
        this.f29710g.f(bArr, jArrD);
        this.f29710g.f(bArr2, jArrD2);
        this.f29710g.p(jArrD, jArrD2, jArrD);
        return this.f29710g.g(jArrD);
    }

    public void encaps(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, SecureRandom secureRandom) {
        byte[] bArr5 = new byte[this.f29711h];
        secureRandom.nextBytes(bArr5);
        byte[] bArrI = i(bArr5);
        int i10 = this.f29712i;
        byte[] bArr6 = new byte[i10];
        byte[] bArr7 = new byte[i10];
        n(bArrI, bArr6, bArr7);
        long[] jArrD = this.f29710g.d();
        long[] jArrD2 = this.f29710g.d();
        this.f29710g.f(bArr6, jArrD);
        this.f29710g.f(bArr7, jArrD2);
        long[] jArrD3 = this.f29710g.d();
        this.f29710g.f(bArr4, jArrD3);
        this.f29710g.p(jArrD3, jArrD2, jArrD3);
        this.f29710g.a(jArrD3, jArrD, jArrD3);
        this.f29710g.h(jArrD3, bArr);
        k(bArr6, bArr7, bArr2);
        org.bouncycastle.util.c.xorTo(this.f29711h, bArr5, bArr2);
        j(bArr5, bArr, bArr2, bArr3);
    }

    public final void f(int[] iArr, byte[] bArr) {
        int i10;
        int i11 = 0;
        for (int i12 = 0; i12 < this.f29712i; i12++) {
            for (int i13 = 0; i13 < 8 && (i10 = (i12 * 8) + i13) != this.f29704a; i13++) {
                int i14 = (bArr[i12] >> i13) & 1;
                int i15 = -i14;
                iArr[i11] = (i10 & i15) | ((~i15) & iArr[i11]);
                i11 = (i11 + i14) % this.f29706c;
            }
        }
    }

    public final int g(int[] iArr, byte[] bArr, int i10) {
        int i11 = this.f29706c - 4;
        int i12 = 0;
        int i13 = 0;
        while (i12 <= i11) {
            int i14 = iArr[i12] + i10;
            int i15 = this.f29704a;
            int i16 = i14 - i15;
            int i17 = (iArr[i12 + 1] + i10) - i15;
            int i18 = (iArr[i12 + 2] + i10) - i15;
            int i19 = (iArr[i12 + 3] + i10) - i15;
            i13 = i13 + (bArr[i16 + ((i16 >> 31) & i15)] & 255) + (bArr[i17 + ((i17 >> 31) & i15)] & 255) + (bArr[i18 + ((i18 >> 31) & i15)] & 255) + (bArr[i19 + (i15 & (i19 >> 31))] & 255);
            i12 += 4;
        }
        while (i12 < this.f29706c) {
            int i20 = iArr[i12] + i10;
            int i21 = this.f29704a;
            int i22 = i20 - i21;
            i13 += bArr[i22 + (i21 & (i22 >> 31))] & 255;
            i12++;
        }
        return i13;
    }

    public void genKeyPair(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, SecureRandom secureRandom) {
        byte[] bArr5 = new byte[64];
        secureRandom.nextBytes(bArr5);
        m mVar = new m(256);
        mVar.update(bArr5, 0, this.f29711h);
        g.b(bArr, this.f29704a, this.f29706c, mVar);
        g.b(bArr2, this.f29704a, this.f29706c, mVar);
        long[] jArrD = this.f29710g.d();
        long[] jArrD2 = this.f29710g.d();
        this.f29710g.f(bArr, jArrD);
        this.f29710g.f(bArr2, jArrD2);
        long[] jArrD3 = this.f29710g.d();
        this.f29710g.o(jArrD, jArrD3);
        this.f29710g.p(jArrD3, jArrD2, jArrD3);
        this.f29710g.h(jArrD3, bArr4);
        System.arraycopy(bArr5, this.f29711h, bArr3, 0, bArr3.length);
    }

    public int getSessionKeySize() {
        return this.f29711h;
    }

    public final void h(int[] iArr, byte[] bArr, byte[] bArr2) {
        int i10 = iArr[0];
        int i11 = this.f29704a - i10;
        System.arraycopy(bArr, i10, bArr2, 0, i11);
        System.arraycopy(bArr, 0, bArr2, i11, i10);
        for (int i12 = 1; i12 < this.f29706c; i12++) {
            int i13 = iArr[i12];
            int i14 = this.f29704a - i13;
            int i15 = i14 - 4;
            int i16 = 0;
            while (i16 <= i15) {
                int i17 = i13 + i16;
                bArr2[i16] = (byte) (bArr2[i16] + (bArr[i17] & 255));
                int i18 = i16 + 1;
                bArr2[i18] = (byte) (bArr2[i18] + (bArr[i17 + 1] & 255));
                int i19 = i16 + 2;
                bArr2[i19] = (byte) (bArr2[i19] + (bArr[i17 + 2] & 255));
                int i20 = i16 + 3;
                bArr2[i20] = (byte) (bArr2[i20] + (bArr[i17 + 3] & 255));
                i16 += 4;
            }
            while (i16 < i14) {
                bArr2[i16] = (byte) (bArr2[i16] + (bArr[i13 + i16] & 255));
                i16++;
            }
            int i21 = this.f29704a - 4;
            int i22 = i14;
            while (i22 <= i21) {
                bArr2[i22] = (byte) (bArr2[i22] + (bArr[i22 - i14] & 255));
                int i23 = i22 + 1;
                bArr2[i23] = (byte) (bArr2[i23] + (bArr[i23 - i14] & 255));
                int i24 = i22 + 2;
                bArr2[i24] = (byte) (bArr2[i24] + (bArr[i24 - i14] & 255));
                int i25 = i22 + 3;
                bArr2[i25] = (byte) (bArr2[i25] + (bArr[i25 - i14] & 255));
                i22 += 4;
            }
            while (i22 < this.f29704a) {
                bArr2[i22] = (byte) (bArr2[i22] + (bArr[i22 - i14] & 255));
                i22++;
            }
        }
    }

    public final byte[] i(byte[] bArr) {
        byte[] bArr2 = new byte[this.f29712i * 2];
        m mVar = new m(256);
        mVar.update(bArr, 0, bArr.length);
        g.b(bArr2, this.f29704a * 2, this.f29707d, mVar);
        return bArr2;
    }

    public final void j(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        byte[] bArr5 = new byte[48];
        j jVar = new j(lh.b.KyberPolyBytes);
        jVar.update(bArr, 0, bArr.length);
        jVar.update(bArr2, 0, bArr2.length);
        jVar.update(bArr3, 0, bArr3.length);
        jVar.doFinal(bArr5, 0);
        System.arraycopy(bArr5, 0, bArr4, 0, this.f29711h);
    }

    public final void k(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        byte[] bArr4 = new byte[48];
        j jVar = new j(lh.b.KyberPolyBytes);
        jVar.update(bArr, 0, bArr.length);
        jVar.update(bArr2, 0, bArr2.length);
        jVar.doFinal(bArr4, 0);
        System.arraycopy(bArr4, 0, bArr3, 0, this.f29711h);
    }

    public final int[] l(int[] iArr) {
        int[] iArr2 = new int[this.f29706c];
        int i10 = 0;
        if (iArr[0] != 0) {
            while (true) {
                int i11 = this.f29706c;
                if (i10 >= i11) {
                    break;
                }
                iArr2[i10] = this.f29704a - iArr[(i11 - 1) - i10];
                i10++;
            }
        } else {
            iArr2[0] = 0;
            int i12 = 1;
            while (true) {
                int i13 = this.f29706c;
                if (i12 >= i13) {
                    break;
                }
                iArr2[i12] = this.f29704a - iArr[i13 - i12];
                i12++;
            }
        }
        return iArr2;
    }

    public final void m(byte[] bArr, int i10, int[] iArr, int[] iArr2, boolean z10) {
        int i11 = 0;
        if (i10 < this.f29704a) {
            while (i11 < this.f29706c) {
                int i12 = iArr[i11];
                if (i12 <= i10) {
                    int i13 = i10 - i12;
                    bArr[i13] = (byte) (bArr[i13] ^ (z10 ? 1 : 0));
                } else {
                    int i14 = (this.f29704a + i10) - i12;
                    bArr[i14] = (byte) (bArr[i14] ^ (z10 ? 1 : 0));
                }
                i11++;
            }
            return;
        }
        while (i11 < this.f29706c) {
            int i15 = iArr2[i11];
            int i16 = this.f29704a;
            if (i15 <= i10 - i16) {
                int i17 = (i10 - i16) - i15;
                bArr[i17] = (byte) (bArr[i17] ^ (z10 ? 1 : 0));
            } else {
                int i18 = (i16 - i15) + (i10 - i16);
                bArr[i18] = (byte) (bArr[i18] ^ (z10 ? 1 : 0));
            }
            i11++;
        }
    }

    public final void n(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        int i10 = this.f29704a & 7;
        int i11 = 0;
        System.arraycopy(bArr, 0, bArr2, 0, this.f29712i - 1);
        int i12 = this.f29712i;
        byte b10 = bArr[i12 - 1];
        byte b11 = (byte) ((-1) << i10);
        bArr2[i12 - 1] = (byte) ((~b11) & b10);
        byte b12 = (byte) (b10 & b11);
        while (true) {
            int i13 = this.f29712i;
            if (i11 >= i13) {
                return;
            }
            byte b13 = bArr[i13 + i11];
            bArr3[i11] = (byte) (((b12 & 255) >>> i10) | (b13 << (8 - i10)));
            i11++;
            b12 = b13;
        }
    }

    public final int o(int i10, int i11) {
        if (i11 == 12323) {
            return p(i10, 0.0069722d, 13.53d, 36);
        }
        if (i11 == 24659) {
            return p(i10, 0.005265d, 15.2588d, 52);
        }
        if (i11 == 40973) {
            return p(i10, 0.00402312d, 17.8785d, 69);
        }
        throw new IllegalArgumentException();
    }

    public final void q(byte[] bArr, int i10, boolean z10) {
        int i11;
        if (i10 != 0 && i10 != (i11 = this.f29704a)) {
            i10 = i10 > i11 ? ((i11 * 2) - i10) + i11 : i11 - i10;
        }
        bArr[i10] = (byte) ((z10 ? 1 : 0) ^ bArr[i10]);
    }
}
