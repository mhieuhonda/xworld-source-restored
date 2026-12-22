package org.bouncycastle.pqc.math.ntru;

import kotlin.u;
import ni.i;

/* JADX INFO: loaded from: classes7.dex */
public abstract class e {
    public short[] coeffs;
    protected i params;

    public e(i iVar) {
        this.coeffs = new short[iVar.n()];
        this.params = iVar;
    }

    public static short a(short s10, short s11) {
        return (short) ((s10 & s11) >>> 15);
    }

    public static byte b(byte b10) {
        return (byte) ((b10 & 255) % 3);
    }

    public static short c(short s10) {
        return (short) ((s10 & u.MAX_VALUE) % 3);
    }

    public static int d(int i10, int i11) {
        return i10 % i11;
    }

    public void e(e eVar, e eVar2, e eVar3, e eVar4, e eVar5) {
        int i10;
        int length = this.coeffs.length;
        short s10 = 0;
        eVar5.coeffs[0] = 1;
        for (int i11 = 0; i11 < length; i11++) {
            eVar2.coeffs[i11] = 1;
        }
        int i12 = 0;
        while (true) {
            i10 = length - 1;
            if (i12 >= i10) {
                break;
            }
            short[] sArr = eVar.coeffs;
            eVar3.coeffs[(length - 2) - i12] = (short) ((sArr[i10] ^ sArr[i12]) & 1);
            i12++;
        }
        eVar3.coeffs[i10] = 0;
        int i13 = 0;
        short s11 = 1;
        for (short s12 = 1; i13 < (i10 * 2) - s12; s12 = 1) {
            for (int i14 = i10; i14 > 0; i14--) {
                short[] sArr2 = eVar4.coeffs;
                sArr2[i14] = sArr2[i14 - 1];
            }
            eVar4.coeffs[s10] = s10;
            short s13 = eVar3.coeffs[s10];
            short s14 = (short) (eVar2.coeffs[s10] & s13);
            int i15 = -s11;
            short sA = a((short) i15, (short) (-s13));
            s11 = (short) (((short) (s11 ^ ((i15 ^ s11) & sA))) + s12);
            int i16 = s10;
            short s15 = s10;
            while (i16 < length) {
                short[] sArr3 = eVar2.coeffs;
                short s16 = sArr3[i16];
                short s17 = s15;
                short[] sArr4 = eVar3.coeffs;
                short s18 = (short) (sA & (s16 ^ sArr4[i16]));
                sArr3[i16] = (short) (s16 ^ s18);
                sArr4[i16] = (short) (s18 ^ sArr4[i16]);
                short[] sArr5 = eVar4.coeffs;
                short s19 = sArr5[i16];
                short[] sArr6 = eVar5.coeffs;
                short s20 = (short) ((sArr6[i16] ^ s19) & sA);
                sArr5[i16] = (short) (s19 ^ s20);
                sArr6[i16] = (short) (sArr6[i16] ^ s20);
                i16++;
                s15 = s17 == true ? 1 : 0;
            }
            short s21 = s15;
            for (int i17 = s15; i17 < length; i17++) {
                short[] sArr7 = eVar3.coeffs;
                sArr7[i17] = (short) (sArr7[i17] ^ (eVar2.coeffs[i17] & s14));
            }
            for (int i18 = s21; i18 < length; i18++) {
                short[] sArr8 = eVar5.coeffs;
                sArr8[i18] = (short) (sArr8[i18] ^ (eVar4.coeffs[i18] & s14));
            }
            int i19 = s21;
            while (i19 < i10) {
                short[] sArr9 = eVar3.coeffs;
                int i20 = i19 + 1;
                sArr9[i19] = sArr9[i20];
                i19 = i20;
            }
            eVar3.coeffs[i10] = s21;
            i13++;
            s10 = s21;
        }
        short s22 = s10;
        for (int i21 = s22; i21 < i10; i21++) {
            this.coeffs[i21] = eVar4.coeffs[(length - 2) - i21];
        }
        this.coeffs[i10] = s22;
    }

    public final void f(e eVar, e eVar2, e eVar3, e eVar4, e eVar5) {
        int length = this.coeffs.length;
        for (int i10 = 0; i10 < length; i10++) {
            eVar3.coeffs[i10] = (short) (-eVar2.coeffs[i10]);
        }
        for (int i11 = 0; i11 < length; i11++) {
            this.coeffs[i11] = eVar.coeffs[i11];
        }
        eVar4.rqMul(this, eVar3);
        short[] sArr = eVar4.coeffs;
        sArr[0] = (short) (sArr[0] + 2);
        eVar5.rqMul(eVar4, this);
        eVar4.rqMul(eVar5, eVar3);
        short[] sArr2 = eVar4.coeffs;
        sArr2[0] = (short) (sArr2[0] + 2);
        rqMul(eVar4, eVar5);
        eVar4.rqMul(this, eVar3);
        short[] sArr3 = eVar4.coeffs;
        sArr3[0] = (short) (sArr3[0] + 2);
        eVar5.rqMul(eVar4, this);
        eVar4.rqMul(eVar5, eVar3);
        short[] sArr4 = eVar4.coeffs;
        sArr4[0] = (short) (sArr4[0] + 2);
        rqMul(eVar4, eVar5);
    }

