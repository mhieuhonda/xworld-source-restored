package org.spongycastle.pqc.math.linearalgebra;

import java.lang.reflect.Array;
import java.security.SecureRandom;
import org.apache.http.message.r;

/* JADX INFO: loaded from: classes7.dex */
public class c extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[][] f37198a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f37199b;

    public c(byte[] bArr) {
        if (bArr.length < 9) {
            throw new ArithmeticException("given array is not an encoded matrix over GF(2)");
        }
        this.numRows = j.OS2IP(bArr, 0);
        int iOS2IP = j.OS2IP(bArr, 4);
        this.numColumns = iOS2IP;
        int i10 = this.numRows;
        int i11 = ((iOS2IP + 7) >>> 3) * i10;
        if (i10 > 0) {
            int i12 = 8;
            if (i11 == bArr.length - 8) {
                int i13 = (iOS2IP + 31) >>> 5;
                this.f37199b = i13;
                this.f37198a = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i10, i13);
                int i14 = this.numColumns;
                int i15 = i14 >> 5;
                int i16 = i14 & 31;
                for (int i17 = 0; i17 < this.numRows; i17++) {
                    int i18 = 0;
                    while (i18 < i15) {
                        this.f37198a[i17][i18] = j.OS2IP(bArr, i12);
                        i18++;
                        i12 += 4;
                    }
                    int i19 = 0;
                    while (i19 < i16) {
                        int[] iArr = this.f37198a[i17];
                        iArr[i15] = ((bArr[i12] & 255) << i19) ^ iArr[i15];
                        i19 += 8;
                        i12++;
                    }
                }
                return;
            }
        }
        throw new ArithmeticException("given array is not an encoded matrix over GF(2)");
    }

    public static void a(int[] iArr, int[] iArr2, int i10) {
        for (int length = iArr2.length - 1; length >= i10; length--) {
            iArr2[length] = iArr[length] ^ iArr2[length];
        }
    }

    public static c[] createRandomRegularMatrixAndItsInverse(int i10, SecureRandom secureRandom) {
        int i11 = (i10 + 31) >> 5;
        c cVar = new c(i10, 'L', secureRandom);
        c cVar2 = new c(i10, 'U', secureRandom);
        c cVar3 = (c) cVar.rightMultiply(cVar2);
        l lVar = new l(i10, secureRandom);
        int[] vector = lVar.getVector();
        int i12 = 1;
        int i13 = 0;
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i10, i11);
        for (int i14 = 0; i14 < i10; i14++) {
            System.arraycopy(cVar3.f37198a[vector[i14]], 0, iArr[i14], 0, i11);
        }
        c cVar4 = new c(i10, iArr);
        c cVar5 = new c(i10, 'I');
        int i15 = 0;
        while (i15 < i10) {
            int i16 = i15 >>> 5;
            int i17 = i12 << (i15 & 31);
            int i18 = i15 + 1;
            int i19 = i18;
            while (i19 < i10) {
                int i20 = i12;
                if ((cVar.f37198a[i19][i16] & i17) != 0) {
                    int i21 = i13;
                    while (i21 <= i16) {
                        int i22 = i13;
                        int[][] iArr2 = cVar5.f37198a;
                        int[] iArr3 = iArr2[i19];
                        iArr3[i21] = iArr3[i21] ^ iArr2[i15][i21];
                        i21++;
                        i13 = i22;
                    }
                }
                i19++;
                i12 = i20;
                i13 = i13;
            }
            i15 = i18;
        }
        int i23 = i12;
        int i24 = i13;
        c cVar6 = new c(i10, 'I');
        for (int i25 = i10 - 1; i25 >= 0; i25--) {
            int i26 = i25 >>> 5;
            int i27 = i23 << (i25 & 31);
            for (int i28 = i25 - 1; i28 >= 0; i28--) {
                if ((cVar2.f37198a[i28][i26] & i27) != 0) {
                    for (int i29 = i26; i29 < i11; i29++) {
                        int[][] iArr4 = cVar6.f37198a;
                        int[] iArr5 = iArr4[i28];
                        iArr5[i29] = iArr4[i25][i29] ^ iArr5[i29];
                    }
                }
            }
        }
        c cVar7 = (c) cVar6.rightMultiply(cVar5.rightMultiply(lVar));
        c[] cVarArr = new c[2];
        cVarArr[i24] = cVar4;
        cVarArr[i23] = cVar7;
        return cVarArr;
    }

    public static void g(int[][] iArr, int i10, int i11) {
        int[] iArr2 = iArr[i10];
        iArr[i10] = iArr[i11];
        iArr[i11] = iArr2;
    }

    public final void b(int i10, SecureRandom secureRandom) {
        this.numRows = i10;
        this.numColumns = i10;
        int i11 = (i10 + 31) >>> 5;
        this.f37199b = i11;
        this.f37198a = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i10, i11);
        for (int i12 = 0; i12 < this.numRows; i12++) {
            int i13 = i12 >>> 5;
            int i14 = i12 & 31;
            int i15 = 31 - i14;
            int i16 = 1 << i14;
            for (int i17 = 0; i17 < i13; i17++) {
                this.f37198a[i12][i17] = secureRandom.nextInt();
            }
            this.f37198a[i12][i13] = i16 | (secureRandom.nextInt() >>> i15);
            while (true) {
                i13++;
                if (i13 < this.f37199b) {
                    this.f37198a[i12][i13] = 0;
                }
            }
        }
    }

    public final void c(int i10, SecureRandom secureRandom) {
        this.numRows = i10;
        this.numColumns = i10;
        int i11 = (i10 + 31) >>> 5;
        this.f37199b = i11;
        this.f37198a = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i10, i11);
        c cVar = (c) new c(i10, 'L', secureRandom).rightMultiply(new c(i10, 'U', secureRandom));
        int[] vector = new l(i10, secureRandom).getVector();
        for (int i12 = 0; i12 < i10; i12++) {
            System.arraycopy(cVar.f37198a[i12], 0, this.f37198a[vector[i12]], 0, this.f37199b);
        }
    }

    @Override // org.spongycastle.pqc.math.linearalgebra.k
    public k computeInverse() {
        int i10 = this.numRows;
        if (i10 != this.numColumns) {
            throw new ArithmeticException("Matrix is not invertible.");
        }
        int[] iArr = {i10, this.f37199b};
        Class cls = Integer.TYPE;
        int[][] iArr2 = (int[][]) Array.newInstance((Class<?>) cls, iArr);
        for (int i11 = this.numRows - 1; i11 >= 0; i11--) {
            iArr2[i11] = h.clone(this.f37198a[i11]);
        }
        int[][] iArr3 = (int[][]) Array.newInstance((Class<?>) cls, this.numRows, this.f37199b);
        for (int i12 = this.numRows - 1; i12 >= 0; i12--) {
            iArr3[i12][i12 >> 5] = 1 << (i12 & 31);
        }
        for (int i13 = 0; i13 < this.numRows; i13++) {
            int i14 = i13 >> 5;
            int i15 = 1 << (i13 & 31);
            if ((iArr2[i13][i14] & i15) == 0) {
                int i16 = i13 + 1;
                boolean z10 = false;
                while (i16 < this.numRows) {
                    if ((iArr2[i16][i14] & i15) != 0) {
                        g(iArr2, i13, i16);
                        g(iArr3, i13, i16);
                        i16 = this.numRows;
                        z10 = true;
                    }
                    i16++;
                }
                if (!z10) {
                    throw new ArithmeticException("Matrix is not invertible.");
                }
            }
            for (int i17 = this.numRows - 1; i17 >= 0; i17--) {
                if (i17 != i13) {
                    int[] iArr4 = iArr2[i17];
                    if ((iArr4[i14] & i15) != 0) {
                        a(iArr2[i13], iArr4, i14);
                        a(iArr3[i13], iArr3[i17], 0);
                    }
                }
            }
        }
        return new c(this.numColumns, iArr3);
    }

    public k computeTranspose() {
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, this.numColumns, (this.numRows + 31) >>> 5);
        int i10 = 0;
        while (true) {
            int i11 = this.numRows;
            if (i10 >= i11) {
                return new c(i11, iArr);
            }
            for (int i12 = 0; i12 < this.numColumns; i12++) {
                int i13 = i10 >>> 5;
                int i14 = i10 & 31;
                if (((this.f37198a[i10][i12 >>> 5] >>> (i12 & 31)) & 1) == 1) {
                    int[] iArr2 = iArr[i12];
                    iArr2[i13] = (1 << i14) | iArr2[i13];
                }
            }
            i10++;
        }
    }

    public final void d(int i10, SecureRandom secureRandom) {
        int i11;
        this.numRows = i10;
        this.numColumns = i10;
        int i12 = (i10 + 31) >>> 5;
        this.f37199b = i12;
        this.f37198a = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i10, i12);
        int i13 = i10 & 31;
        int i14 = i13 == 0 ? -1 : (1 << i13) - 1;
        for (int i15 = 0; i15 < this.numRows; i15++) {
            int i16 = i15 >>> 5;
            int i17 = i15 & 31;
            for (int i18 = 0; i18 < i16; i18++) {
                this.f37198a[i15][i18] = 0;
            }
            this.f37198a[i15][i16] = (secureRandom.nextInt() | 1) << i17;
            while (true) {
                i16++;
                i11 = this.f37199b;
                if (i16 < i11) {
                    this.f37198a[i15][i16] = secureRandom.nextInt();
                }
            }
            int[] iArr = this.f37198a[i15];
            int i19 = i11 - 1;
            iArr[i19] = iArr[i19] & i14;
        }
    }

    public final void e(int i10) {
        this.numRows = i10;
        this.numColumns = i10;
        int i11 = (i10 + 31) >>> 5;
        this.f37199b = i11;
        int[] iArr = {i10, i11};
        this.f37198a = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, iArr);
        for (int i12 = 0; i12 < this.numRows; i12++) {
            for (int i13 = 0; i13 < this.f37199b; i13++) {
                this.f37198a[i12][i13] = 0;
            }
        }
        for (int i14 = 0; i14 < this.numRows; i14++) {
            this.f37198a[i14][i14 >>> 5] = 1 << (i14 & 31);
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (this.numRows != cVar.numRows || this.numColumns != cVar.numColumns || this.f37199b != cVar.f37199b) {
            return false;
        }
        for (int i10 = 0; i10 < this.numRows; i10++) {
            if (!h.equals(this.f37198a[i10], cVar.f37198a[i10])) {
                return false;
            }
        }
        return true;
    }

    public c extendLeftCompactForm() {
        int i10 = this.numColumns;
        int i11 = this.numRows;
        c cVar = new c(i11, i10 + i11);
        int i12 = this.numRows;
        int i13 = (i12 - 1) + this.numColumns;
        int i14 = i12 - 1;
        while (i14 >= 0) {
            System.arraycopy(this.f37198a[i14], 0, cVar.f37198a[i14], 0, this.f37199b);
            int[] iArr = cVar.f37198a[i14];
            int i15 = i13 >> 5;
            iArr[i15] = iArr[i15] | (1 << (i13 & 31));
            i14--;
            i13--;
        }
        return cVar;
    }

    public c extendRightCompactForm() {
        int i10;
        int i11 = this.numRows;
        c cVar = new c(i11, this.numColumns + i11);
        int i12 = this.numRows;
        int i13 = i12 >> 5;
        int i14 = i12 & 31;
        for (int i15 = i12 - 1; i15 >= 0; i15--) {
            int[] iArr = cVar.f37198a[i15];
            int i16 = i15 >> 5;
            iArr[i16] = iArr[i16] | (1 << (i15 & 31));
            int i17 = 0;
            if (i14 != 0) {
                int i18 = i13;
                while (true) {
                    i10 = this.f37199b;
                    if (i17 >= i10 - 1) {
                        break;
                    }
                    int i19 = this.f37198a[i15][i17];
                    int[] iArr2 = cVar.f37198a[i15];
                    int i20 = i18 + 1;
                    iArr2[i18] = iArr2[i18] | (i19 << i14);
                    iArr2[i20] = iArr2[i20] | (i19 >>> (32 - i14));
                    i17++;
                    i18 = i20;
                }
                int i21 = this.f37198a[i15][i10 - 1];
                int[] iArr3 = cVar.f37198a[i15];
                int i22 = i18 + 1;
                iArr3[i18] = iArr3[i18] | (i21 << i14);
                if (i22 < cVar.f37199b) {
                    iArr3[i22] = iArr3[i22] | (i21 >>> (32 - i14));
                }
            } else {
                System.arraycopy(this.f37198a[i15], 0, iArr, i13, this.f37199b);
            }
        }
        return cVar;
    }

    public final void f(int i10, int i11) {
        this.numRows = i10;
        this.numColumns = i11;
        int i12 = (i11 + 31) >>> 5;
        this.f37199b = i12;
        this.f37198a = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i10, i12);
        for (int i13 = 0; i13 < this.numRows; i13++) {
            for (int i14 = 0; i14 < this.f37199b; i14++) {
                this.f37198a[i13][i14] = 0;
            }
        }
    }

    @Override // org.spongycastle.pqc.math.linearalgebra.k
    public byte[] getEncoded() {
        int i10 = (this.numColumns + 7) >>> 3;
        int i11 = this.numRows;
        int i12 = 8;
        byte[] bArr = new byte[(i10 * i11) + 8];
        j.I2OSP(i11, bArr, 0);
        j.I2OSP(this.numColumns, bArr, 4);
        int i13 = this.numColumns;
        int i14 = i13 >>> 5;
        int i15 = i13 & 31;
        for (int i16 = 0; i16 < this.numRows; i16++) {
            int i17 = 0;
            while (i17 < i14) {
                j.I2OSP(this.f37198a[i16][i17], bArr, i12);
                i17++;
                i12 += 4;
            }
            int i18 = 0;
            while (i18 < i15) {
                bArr[i12] = (byte) ((this.f37198a[i16][i14] >>> i18) & 255);
                i18 += 8;
                i12++;
            }
        }
        return bArr;
    }

    public double getHammingWeight() {
        int i10 = this.numColumns & 31;
        int i11 = i10 == 0 ? this.f37199b : this.f37199b - 1;
        double d10 = androidx.camera.video.b.AUDIO_AMPLITUDE_NONE;
        double d11 = 0.0d;
        for (int i12 = 0; i12 < this.numRows; i12++) {
            for (int i13 = 0; i13 < i11; i13++) {
                int i14 = this.f37198a[i12][i13];
                for (int i15 = 0; i15 < 32; i15++) {
                    d10 += (double) ((i14 >>> i15) & 1);
                    d11 += 1.0d;
                }
            }
            int i16 = this.f37198a[i12][this.f37199b - 1];
            for (int i17 = 0; i17 < i10; i17++) {
                d10 += (double) ((i16 >>> i17) & 1);
                d11 += 1.0d;
            }
        }
        return d10 / d11;
    }

    public int[][] getIntArray() {
        return this.f37198a;
    }

    public c getLeftSubMatrix() {
        int i10 = this.numColumns;
        int i11 = this.numRows;
        if (i10 <= i11) {
            throw new ArithmeticException("empty submatrix");
        }
        int i12 = (i11 + 31) >> 5;
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i11, i12);
        int i13 = this.numRows;
        int i14 = (1 << (i13 & 31)) - 1;
        if (i14 == 0) {
            i14 = -1;
        }
        for (int i15 = i13 - 1; i15 >= 0; i15--) {
            System.arraycopy(this.f37198a[i15], 0, iArr[i15], 0, i12);
            int[] iArr2 = iArr[i15];
            int i16 = i12 - 1;
            iArr2[i16] = iArr2[i16] & i14;
        }
        return new c(this.numRows, iArr);
    }

    public int getLength() {
        return this.f37199b;
    }

    public c getRightSubMatrix() {
        int i10;
        int i11 = this.numColumns;
        int i12 = this.numRows;
        if (i11 <= i12) {
            throw new ArithmeticException("empty submatrix");
        }
        int i13 = i12 >> 5;
        int i14 = i12 & 31;
        c cVar = new c(i12, i11 - i12);
        for (int i15 = this.numRows - 1; i15 >= 0; i15--) {
            int i16 = 0;
            if (i14 != 0) {
                int i17 = i13;
                while (true) {
                    i10 = cVar.f37199b;
                    if (i16 >= i10 - 1) {
                        break;
                    }
                    int[] iArr = cVar.f37198a[i15];
                    int[] iArr2 = this.f37198a[i15];
                    int i18 = i17 + 1;
                    iArr[i16] = (iArr2[i17] >>> i14) | (iArr2[i18] << (32 - i14));
                    i16++;
                    i17 = i18;
                }
                int[] iArr3 = cVar.f37198a[i15];
                int[] iArr4 = this.f37198a[i15];
                int i19 = i17 + 1;
                iArr3[i10 - 1] = iArr4[i17] >>> i14;
                if (i19 < this.f37199b) {
                    int i20 = i10 - 1;
                    iArr3[i20] = iArr3[i20] | (iArr4[i19] << (32 - i14));
                }
            } else {
                System.arraycopy(this.f37198a[i15], i13, cVar.f37198a[i15], 0, cVar.f37199b);
            }
        }
        return cVar;
    }

    public int[] getRow(int i10) {
        return this.f37198a[i10];
    }

    public int hashCode() {
        int iHashCode = (((this.numRows * 31) + this.numColumns) * 31) + this.f37199b;
        for (int i10 = 0; i10 < this.numRows; i10++) {
            iHashCode = (iHashCode * 31) + this.f37198a[i10].hashCode();
        }
        return iHashCode;
    }

    @Override // org.spongycastle.pqc.math.linearalgebra.k
    public boolean isZero() {
        for (int i10 = 0; i10 < this.numRows; i10++) {
            for (int i11 = 0; i11 < this.f37199b; i11++) {
                if (this.f37198a[i10][i11] != 0) {
                    return false;
                }
            }
        }
        return true;
    }

    public k leftMultiply(l lVar) {
        int[] vector = lVar.getVector();
        int length = vector.length;
        int i10 = this.numRows;
        if (length != i10) {
            throw new ArithmeticException("length mismatch");
        }
        int[][] iArr = new int[i10][];
        for (int i11 = i10 - 1; i11 >= 0; i11--) {
            iArr[i11] = h.clone(this.f37198a[vector[i11]]);
        }
        return new c(this.numRows, iArr);
    }

    public q leftMultiplyLeftCompactForm(q qVar) {
        if (!(qVar instanceof d)) {
            throw new ArithmeticException("vector is not defined over GF(2)");
        }
        if (qVar.length != this.numRows) {
            throw new ArithmeticException("length mismatch");
        }
        int[] vecArray = ((d) qVar).getVecArray();
        int i10 = this.numRows;
        int[] iArr = new int[((this.numColumns + i10) + 31) >>> 5];
        int i11 = i10 >>> 5;
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            int i14 = 1;
            do {
                if ((vecArray[i13] & i14) != 0) {
                    for (int i15 = 0; i15 < this.f37199b; i15++) {
                        iArr[i15] = iArr[i15] ^ this.f37198a[i12][i15];
                    }
                    int i16 = this.numColumns;
                    int i17 = (i16 + i12) >>> 5;
                    iArr[i17] = (1 << ((i16 + i12) & 31)) | iArr[i17];
                }
                i12++;
                i14 <<= 1;
            } while (i14 != 0);
        }
        int i18 = 1 << (this.numRows & 31);
        for (int i19 = 1; i19 != i18; i19 <<= 1) {
            if ((vecArray[i11] & i19) != 0) {
                for (int i20 = 0; i20 < this.f37199b; i20++) {
                    iArr[i20] = iArr[i20] ^ this.f37198a[i12][i20];
                }
                int i21 = this.numColumns;
                int i22 = (i21 + i12) >>> 5;
                iArr[i22] = (1 << ((i21 + i12) & 31)) | iArr[i22];
            }
            i12++;
        }
        return new d(iArr, this.numRows + this.numColumns);
    }

    @Override // org.spongycastle.pqc.math.linearalgebra.k
    public k rightMultiply(k kVar) {
        if (!(kVar instanceof c)) {
            throw new ArithmeticException("matrix is not defined over GF(2)");
        }
        if (kVar.numRows != this.numColumns) {
            throw new ArithmeticException("length mismatch");
        }
        c cVar = (c) kVar;
        c cVar2 = new c(this.numRows, kVar.numColumns);
        int i10 = this.numColumns & 31;
        int i11 = i10 == 0 ? this.f37199b : this.f37199b - 1;
        for (int i12 = 0; i12 < this.numRows; i12++) {
            int i13 = 0;
            for (int i14 = 0; i14 < i11; i14++) {
                int i15 = this.f37198a[i12][i14];
                for (int i16 = 0; i16 < 32; i16++) {
                    if (((1 << i16) & i15) != 0) {
                        for (int i17 = 0; i17 < cVar.f37199b; i17++) {
                            int[] iArr = cVar2.f37198a[i12];
                            iArr[i17] = iArr[i17] ^ cVar.f37198a[i13][i17];
                        }
                    }
                    i13++;
                }
            }
            int i18 = this.f37198a[i12][this.f37199b - 1];
            for (int i19 = 0; i19 < i10; i19++) {
                if (((1 << i19) & i18) != 0) {
                    for (int i20 = 0; i20 < cVar.f37199b; i20++) {
                        int[] iArr2 = cVar2.f37198a[i12];
                        iArr2[i20] = iArr2[i20] ^ cVar.f37198a[i13][i20];
                    }
                }
                i13++;
            }
        }
        return cVar2;
    }

    public q rightMultiplyRightCompactForm(q qVar) {
        int i10;
        if (!(qVar instanceof d)) {
            throw new ArithmeticException("vector is not defined over GF(2)");
        }
        if (qVar.length != this.numColumns + this.numRows) {
            throw new ArithmeticException("length mismatch");
        }
        int[] vecArray = ((d) qVar).getVecArray();
        int i11 = this.numRows;
        int[] iArr = new int[(i11 + 31) >>> 5];
        int i12 = i11 >> 5;
        int i13 = i11 & 31;
        int i14 = 0;
        while (true) {
            int i15 = this.numRows;
            if (i14 >= i15) {
                return new d(iArr, i15);
            }
            int i16 = i14 >> 5;
            int i17 = i14 & 31;
            int i18 = (vecArray[i16] >>> i17) & 1;
            if (i13 != 0) {
                int i19 = i12;
                int i20 = 0;
                while (true) {
                    i10 = this.f37199b;
                    if (i20 >= i10 - 1) {
                        break;
                    }
                    int i21 = i19 + 1;
                    i18 ^= ((vecArray[i19] >>> i13) | (vecArray[i21] << (32 - i13))) & this.f37198a[i14][i20];
                    i20++;
                    i19 = i21;
                }
                int i22 = i19 + 1;
                int i23 = vecArray[i19] >>> i13;
                if (i22 < vecArray.length) {
                    i23 |= vecArray[i22] << (32 - i13);
                }
                i18 ^= this.f37198a[i14][i10 - 1] & i23;
            } else {
                int i24 = i12;
                int i25 = 0;
                while (i25 < this.f37199b) {
                    i18 ^= vecArray[i24] & this.f37198a[i14][i25];
                    i25++;
                    i24++;
                }
            }
            int i26 = 0;
            for (int i27 = 0; i27 < 32; i27++) {
                i26 ^= i18 & 1;
                i18 >>>= 1;
            }
            if (i26 == 1) {
                iArr[i16] = iArr[i16] | (1 << i17);
            }
            i14++;
        }
    }

    @Override // org.spongycastle.pqc.math.linearalgebra.k
    public String toString() {
        int i10 = this.numColumns & 31;
        int i11 = i10 == 0 ? this.f37199b : this.f37199b - 1;
        StringBuffer stringBuffer = new StringBuffer();
        for (int i12 = 0; i12 < this.numRows; i12++) {
            stringBuffer.append(i12 + ": ");
            for (int i13 = 0; i13 < i11; i13++) {
                int i14 = this.f37198a[i12][i13];
                for (int i15 = 0; i15 < 32; i15++) {
                    if (((i14 >>> i15) & 1) == 0) {
                        stringBuffer.append('0');
                    } else {
                        stringBuffer.append('1');
                    }
                }
                stringBuffer.append(r.SP);
            }
            int i16 = this.f37198a[i12][this.f37199b - 1];
            for (int i17 = 0; i17 < i10; i17++) {
                if (((i16 >>> i17) & 1) == 0) {
                    stringBuffer.append('0');
                } else {
                    stringBuffer.append('1');
                }
            }
            stringBuffer.append('\n');
        }
        return stringBuffer.toString();
    }

    @Override // org.spongycastle.pqc.math.linearalgebra.k
    public q leftMultiply(q qVar) {
        if (qVar instanceof d) {
            if (qVar.length == this.numRows) {
                int[] vecArray = ((d) qVar).getVecArray();
                int[] iArr = new int[this.f37199b];
                int i10 = this.numRows;
                int i11 = i10 >> 5;
                int i12 = 1 << (i10 & 31);
                int i13 = 0;
                for (int i14 = 0; i14 < i11; i14++) {
                    int i15 = 1;
                    do {
                        if ((vecArray[i14] & i15) != 0) {
                            for (int i16 = 0; i16 < this.f37199b; i16++) {
                                iArr[i16] = iArr[i16] ^ this.f37198a[i13][i16];
                            }
                        }
                        i13++;
                        i15 <<= 1;
                    } while (i15 != 0);
                }
                for (int i17 = 1; i17 != i12; i17 <<= 1) {
                    if ((vecArray[i11] & i17) != 0) {
                        for (int i18 = 0; i18 < this.f37199b; i18++) {
                            iArr[i18] = iArr[i18] ^ this.f37198a[i13][i18];
                        }
                    }
                    i13++;
                }
                return new d(iArr, this.numColumns);
            }
            throw new ArithmeticException("length mismatch");
        }
        throw new ArithmeticException("vector is not defined over GF(2)");
    }

    public c(int i10, int[][] iArr) {
        int[] iArr2 = iArr[0];
        if (iArr2.length == ((i10 + 31) >> 5)) {
            this.numColumns = i10;
            this.numRows = iArr.length;
            this.f37199b = iArr2.length;
            int i11 = i10 & 31;
            int i12 = i11 == 0 ? -1 : (1 << i11) - 1;
            for (int i13 = 0; i13 < this.numRows; i13++) {
                int[] iArr3 = iArr[i13];
                int i14 = this.f37199b - 1;
                iArr3[i14] = iArr3[i14] & i12;
            }
            this.f37198a = iArr;
            return;
        }
        throw new ArithmeticException("Int array does not match given number of columns.");
    }

    @Override // org.spongycastle.pqc.math.linearalgebra.k
    public k rightMultiply(l lVar) {
        int[] vector = lVar.getVector();
        int length = vector.length;
        int i10 = this.numColumns;
        if (length == i10) {
            c cVar = new c(this.numRows, i10);
            for (int i11 = this.numColumns - 1; i11 >= 0; i11--) {
                int i12 = i11 >>> 5;
                int i13 = i11 & 31;
                int i14 = vector[i11];
                int i15 = i14 >>> 5;
                int i16 = i14 & 31;
                for (int i17 = this.numRows - 1; i17 >= 0; i17--) {
                    int[] iArr = cVar.f37198a[i17];
                    iArr[i12] = iArr[i12] | (((this.f37198a[i17][i15] >>> i16) & 1) << i13);
                }
            }
            return cVar;
        }
        throw new ArithmeticException("length mismatch");
    }

    public c(int i10, char c10) {
        this(i10, c10, new SecureRandom());
    }

    public c(int i10, char c10, SecureRandom secureRandom) {
        if (i10 <= 0) {
            throw new ArithmeticException("Size of matrix is non-positive.");
        }
        if (c10 == 'I') {
            e(i10);
            return;
        }
        if (c10 == 'L') {
            b(i10, secureRandom);
            return;
        }
        if (c10 == 'R') {
            c(i10, secureRandom);
        } else if (c10 == 'U') {
            d(i10, secureRandom);
        } else {
            if (c10 == 'Z') {
                f(i10, i10);
                return;
            }
            throw new ArithmeticException("Unknown matrix type.");
        }
    }

    @Override // org.spongycastle.pqc.math.linearalgebra.k
    public q rightMultiply(q qVar) {
        if (qVar instanceof d) {
            if (qVar.length == this.numColumns) {
                int[] vecArray = ((d) qVar).getVecArray();
                int[] iArr = new int[(this.numRows + 31) >>> 5];
                int i10 = 0;
                while (true) {
                    int i11 = this.numRows;
                    if (i10 < i11) {
                        int i12 = 0;
                        for (int i13 = 0; i13 < this.f37199b; i13++) {
                            i12 ^= this.f37198a[i10][i13] & vecArray[i13];
                        }
                        int i14 = 0;
                        for (int i15 = 0; i15 < 32; i15++) {
                            i14 ^= (i12 >>> i15) & 1;
                        }
                        if (i14 == 1) {
                            int i16 = i10 >>> 5;
                            iArr[i16] = iArr[i16] | (1 << (i10 & 31));
                        }
                        i10++;
                    } else {
                        return new d(iArr, i11);
                    }
                }
            } else {
                throw new ArithmeticException("length mismatch");
            }
        } else {
            throw new ArithmeticException("vector is not defined over GF(2)");
        }
    }

    public c(c cVar) {
        this.numColumns = cVar.getNumColumns();
        this.numRows = cVar.getNumRows();
        this.f37199b = cVar.f37199b;
        this.f37198a = new int[cVar.f37198a.length][];
        int i10 = 0;
        while (true) {
            int[][] iArr = this.f37198a;
            if (i10 >= iArr.length) {
                return;
            }
            iArr[i10] = h.clone(cVar.f37198a[i10]);
            i10++;
        }
    }

    public c(int i10, int i11) {
        if (i11 > 0 && i10 > 0) {
            f(i10, i11);
            return;
        }
        throw new ArithmeticException("size of matrix is non-positive");
    }
}
