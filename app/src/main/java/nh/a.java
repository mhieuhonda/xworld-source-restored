package nh;

import java.security.SecureRandom;
import kotlin.u;
import org.bouncycastle.crypto.c0;
import org.bouncycastle.util.n;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f33922a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f33923b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f33924c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f33925d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f33926e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f33927f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f33928g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final short[] f33929h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f33930i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f33931j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f33932k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f33933l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f33934m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f33935n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f33936o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f33937p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f33938q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f33939r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f33940s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f33941t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final c0 f33942u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final c f33943v;

    public a(int i10, int i11, int i12, short[] sArr, c0 c0Var, c cVar) {
        this.f33924c = i10;
        this.f33922a = i11;
        this.f33923b = 1 << i11;
        this.f33925d = i12;
        int i13 = i12 * 64;
        this.f33930i = i13;
        this.f33931j = i13;
        this.f33932k = i13;
        this.f33933l = i13;
        this.f33934m = i13;
        this.f33935n = i13;
        this.f33936o = i13 / 8;
        this.f33937p = i13 / 8;
        int i14 = i13 / 8;
        this.f33938q = i14;
        this.f33939r = i13 / 8;
        int i15 = i13 / 8;
        this.f33940s = i15;
        this.f33941t = i13 / 8;
        int i16 = ((i11 * i10) * 8) / 8;
        this.f33928g = ((i11 * 64) / 8) + i16;
        int i17 = i16 + 16;
        this.f33927f = i17;
        this.f33926e = i14 + i17 + (i10 * 16) + i15;
        this.f33929h = sArr;
        this.f33942u = c0Var;
        this.f33943v = cVar;
    }

    public final byte[] a(byte[] bArr, byte[] bArr2, short s10) {
        byte[] bArr3 = new byte[bArr.length];
        for (int i10 = 0; i10 < bArr.length; i10++) {
            bArr3[i10] = (byte) (((~s10) & bArr[i10] & 255) | (bArr2[i10] & s10 & 255));
        }
        return bArr3;
    }

    public final short b(short[] sArr, short[] sArr2, short[] sArr3, short[] sArr4) {
        short s10 = 0;
        for (short s11 = 0; s11 < sArr.length; s11 = (short) (s11 + 1)) {
            s10 = (short) (s10 | (sArr[s11] ^ sArr3[s11]));
        }
        for (short s12 = 0; s12 < sArr2.length; s12 = (short) (s12 + 1)) {
            s10 = (short) ((sArr2[s12] ^ sArr4[s12]) | s10);
        }
        return s10 == 0 ? (short) 0 : (short) -1;
    }

    public final byte[] c(short[] sArr) {
        int i10 = this.f33925d;
        short s10 = (short) ((1 << i10) - 1);
        short s11 = (short) ((1 << this.f33922a) - 1);
        byte[] bArr = new byte[i10 * 8];
        int i11 = 0;
        for (int i12 = 0; i12 < 8; i12++) {
            long j10 = 0;
            for (int i13 = 0; i13 < 8; i13++) {
                int i14 = sArr[i11] & s11;
                int i15 = this.f33922a;
                int i16 = this.f33925d;
                j10 |= ((long) (((short) ((i14 + (1 << ((i15 - i16) - 1))) >> (i15 - i16))) & s10)) << (i16 * i13);
                i11++;
            }
            int i17 = 0;
            while (true) {
                int i18 = this.f33925d;
                if (i17 < i18) {
                    bArr[(i18 * i12) + i17] = (byte) ((j10 >> (i17 * 8)) & 255);
                    i17++;
                }
            }
        }
        return bArr;
    }

    public final short[] d(byte[] bArr) {
        int i10;
        short[] sArr = new short[64];
        int i11 = 0;
        byte b10 = 1;
        for (int i12 = 0; i12 < 8; i12++) {
            for (int i13 = 0; i13 < 8; i13++) {
                int i14 = 0;
                int i15 = 0;
                while (true) {
                    i10 = this.f33925d;
                    if (i14 < i10) {
                        i15 += (1 << i14) * ((bArr[i11] & b10) == b10 ? 1 : 0);
                        b10 = (byte) (b10 << 1);
                        if (b10 == 0) {
                            i11++;
                            b10 = 1;
                        }
                        i14++;
                    }
                }
                sArr[(i12 * 8) + i13] = (short) (i15 * (this.f33923b / (1 << i10)));
            }
        }
        return sArr;
    }

    public final short[] e(short[] sArr, short[] sArr2, int i10, int i11) {
        int i12 = this.f33923b - 1;
        short[] sArr3 = new short[i10 * i11];
        for (int i13 = 0; i13 < i10; i13++) {
            for (int i14 = 0; i14 < i11; i14++) {
                int i15 = (i13 * i11) + i14;
                sArr3[i15] = (short) ((sArr[i15] + sArr2[i15]) & i12);
            }
        }
        return sArr3;
    }

    public final short[] f(short[] sArr, int i10, int i11, short[] sArr2, int i12, int i13) {
        int i14 = this.f33923b - 1;
        short[] sArr3 = new short[i10 * i13];
        for (int i15 = 0; i15 < i10; i15++) {
            for (int i16 = 0; i16 < i13; i16++) {
                int i17 = 0;
                for (int i18 = 0; i18 < i11; i18++) {
                    i17 += sArr[(i15 * i11) + i18] * sArr2[(i18 * i13) + i16];
                }
                sArr3[(i15 * i13) + i16] = (short) (i17 & i14);
            }
        }
        return sArr3;
    }

    public final short[] g(short[] sArr, short[] sArr2, int i10, int i11) {
        int i12 = this.f33923b - 1;
        short[] sArr3 = new short[i10 * i11];
        for (int i13 = 0; i13 < i10; i13++) {
            for (int i14 = 0; i14 < i11; i14++) {
                int i15 = (i13 * i11) + i14;
                sArr3[i15] = (short) ((sArr[i15] - sArr2[i15]) & i12);
            }
        }
        return sArr3;
    }

    public int getCipherTextSize() {
        return this.f33928g;
    }

    public int getPrivateKeySize() {
        return this.f33926e;
    }

    public int getPublicKeySize() {
        return this.f33927f;
    }

    public int getSessionKeySize() {
        return this.f33941t;
    }

    public final short[] h(short[] sArr, int i10, int i11) {
        short[] sArr2 = new short[i10 * i11];
        for (int i12 = 0; i12 < i11; i12++) {
            for (int i13 = 0; i13 < i10; i13++) {
                sArr2[(i12 * i10) + i13] = sArr[(i13 * i11) + i12];
            }
        }
        return sArr2;
    }

    public final byte[] i(short[] sArr) {
        int length = sArr.length;
        int i10 = (this.f33922a * length) / 8;
        byte[] bArr = new byte[i10];
        short s10 = 0;
        short s11 = 0;
        byte b10 = 0;
        short s12 = 0;
        while (s10 < i10 && (s11 < length || (s11 == length && b10 > 0))) {
            byte b11 = 0;
            while (b11 < 8) {
                int i11 = 8 - b11;
                int iMin = Math.min(i11, (int) b10);
                int i12 = b10 - iMin;
                bArr[s10] = (byte) (bArr[s10] + (((byte) (((short) ((1 << iMin) - 1)) & (s12 >> i12))) << (i11 - iMin)));
                b11 = (byte) (b11 + iMin);
                b10 = (byte) i12;
                if (b10 == 0) {
                    if (s11 >= length) {
                        break;
                    }
                    short s13 = sArr[s11];
                    s11 = (short) (s11 + 1);
                    s12 = s13;
                    b10 = (byte) this.f33922a;
                }
            }
            if (b11 == 8) {
                s10 = (short) (s10 + 1);
            }
        }
        return bArr;
    }

    public final short j(short s10) {
        int i10 = s10 & u.MAX_VALUE;
        short s11 = (short) (i10 >>> 1);
        int i11 = 0;
        short s12 = 0;
        while (true) {
            short[] sArr = this.f33929h;
            if (i11 >= sArr.length) {
                break;
            }
            if (s11 > sArr[i11]) {
                s12 = (short) (s12 + 1);
            }
            i11++;
        }
        return i10 % 2 == 1 ? (short) ((s12 * (-1)) & 65535) : s12;
    }

    public final short[] k(short[] sArr, int i10, int i11, int i12) {
        short[] sArr2 = new short[i11 * i12];
        for (int i13 = 0; i13 < i11; i13++) {
            for (int i14 = 0; i14 < i12; i14++) {
                int i15 = (i13 * i12) + i14;
                sArr2[i15] = j(sArr[i15 + i10]);
            }
        }
        return sArr2;
    }

    public void kem_dec(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        int i10 = ((this.f33924c * 8) * this.f33922a) / 8;
        byte[] bArrCopyOfRange = org.bouncycastle.util.a.copyOfRange(bArr2, 0, i10);
        byte[] bArrCopyOfRange2 = org.bouncycastle.util.a.copyOfRange(bArr2, i10, ((this.f33922a * 64) / 8) + i10);
        int i11 = this.f33938q;
        byte[] bArrCopyOfRange3 = org.bouncycastle.util.a.copyOfRange(bArr3, 0, i11);
        int i12 = i11 + 16;
        byte[] bArrCopyOfRange4 = org.bouncycastle.util.a.copyOfRange(bArr3, i11, i12);
        int i13 = (((this.f33922a * this.f33924c) * 8) / 8) + i12;
        byte[] bArrCopyOfRange5 = org.bouncycastle.util.a.copyOfRange(bArr3, i12, i13);
        int i14 = ((this.f33924c * 128) / 8) + i13;
        byte[] bArrCopyOfRange6 = org.bouncycastle.util.a.copyOfRange(bArr3, i13, i14);
        short[] sArr = new short[this.f33924c * 8];
        for (int i15 = 0; i15 < 8; i15++) {
            int i16 = 0;
            while (true) {
                int i17 = this.f33924c;
                if (i16 < i17) {
                    sArr[(i15 * i17) + i16] = n.littleEndianToShort(bArrCopyOfRange6, (i17 * i15 * 2) + (i16 * 2));
                    i16++;
                }
            }
        }
        short[] sArrH = h(sArr, 8, this.f33924c);
        byte[] bArrCopyOfRange7 = org.bouncycastle.util.a.copyOfRange(bArr3, i14, this.f33940s + i14);
        short[] sArrL = l(bArrCopyOfRange, 8, this.f33924c);
        short[] sArrL2 = l(bArrCopyOfRange2, 8, 8);
        int i18 = this.f33924c;
        byte[] bArrC = c(g(sArrL2, f(sArrL, 8, i18, sArrH, i18, 8), 8, 8));
        byte[] bArr4 = new byte[this.f33937p + this.f33939r];
        this.f33942u.update(bArrCopyOfRange7, 0, this.f33940s);
        this.f33942u.update(bArrC, 0, this.f33936o);
        this.f33942u.doFinal(bArr4, 0, this.f33937p + this.f33939r);
        int i19 = this.f33937p;
        byte[] bArrCopyOfRange8 = org.bouncycastle.util.a.copyOfRange(bArr4, i19, this.f33939r + i19);
        int i20 = ((this.f33924c * 16) + 64) * 2;
        byte[] bArr5 = new byte[i20];
        this.f33942u.update((byte) -106);
        this.f33942u.update(bArr4, 0, this.f33937p);
        this.f33942u.doFinal(bArr5, 0, i20);
        int i21 = (this.f33924c * 16) + 64;
        short[] sArr2 = new short[i21];
        for (int i22 = 0; i22 < i21; i22++) {
            sArr2[i22] = n.littleEndianToShort(bArr5, i22 * 2);
        }
        short[] sArrK = k(sArr2, 0, 8, this.f33924c);
        int i23 = this.f33924c;
        short[] sArrK2 = k(sArr2, i23 * 8, 8, i23);
        short[] sArrA = this.f33943v.a(bArrCopyOfRange4);
        int i24 = this.f33924c;
        short[] sArrE = e(f(sArrK, 8, i24, sArrA, i24, i24), sArrK2, 8, this.f33924c);
        short[] sArrK3 = k(sArr2, this.f33924c * 16, 8, 8);
        short[] sArrL3 = l(bArrCopyOfRange5, this.f33924c, 8);
        int i25 = this.f33924c;
        byte[] bArrA = a(bArrCopyOfRange8, bArrCopyOfRange3, b(sArrL, sArrL2, sArrE, e(e(f(sArrK, 8, i25, sArrL3, i25, 8), sArrK3, 8, 8), d(bArrC), 8, 8)));
        this.f33942u.update(bArrCopyOfRange, 0, bArrCopyOfRange.length);
        this.f33942u.update(bArrCopyOfRange2, 0, bArrCopyOfRange2.length);
        this.f33942u.update(bArrA, 0, bArrA.length);
        this.f33942u.doFinal(bArr, 0, this.f33941t);
    }

    public void kem_enc(byte[] bArr, byte[] bArr2, byte[] bArr3, SecureRandom secureRandom) {
        byte[] bArrCopyOfRange = org.bouncycastle.util.a.copyOfRange(bArr3, 0, 16);
        byte[] bArrCopyOfRange2 = org.bouncycastle.util.a.copyOfRange(bArr3, 16, this.f33927f);
        byte[] bArr4 = new byte[this.f33936o];
        secureRandom.nextBytes(bArr4);
        byte[] bArr5 = new byte[this.f33940s];
        this.f33942u.update(bArr3, 0, this.f33927f);
        this.f33942u.doFinal(bArr5, 0, this.f33940s);
        byte[] bArr6 = new byte[this.f33931j + this.f33933l];
        this.f33942u.update(bArr5, 0, this.f33940s);
        this.f33942u.update(bArr4, 0, this.f33936o);
        this.f33942u.doFinal(bArr6, 0, this.f33937p + this.f33939r);
        byte[] bArrCopyOfRange3 = org.bouncycastle.util.a.copyOfRange(bArr6, 0, this.f33937p);
        int i10 = this.f33937p;
        byte[] bArrCopyOfRange4 = org.bouncycastle.util.a.copyOfRange(bArr6, i10, this.f33939r + i10);
        int i11 = ((this.f33924c * 16) + 64) * 2;
        byte[] bArr7 = new byte[i11];
        this.f33942u.update((byte) -106);
        this.f33942u.update(bArrCopyOfRange3, 0, bArrCopyOfRange3.length);
        this.f33942u.doFinal(bArr7, 0, i11);
        int i12 = i11 / 2;
        short[] sArr = new short[i12];
        for (int i13 = 0; i13 < i12; i13++) {
            sArr[i13] = n.littleEndianToShort(bArr7, i13 * 2);
        }
        short[] sArrK = k(sArr, 0, 8, this.f33924c);
        int i14 = this.f33924c;
        short[] sArrK2 = k(sArr, i14 * 8, 8, i14);
        short[] sArrA = this.f33943v.a(bArrCopyOfRange);
        int i15 = this.f33924c;
        byte[] bArrI = i(e(f(sArrK, 8, i15, sArrA, i15, i15), sArrK2, 8, this.f33924c));
        short[] sArrK3 = k(sArr, this.f33924c * 16, 8, 8);
        short[] sArrL = l(bArrCopyOfRange2, this.f33924c, 8);
        int i16 = this.f33924c;
        byte[] bArrI2 = i(e(e(f(sArrK, 8, i16, sArrL, i16, 8), sArrK3, 8, 8), d(bArr4), 8, 8));
        System.arraycopy(org.bouncycastle.util.a.concatenate(bArrI, bArrI2), 0, bArr, 0, this.f33928g);
        this.f33942u.update(bArrI, 0, bArrI.length);
        this.f33942u.update(bArrI2, 0, bArrI2.length);
        this.f33942u.update(bArrCopyOfRange4, 0, this.f33939r);
        this.f33942u.doFinal(bArr2, 0, this.f33938q);
    }

    public void kem_keypair(byte[] bArr, byte[] bArr2, SecureRandom secureRandom) {
        byte[] bArr3 = new byte[this.f33938q + this.f33937p + 16];
        secureRandom.nextBytes(bArr3);
        byte[] bArrCopyOfRange = org.bouncycastle.util.a.copyOfRange(bArr3, 0, this.f33938q);
        int i10 = this.f33938q;
        byte[] bArrCopyOfRange2 = org.bouncycastle.util.a.copyOfRange(bArr3, i10, this.f33937p + i10);
        int i11 = this.f33938q;
        int i12 = this.f33937p;
        byte[] bArrCopyOfRange3 = org.bouncycastle.util.a.copyOfRange(bArr3, i11 + i12, i11 + i12 + 16);
        byte[] bArr4 = new byte[16];
        this.f33942u.update(bArrCopyOfRange3, 0, bArrCopyOfRange3.length);
        this.f33942u.doFinal(bArr4, 0, 16);
        short[] sArrA = this.f33943v.a(bArr4);
        int i13 = this.f33924c * 32;
        byte[] bArr5 = new byte[i13];
        this.f33942u.update((byte) 95);
        this.f33942u.update(bArrCopyOfRange2, 0, bArrCopyOfRange2.length);
        this.f33942u.doFinal(bArr5, 0, i13);
        int i14 = this.f33924c * 16;
        short[] sArr = new short[i14];
        for (int i15 = 0; i15 < i14; i15++) {
            sArr[i15] = n.littleEndianToShort(bArr5, i15 * 2);
        }
        short[] sArrK = k(sArr, 0, 8, this.f33924c);
        short[] sArrH = h(sArrK, 8, this.f33924c);
        int i16 = this.f33924c;
        short[] sArrK2 = k(sArr, i16 * 8, i16, 8);
        int i17 = this.f33924c;
        System.arraycopy(org.bouncycastle.util.a.concatenate(bArr4, i(e(f(sArrA, i17, i17, sArrH, i17, 8), sArrK2, this.f33924c, 8))), 0, bArr, 0, this.f33927f);
        int i18 = this.f33940s;
        byte[] bArr6 = new byte[i18];
        this.f33942u.update(bArr, 0, bArr.length);
        this.f33942u.doFinal(bArr6, 0, i18);
        System.arraycopy(org.bouncycastle.util.a.concatenate(bArrCopyOfRange, bArr), 0, bArr2, 0, this.f33938q + this.f33927f);
        for (int i19 = 0; i19 < 8; i19++) {
            int i20 = 0;
            while (true) {
                int i21 = this.f33924c;
                if (i20 < i21) {
                    System.arraycopy(n.shortToLittleEndian(sArrK[(i21 * i19) + i20]), 0, bArr2, this.f33938q + this.f33927f + (this.f33924c * i19 * 2) + (i20 * 2), 2);
                    i20++;
                }
            }
        }
        int i22 = this.f33926e;
        int i23 = this.f33940s;
        System.arraycopy(bArr6, 0, bArr2, i22 - i23, i23);
    }

    public final short[] l(byte[] bArr, int i10, int i11) {
        int i12 = i10 * i11;
        short[] sArr = new short[i12];
        short s10 = 0;
        short s11 = 0;
        byte b10 = 0;
        byte b11 = 0;
        while (s10 < i12 && (s11 < bArr.length || (s11 == bArr.length && b10 > 0))) {
            byte b12 = 0;
            while (true) {
                int i13 = this.f33922a;
                if (b12 >= i13) {
                    break;
                }
                int iMin = Math.min(i13 - b12, (int) b10);
                short s12 = (short) (((1 << iMin) - 1) & 65535);
                sArr[s10] = (short) (((sArr[s10] & u.MAX_VALUE) + ((((byte) ((((b11 & 255) >>> ((b10 & 255) - iMin)) & (s12 & u.MAX_VALUE)) & 255)) & 255) << ((this.f33922a - (b12 & 255)) - iMin))) & 65535);
                b12 = (byte) (b12 + iMin);
                byte b13 = (byte) (b10 - iMin);
                byte b14 = (byte) ((~(s12 << b13)) & b11);
                if (b13 != 0) {
                    b11 = b14;
                    b10 = b13;
                } else {
                    if (s11 >= bArr.length) {
                        b11 = b14;
                        b10 = b13;
                        break;
                    }
                    byte b15 = bArr[s11];
                    s11 = (short) (s11 + 1);
                    b10 = 8;
                    b11 = b15;
                }
            }
            if (b12 == this.f33922a) {
                s10 = (short) (s10 + 1);
            }
        }
        return sArr;
    }
}