    public void g(e eVar, e eVar2, e eVar3, e eVar4, e eVar5) {
        eVar2.r2Inv(eVar);
        f(eVar2, eVar, eVar3, eVar4, eVar5);
    }

    public void h(e eVar, e eVar2, e eVar3, e eVar4, e eVar5) {
        int i10;
        int length = this.coeffs.length;
        short s10 = 0;
        eVar5.coeffs[0] = 1;
        for (int i11 = 0; i11 < length; i11++) {
            eVar2.coeffs[i11] = 1;
        }
        int i12 = 0;
        while (true) {
            i10 = length - 1;
            if (i12 >= i10) {
                break;
            }
            short[] sArr = eVar.coeffs;
            eVar3.coeffs[(length - 2) - i12] = c((short) ((sArr[i12] & 3) + ((sArr[i10] & 3) * 2)));
            i12++;
        }
        eVar3.coeffs[i10] = 0;
        int i13 = 0;
        short s11 = 1;
        for (short s12 = 1; i13 < (i10 * 2) - s12; s12 = 1) {
            for (int i14 = i10; i14 > 0; i14--) {
                short[] sArr2 = eVar4.coeffs;
                sArr2[i14] = sArr2[i14 - 1];
            }
            eVar4.coeffs[s10] = s10;
            short sB = b((byte) (eVar3.coeffs[s10] * 2 * eVar2.coeffs[s10]));
            int i15 = -s11;
            short sA = a((short) i15, (short) (-eVar3.coeffs[s10]));
            s11 = (short) (((short) (s11 ^ ((i15 ^ s11) & sA))) + s12);
            int i16 = s10;
            short s13 = s10;
            while (i16 < length) {
                short[] sArr3 = eVar2.coeffs;
                short s14 = sArr3[i16];
                short s15 = s13;
                short[] sArr4 = eVar3.coeffs;
                short s16 = (short) (sA & (s14 ^ sArr4[i16]));
                sArr3[i16] = (short) (s14 ^ s16);
                sArr4[i16] = (short) (s16 ^ sArr4[i16]);
                short[] sArr5 = eVar4.coeffs;
                short s17 = sArr5[i16];
                short[] sArr6 = eVar5.coeffs;
                short s18 = (short) ((sArr6[i16] ^ s17) & sA);
                sArr5[i16] = (short) (s17 ^ s18);
                sArr6[i16] = (short) (sArr6[i16] ^ s18);
                i16++;
                s13 = s15 == true ? 1 : 0;
            }
            short s19 = s13;
            for (int i17 = s13; i17 < length; i17++) {
                eVar3.coeffs[i17] = b((byte) (r8[i17] + (eVar2.coeffs[i17] * sB)));
            }
            for (int i18 = s19; i18 < length; i18++) {
                eVar5.coeffs[i18] = b((byte) (r8[i18] + (eVar4.coeffs[i18] * sB)));
            }
            int i19 = s19;
            while (i19 < i10) {
                short[] sArr7 = eVar3.coeffs;
                int i20 = i19 + 1;
                sArr7[i19] = sArr7[i20];
                i19 = i20;
            }
            eVar3.coeffs[i10] = s19;
            i13++;
            s10 = s19;
        }
        short s20 = s10;
        short s21 = eVar2.coeffs[s20];
        for (int i21 = s20; i21 < i10; i21++) {
            this.coeffs[i21] = b((byte) (eVar4.coeffs[(length - 2) - i21] * s21));
        }
        this.coeffs[i10] = s20;
    }

    public abstract void lift(e eVar);

    public void mod3PhiN() {
        int iN = this.params.n();
        for (int i10 = 0; i10 < iN; i10++) {
            short[] sArr = this.coeffs;
            sArr[i10] = c((short) (sArr[i10] + (sArr[iN - 1] * 2)));
        }
    }

    public void modQPhiN() {
        int iN = this.params.n();
        for (int i10 = 0; i10 < iN; i10++) {
            short[] sArr = this.coeffs;
            sArr[i10] = (short) (sArr[i10] - sArr[iN - 1]);
        }
    }

    public void r2Inv(e eVar) {
        e(eVar, this.params.createPolynomial(), this.params.createPolynomial(), this.params.createPolynomial(), this.params.createPolynomial());
    }

    public void rqInv(e eVar) {
        g(eVar, this.params.createPolynomial(), this.params.createPolynomial(), this.params.createPolynomial(), this.params.createPolynomial());
    }

    public void rqMul(e eVar, e eVar2) {
        int i10;
        int length = this.coeffs.length;
        int i11 = 0;
        while (i11 < length) {
            this.coeffs[i11] = 0;
            for (int i12 = 1; i12 < length - i11; i12++) {
                short[] sArr = this.coeffs;
                sArr[i11] = (short) (sArr[i11] + (eVar.coeffs[i11 + i12] * eVar2.coeffs[length - i12]));
            }
            int i13 = 0;
            while (true) {
                i10 = i11 + 1;
                if (i13 < i10) {
                    short[] sArr2 = this.coeffs;
                    sArr2[i11] = (short) (sArr2[i11] + (eVar.coeffs[i11 - i13] * eVar2.coeffs[i13]));
                    i13++;
                }
            }
            i11 = i10;
        }
    }

