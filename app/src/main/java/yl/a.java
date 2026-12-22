package yl;

import java.lang.reflect.Array;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f48003a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f48004b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f48005c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public short[][][] f48006d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public short[][][] f48007e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public short[][] f48008f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public short[] f48009g;

    public a(byte b10, byte b11, short[][][] sArr, short[][][] sArr2, short[][] sArr3, short[] sArr4) {
        int i10 = b10 & 255;
        this.f48003a = i10;
        int i11 = b11 & 255;
        this.f48004b = i11;
        this.f48005c = i11 - i10;
        this.f48006d = sArr;
        this.f48007e = sArr2;
        this.f48008f = sArr3;
        this.f48009g = sArr4;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof a)) {
            a aVar = (a) obj;
            if (this.f48003a == aVar.getVi() && this.f48004b == aVar.getViNext() && this.f48005c == aVar.getOi() && zl.b.equals(this.f48006d, aVar.getCoeffAlpha()) && zl.b.equals(this.f48007e, aVar.getCoeffBeta()) && zl.b.equals(this.f48008f, aVar.getCoeffGamma()) && zl.b.equals(this.f48009g, aVar.getCoeffEta())) {
                return true;
            }
        }
        return false;
    }

    public short[][][] getCoeffAlpha() {
        return this.f48006d;
    }

    public short[][][] getCoeffBeta() {
        return this.f48007e;
    }

    public short[] getCoeffEta() {
        return this.f48009g;
    }

    public short[][] getCoeffGamma() {
        return this.f48008f;
    }

    public int getOi() {
        return this.f48005c;
    }

    public int getVi() {
        return this.f48003a;
    }

    public int getViNext() {
        return this.f48004b;
    }

    public int hashCode() {
        return (((((((((((this.f48003a * 37) + this.f48004b) * 37) + this.f48005c) * 37) + org.spongycastle.util.a.hashCode(this.f48006d)) * 37) + org.spongycastle.util.a.hashCode(this.f48007e)) * 37) + org.spongycastle.util.a.hashCode(this.f48008f)) * 37) + org.spongycastle.util.a.hashCode(this.f48009g);
    }

    public short[][] plugInVinegars(short[] sArr) {
        int i10 = this.f48005c;
        int i11 = 0;
        short[][] sArr2 = (short[][]) Array.newInstance((Class<?>) Short.TYPE, i10, i10 + 1);
        short[] sArr3 = new short[this.f48005c];
        for (int i12 = 0; i12 < this.f48005c; i12++) {
            for (int i13 = 0; i13 < this.f48003a; i13++) {
                for (int i14 = 0; i14 < this.f48003a; i14++) {
                    sArr3[i12] = zl.a.addElem(sArr3[i12], zl.a.multElem(zl.a.multElem(this.f48007e[i12][i13][i14], sArr[i13]), sArr[i14]));
                }
            }
        }
        for (int i15 = 0; i15 < this.f48005c; i15++) {
            for (int i16 = 0; i16 < this.f48005c; i16++) {
                for (int i17 = 0; i17 < this.f48003a; i17++) {
                    short sMultElem = zl.a.multElem(this.f48006d[i15][i16][i17], sArr[i17]);
                    short[] sArr4 = sArr2[i15];
                    sArr4[i16] = zl.a.addElem(sArr4[i16], sMultElem);
                }
            }
        }
        for (int i18 = 0; i18 < this.f48005c; i18++) {
            for (int i19 = 0; i19 < this.f48003a; i19++) {
                sArr3[i18] = zl.a.addElem(sArr3[i18], zl.a.multElem(this.f48008f[i18][i19], sArr[i19]));
            }
        }
        for (int i20 = 0; i20 < this.f48005c; i20++) {
            for (int i21 = this.f48003a; i21 < this.f48004b; i21++) {
                short[] sArr5 = sArr2[i20];
                int i22 = this.f48003a;
                sArr5[i21 - i22] = zl.a.addElem(this.f48008f[i20][i21], sArr5[i21 - i22]);
            }
        }
        for (int i23 = 0; i23 < this.f48005c; i23++) {
            sArr3[i23] = zl.a.addElem(sArr3[i23], this.f48009g[i23]);
        }
        while (true) {
            int i24 = this.f48005c;
            if (i11 >= i24) {
                return sArr2;
            }
            sArr2[i11][i24] = sArr3[i11];
            i11++;
        }
    }

    public a(int i10, int i11, SecureRandom secureRandom) {
        this.f48003a = i10;
        this.f48004b = i11;
        int i12 = i11 - i10;
        this.f48005c = i12;
        int[] iArr = {i12, i12, i10};
        Class cls = Short.TYPE;
        this.f48006d = (short[][][]) Array.newInstance((Class<?>) cls, iArr);
        int i13 = this.f48005c;
        int i14 = this.f48003a;
        this.f48007e = (short[][][]) Array.newInstance((Class<?>) cls, i13, i14, i14);
        this.f48008f = (short[][]) Array.newInstance((Class<?>) cls, this.f48005c, this.f48004b);
        int i15 = this.f48005c;
        this.f48009g = new short[i15];
        for (int i16 = 0; i16 < i15; i16++) {
            for (int i17 = 0; i17 < this.f48005c; i17++) {
                for (int i18 = 0; i18 < this.f48003a; i18++) {
                    this.f48006d[i16][i17][i18] = (short) (secureRandom.nextInt() & 255);
                }
            }
        }
        for (int i19 = 0; i19 < i15; i19++) {
            for (int i20 = 0; i20 < this.f48003a; i20++) {
                for (int i21 = 0; i21 < this.f48003a; i21++) {
                    this.f48007e[i19][i20][i21] = (short) (secureRandom.nextInt() & 255);
                }
            }
        }
        for (int i22 = 0; i22 < i15; i22++) {
            for (int i23 = 0; i23 < this.f48004b; i23++) {
                this.f48008f[i22][i23] = (short) (secureRandom.nextInt() & 255);
            }
        }
        for (int i24 = 0; i24 < i15; i24++) {
            this.f48009g[i24] = (short) (secureRandom.nextInt() & 255);
        }
    }
}
