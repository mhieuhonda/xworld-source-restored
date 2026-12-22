package org.spongycastle.pqc.math.linearalgebra;

import java.security.SecureRandom;
import org.apache.http.message.r;

/* JADX INFO: loaded from: classes7.dex */
public class d extends q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f37200a;

    public d(int i10) {
        if (i10 < 0) {
            throw new ArithmeticException("Negative length.");
        }
        this.length = i10;
        this.f37200a = new int[(i10 + 31) >> 5];
    }

    public static d OS2VP(int i10, byte[] bArr) {
        if (i10 < 0) {
            throw new ArithmeticException("negative length");
        }
        if (bArr.length <= ((i10 + 7) >> 3)) {
            return new d(i10, j.toIntArray(bArr));
        }
        throw new ArithmeticException("length mismatch");
    }

    @Override // org.spongycastle.pqc.math.linearalgebra.q
    public q add(q qVar) {
        if (!(qVar instanceof d)) {
            throw new ArithmeticException("vector is not defined over GF(2)");
        }
        d dVar = (d) qVar;
        if (this.length != dVar.length) {
            throw new ArithmeticException("length mismatch");
        }
        int[] iArrClone = h.clone(dVar.f37200a);
        for (int length = iArrClone.length - 1; length >= 0; length--) {
            iArrClone[length] = iArrClone[length] ^ this.f37200a[length];
        }
        return new d(this.length, iArrClone);
    }

    @Override // org.spongycastle.pqc.math.linearalgebra.q
    public boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.length == dVar.length && h.equals(this.f37200a, dVar.f37200a);
    }

    public d extractLeftVector(int i10) {
        int i11 = this.length;
        if (i10 > i11) {
            throw new ArithmeticException("invalid length");
        }
        if (i10 == i11) {
            return new d(this);
        }
        d dVar = new d(i10);
        int i12 = i10 >> 5;
        int i13 = i10 & 31;
        System.arraycopy(this.f37200a, 0, dVar.f37200a, 0, i12);
        if (i13 != 0) {
            dVar.f37200a[i12] = ((1 << i13) - 1) & this.f37200a[i12];
        }
        return dVar;
    }

    public d extractRightVector(int i10) {
        int i11;
        int i12 = this.length;
        if (i10 > i12) {
            throw new ArithmeticException("invalid length");
        }
        if (i10 == i12) {
            return new d(this);
        }
        d dVar = new d(i10);
        int i13 = this.length;
        int i14 = (i13 - i10) >> 5;
        int i15 = (i13 - i10) & 31;
        int i16 = (i10 + 31) >> 5;
        int i17 = 0;
        if (i15 == 0) {
            System.arraycopy(this.f37200a, i14, dVar.f37200a, 0, i16);
            return dVar;
        }
        while (true) {
            i11 = i16 - 1;
            if (i17 >= i11) {
                break;
            }
            int[] iArr = dVar.f37200a;
            int[] iArr2 = this.f37200a;
            int i18 = i14 + 1;
            iArr[i17] = (iArr2[i14] >>> i15) | (iArr2[i18] << (32 - i15));
            i17++;
            i14 = i18;
        }
        int[] iArr3 = dVar.f37200a;
        int[] iArr4 = this.f37200a;
        int i19 = i14 + 1;
        int i20 = iArr4[i14] >>> i15;
        iArr3[i11] = i20;
        if (i19 < iArr4.length) {
            iArr3[i11] = (iArr4[i19] << (32 - i15)) | i20;
        }
        return dVar;
    }

    public d extractVector(int[] iArr) {
        int length = iArr.length;
        if (iArr[length - 1] > this.length) {
            throw new ArithmeticException("invalid index set");
        }
        d dVar = new d(length);
        for (int i10 = 0; i10 < length; i10++) {
            int[] iArr2 = this.f37200a;
            int i11 = iArr[i10];
            if ((iArr2[i11 >> 5] & (1 << (i11 & 31))) != 0) {
                int[] iArr3 = dVar.f37200a;
                int i12 = i10 >> 5;
                iArr3[i12] = (1 << (i10 & 31)) | iArr3[i12];
            }
        }
        return dVar;
    }

    public int getBit(int i10) {
        if (i10 >= this.length) {
            throw new IndexOutOfBoundsException();
        }
        int i11 = i10 >> 5;
        int i12 = i10 & 31;
        return (this.f37200a[i11] & (1 << i12)) >>> i12;
    }

    @Override // org.spongycastle.pqc.math.linearalgebra.q
    public byte[] getEncoded() {
        return j.toByteArray(this.f37200a, (this.length + 7) >> 3);
    }

    public int getHammingWeight() {
        int i10 = 0;
        int i11 = 0;
        while (true) {
            int[] iArr = this.f37200a;
            if (i10 >= iArr.length) {
                return i11;
            }
            int i12 = iArr[i10];
            for (int i13 = 0; i13 < 32; i13++) {
                if ((i12 & 1) != 0) {
                    i11++;
                }
                i12 >>>= 1;
            }
            i10++;
        }
    }

    public int[] getVecArray() {
        return this.f37200a;
    }

    @Override // org.spongycastle.pqc.math.linearalgebra.q
    public int hashCode() {
        return (this.length * 31) + this.f37200a.hashCode();
    }

    @Override // org.spongycastle.pqc.math.linearalgebra.q
    public boolean isZero() {
        for (int length = this.f37200a.length - 1; length >= 0; length--) {
            if (this.f37200a[length] != 0) {
                return false;
            }
        }
        return true;
    }

    @Override // org.spongycastle.pqc.math.linearalgebra.q
    public q multiply(l lVar) {
        int[] vector = lVar.getVector();
        int i10 = this.length;
        if (i10 != vector.length) {
            throw new ArithmeticException("length mismatch");
        }
        d dVar = new d(i10);
        for (int i11 = 0; i11 < vector.length; i11++) {
            int[] iArr = this.f37200a;
            int i12 = vector[i11];
            if ((iArr[i12 >> 5] & (1 << (i12 & 31))) != 0) {
                int[] iArr2 = dVar.f37200a;
                int i13 = i11 >> 5;
                iArr2[i13] = (1 << (i11 & 31)) | iArr2[i13];
            }
        }
        return dVar;
    }

    public void setBit(int i10) {
        if (i10 >= this.length) {
            throw new IndexOutOfBoundsException();
        }
        int[] iArr = this.f37200a;
        int i11 = i10 >> 5;
        iArr[i11] = (1 << (i10 & 31)) | iArr[i11];
    }

    public f toExtensionFieldVector(e eVar) {
        int degree = eVar.getDegree();
        int i10 = this.length;
        if (i10 % degree != 0) {
            throw new ArithmeticException("conversion is impossible");
        }
        int i11 = i10 / degree;
        int[] iArr = new int[i11];
        int i12 = 0;
        for (int i13 = i11 - 1; i13 >= 0; i13--) {
            for (int degree2 = eVar.getDegree() - 1; degree2 >= 0; degree2--) {
                if (((this.f37200a[i12 >>> 5] >>> (i12 & 31)) & 1) == 1) {
                    iArr[i13] = iArr[i13] ^ (1 << degree2);
                }
                i12++;
            }
        }
        return new f(eVar, iArr);
    }

    @Override // org.spongycastle.pqc.math.linearalgebra.q
    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i10 = 0; i10 < this.length; i10++) {
            if (i10 != 0 && (i10 & 31) == 0) {
                stringBuffer.append(r.SP);
            }
            if ((this.f37200a[i10 >> 5] & (1 << (i10 & 31))) == 0) {
                stringBuffer.append('0');
            } else {
                stringBuffer.append('1');
            }
        }
        return stringBuffer.toString();
    }

    public d(int i10, SecureRandom secureRandom) {
        this.length = i10;
        int i11 = (i10 + 31) >> 5;
        this.f37200a = new int[i11];
        int i12 = i11 - 1;
        for (int i13 = i12; i13 >= 0; i13--) {
            this.f37200a[i13] = secureRandom.nextInt();
        }
        int i14 = i10 & 31;
        if (i14 != 0) {
            int[] iArr = this.f37200a;
            iArr[i12] = ((1 << i14) - 1) & iArr[i12];
        }
    }

    public d(int i10, int i11, SecureRandom secureRandom) {
        if (i11 <= i10) {
            this.length = i10;
            this.f37200a = new int[(i10 + 31) >> 5];
            int[] iArr = new int[i10];
            for (int i12 = 0; i12 < i10; i12++) {
                iArr[i12] = i12;
            }
            for (int i13 = 0; i13 < i11; i13++) {
                int iA = p.a(secureRandom, i10);
                setBit(iArr[iA]);
                i10--;
                iArr[iA] = iArr[i10];
            }
            return;
        }
        throw new ArithmeticException("The hamming weight is greater than the length of vector.");
    }

    public d(int i10, int[] iArr) {
        if (i10 >= 0) {
            this.length = i10;
            int i11 = (i10 + 31) >> 5;
            if (iArr.length == i11) {
                int[] iArrClone = h.clone(iArr);
                this.f37200a = iArrClone;
                int i12 = i10 & 31;
                if (i12 != 0) {
                    int i13 = i11 - 1;
                    iArrClone[i13] = ((1 << i12) - 1) & iArrClone[i13];
                    return;
                }
                return;
            }
            throw new ArithmeticException("length mismatch");
        }
        throw new ArithmeticException("negative length");
    }

    public d(d dVar) {
        this.length = dVar.length;
        this.f37200a = h.clone(dVar.f37200a);
    }

    public d(int[] iArr, int i10) {
        this.f37200a = iArr;
        this.length = i10;
    }
}