    public void rqSumZeroFromBytes(byte[] bArr) {
        int length = this.coeffs.length;
        sqFromBytes(bArr);
        int i10 = length - 1;
        this.coeffs[i10] = 0;
        for (int i11 = 0; i11 < this.params.packDegree(); i11++) {
            short[] sArr = this.coeffs;
            sArr[i10] = (short) (sArr[i10] - sArr[i11]);
        }
    }

    public byte[] rqSumZeroToBytes(int i10) {
        return sqToBytes(i10);
    }

    public void rqToS3(e eVar) {
        int length = this.coeffs.length;
        for (int i10 = 0; i10 < length; i10++) {
            this.coeffs[i10] = (short) d(eVar.coeffs[i10] & u.MAX_VALUE, this.params.q());
            short sLogQ = (short) (this.coeffs[i10] >>> (this.params.logQ() - 1));
            short[] sArr = this.coeffs;
            sArr[i10] = (short) (sArr[i10] + (sLogQ << (1 - (this.params.logQ() & 1))));
        }
        mod3PhiN();
    }

    public void s3FromBytes(byte[] bArr) {
        int length = this.coeffs.length;
        for (int i10 = 0; i10 < this.params.packDegree() / 5; i10++) {
            byte b10 = bArr[i10];
            short[] sArr = this.coeffs;
            int i11 = i10 * 5;
            sArr[i11] = b10;
            int i12 = b10 & 255;
            sArr[i11 + 1] = (short) ((i12 * 171) >>> 9);
            sArr[i11 + 2] = (short) ((i12 * 57) >>> 9);
            sArr[i11 + 3] = (short) ((i12 * 19) >>> 9);
            sArr[i11 + 4] = (short) ((i12 * 203) >>> 14);
        }
        if (this.params.packDegree() > (this.params.packDegree() / 5) * 5) {
            int iPackDegree = this.params.packDegree() / 5;
            byte b11 = bArr[iPackDegree];
            int i13 = 0;
            while (true) {
                int i14 = (iPackDegree * 5) + i13;
                if (i14 >= this.params.packDegree()) {
                    break;
                }
                this.coeffs[i14] = b11;
                b11 = (byte) (((b11 & 255) * 171) >> 9);
                i13++;
            }
        }
        this.coeffs[length - 1] = 0;
        mod3PhiN();
    }

    public void s3Inv(e eVar) {
        h(eVar, this.params.createPolynomial(), this.params.createPolynomial(), this.params.createPolynomial(), this.params.createPolynomial());
    }

    public void s3Mul(e eVar, e eVar2) {
        rqMul(eVar, eVar2);
        mod3PhiN();
    }

    public byte[] s3ToBytes(int i10) {
        byte[] bArr = new byte[i10];
        byte b10 = 0;
        for (int i11 = 0; i11 < this.params.packDegree() / 5; i11++) {
            short[] sArr = this.coeffs;
            int i12 = i11 * 5;
            bArr[i11] = (byte) (((((byte) (((((byte) (((((byte) (((((byte) (sArr[i12 + 4] & 255)) * 3) + sArr[i12 + 3]) & 255)) * 3) + sArr[i12 + 2]) & 255)) * 3) + sArr[i12 + 1]) & 255)) * 3) + sArr[i12]) & 255);
        }
        if (this.params.packDegree() > (this.params.packDegree() / 5) * 5) {
            int iPackDegree = this.params.packDegree() / 5;
            int i13 = iPackDegree * 5;
            for (int iPackDegree2 = (this.params.packDegree() - i13) - 1; iPackDegree2 >= 0; iPackDegree2--) {
                b10 = (byte) (((b10 * 3) + this.coeffs[i13 + iPackDegree2]) & 255);
            }
            bArr[iPackDegree] = b10;
        }
        return bArr;
    }

    public abstract void sqFromBytes(byte[] bArr);

    public void sqMul(e eVar, e eVar2) {
        rqMul(eVar, eVar2);
        modQPhiN();
    }

    public abstract byte[] sqToBytes(int i10);

    public void trinaryZqToZ3() {
        int length = this.coeffs.length;
        for (int i10 = 0; i10 < length; i10++) {
            short[] sArr = this.coeffs;
            sArr[i10] = (short) d(sArr[i10] & u.MAX_VALUE, this.params.q());
            short[] sArr2 = this.coeffs;
            short s10 = sArr2[i10];
            sArr2[i10] = (short) ((s10 ^ (s10 >>> (this.params.logQ() - 1))) & 3);
        }
    }

    public void z3ToZq() {
        int length = this.coeffs.length;
        for (int i10 = 0; i10 < length; i10++) {
            short[] sArr = this.coeffs;
            short s10 = sArr[i10];
            sArr[i10] = (short) (s10 | ((-(s10 >>> 1)) & (this.params.q() - 1)));
        }
    }
}
