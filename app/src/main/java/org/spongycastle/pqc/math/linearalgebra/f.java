package org.spongycastle.pqc.math.linearalgebra;

import org.apache.http.message.r;

/* JADX INFO: loaded from: classes7.dex */
public class f extends q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f37203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f37204b;

    public f(e eVar, byte[] bArr) {
        this.f37203a = new e(eVar);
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
        this.f37204b = new int[length];
        int i12 = 0;
        for (int i13 = 0; i13 < this.f37204b.length; i13++) {
            int i14 = 0;
            while (i14 < i10) {
                int[] iArr = this.f37204b;
                iArr[i13] = ((bArr[i12] & 255) << i14) | iArr[i13];
                i14 += 8;
                i12++;
            }
            if (!eVar.isElementOfThisField(this.f37204b[i13])) {
                throw new IllegalArgumentException("Byte array is not an encoded vector over the given finite field.");
            }
        }
    }

    @Override // org.spongycastle.pqc.math.linearalgebra.q
    public q add(q qVar) {
        throw new RuntimeException("not implemented");
    }

    @Override // org.spongycastle.pqc.math.linearalgebra.q
    public boolean equals(Object obj) {
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (this.f37203a.equals(fVar.f37203a)) {
            return h.equals(this.f37204b, fVar.f37204b);
        }
        return false;
    }

    @Override // org.spongycastle.pqc.math.linearalgebra.q
    public byte[] getEncoded() {
        int i10 = 8;
        int i11 = 1;
        while (this.f37203a.getDegree() > i10) {
            i11++;
            i10 += 8;
        }
        byte[] bArr = new byte[this.f37204b.length * i11];
        int i12 = 0;
        for (int i13 = 0; i13 < this.f37204b.length; i13++) {
            int i14 = 0;
            while (i14 < i10) {
                bArr[i12] = (byte) (this.f37204b[i13] >>> i14);
                i14 += 8;
                i12++;
            }
        }
        return bArr;
    }

    public e getField() {
        return this.f37203a;
    }

    public int[] getIntArrayForm() {
        return h.clone(this.f37204b);
    }

    @Override // org.spongycastle.pqc.math.linearalgebra.q
    public int hashCode() {
        return (this.f37203a.hashCode() * 31) + this.f37204b.hashCode();
    }

    @Override // org.spongycastle.pqc.math.linearalgebra.q
    public boolean isZero() {
        for (int length = this.f37204b.length - 1; length >= 0; length--) {
            if (this.f37204b[length] != 0) {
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
            throw new ArithmeticException("permutation size and vector size mismatch");
        }
        int[] iArr = new int[i10];
        for (int i11 = 0; i11 < vector.length; i11++) {
            iArr[i11] = this.f37204b[vector[i11]];
        }
        return new f(this.f37203a, iArr);
    }

    @Override // org.spongycastle.pqc.math.linearalgebra.q
    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i10 = 0; i10 < this.f37204b.length; i10++) {
            for (int i11 = 0; i11 < this.f37203a.getDegree(); i11++) {
                if (((1 << (i11 & 31)) & this.f37204b[i10]) != 0) {
                    stringBuffer.append('1');
                } else {
                    stringBuffer.append('0');
                }
            }
            stringBuffer.append(r.SP);
        }
        return stringBuffer.toString();
    }

    public f(e eVar, int[] iArr) {
        this.f37203a = eVar;
        this.length = iArr.length;
        for (int length = iArr.length - 1; length >= 0; length--) {
            if (!eVar.isElementOfThisField(iArr[length])) {
                throw new ArithmeticException("Element array is not specified over the given finite field.");
            }
        }
        this.f37204b = h.clone(iArr);
    }

    public f(f fVar) {
        this.f37203a = new e(fVar.f37203a);
        this.length = fVar.length;
        this.f37204b = h.clone(fVar.f37204b);
    }
}
