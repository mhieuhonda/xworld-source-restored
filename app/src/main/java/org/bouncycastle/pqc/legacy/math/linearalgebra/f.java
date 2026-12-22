package org.bouncycastle.pqc.legacy.math.linearalgebra;

import org.apache.http.message.r;

/* JADX INFO: loaded from: classes7.dex */
public class f extends q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f36288a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f36289b;

    public f(e eVar, byte[] bArr) {
        this.f36288a = new e(eVar);
        int i10 = 8;
        int i11 = 1;
        while (eVar.getDegree() > i10) {
            i11++;
            i10 += 8;
        }
        if (bArr.length % i11 != 0) {
            throw new IllegalArgumentException("Byte array is not an encoded vector over the given finite field.");
        }
        int length = bArr.length / i11;
        this.length = length;
        this.f36289b = new int[length];
        int i12 = 0;
        for (int i13 = 0; i13 < this.f36289b.length; i13++) {
            int i14 = 0;
            while (i14 < i10) {
                int[] iArr = this.f36289b;
                iArr[i13] = ((bArr[i12] & 255) << i14) | iArr[i13];
                i14 += 8;
                i12++;
            }
            if (!eVar.isElementOfThisField(this.f36289b[i13])) {
                throw new IllegalArgumentException("Byte array is not an encoded vector over the given finite field.");
            }
        }
    }

    @Override // org.bouncycastle.pqc.legacy.math.linearalgebra.q
    public q add(q qVar) {
        throw new RuntimeException("not implemented");
    }

    @Override // org.bouncycastle.pqc.legacy.math.linearalgebra.q
    public boolean equals(Object obj) {
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (this.f36288a.equals(fVar.f36288a)) {
            return h.equals(this.f36289b, fVar.f36289b);
        }
        return false;
    }

    @Override // org.bouncycastle.pqc.legacy.math.linearalgebra.q
    public byte[] getEncoded() {
        int i10 = 8;
        int i11 = 1;
        while (this.f36288a.getDegree() > i10) {
            i11++;
            i10 += 8;
        }
        byte[] bArr = new byte[this.f36289b.length * i11];
        int i12 = 0;
        for (int i13 = 0; i13 < this.f36289b.length; i13++) {
            int i14 = 0;
            while (i14 < i10) {
                bArr[i12] = (byte) (this.f36289b[i13] >>> i14);
                i14 += 8;
                i12++;
            }
        }
        return bArr;
    }

    public e getField() {
        return this.f36288a;
    }

    public int[] getIntArrayForm() {
        return h.clone(this.f36289b);
    }

    @Override // org.bouncycastle.pqc.legacy.math.linearalgebra.q
    public int hashCode() {
        return (this.f36288a.hashCode() * 31) + org.bouncycastle.util.a.hashCode(this.f36289b);
    }

    @Override // org.bouncycastle.pqc.legacy.math.linearalgebra.q
    public boolean isZero() {
        for (int length = this.f36289b.length - 1; length >= 0; length--) {
            if (this.f36289b[length] != 0) {
                return false;
            }
        }
        return true;
    }

    @Override // org.bouncycastle.pqc.legacy.math.linearalgebra.q
    public q multiply(l lVar) {
        int[] vector = lVar.getVector();
        int i10 = this.length;
        if (i10 != vector.length) {
            throw new ArithmeticException("permutation size and vector size mismatch");
        }
        int[] iArr = new int[i10];
        for (int i11 = 0; i11 < vector.length; i11++) {
            iArr[i11] = this.f36289b[vector[i11]];
        }
        return new f(this.f36288a, iArr);
    }

    @Override // org.bouncycastle.pqc.legacy.math.linearalgebra.q
    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i10 = 0; i10 < this.f36289b.length; i10++) {
            for (int i11 = 0; i11 < this.f36288a.getDegree(); i11++) {
                stringBuffer.append(((1 << (i11 & 31)) & this.f36289b[i10]) != 0 ? '1' : '0');
            }
            stringBuffer.append(r.SP);
        }
        return stringBuffer.toString();
    }

    public f(e eVar, int[] iArr) {
        this.f36288a = eVar;
        this.length = iArr.length;
        for (int length = iArr.length - 1; length >= 0; length--) {
            if (!eVar.isElementOfThisField(iArr[length])) {
                throw new ArithmeticException("Element array is not specified over the given finite field.");
            }
        }
        this.f36289b = h.clone(iArr);
    }

    public f(f fVar) {
        this.f36288a = new e(fVar.f36288a);
        this.length = fVar.length;
        this.f36289b = h.clone(fVar.f36289b);
    }
}
