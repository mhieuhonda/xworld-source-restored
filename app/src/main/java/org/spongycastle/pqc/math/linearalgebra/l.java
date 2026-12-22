package org.spongycastle.pqc.math.linearalgebra;

import java.security.SecureRandom;

/* JADX INFO: loaded from: classes7.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f37215a;

    public l(int i10) {
        if (i10 <= 0) {
            throw new IllegalArgumentException("invalid length");
        }
        this.f37215a = new int[i10];
        for (int i11 = i10 - 1; i11 >= 0; i11--) {
            this.f37215a[i11] = i11;
        }
    }

    public final boolean a(int[] iArr) {
        int length = iArr.length;
        boolean[] zArr = new boolean[length];
        for (int i10 : iArr) {
            if (i10 < 0 || i10 >= length || zArr[i10]) {
                return false;
            }
            zArr[i10] = true;
        }
        return true;
    }

    public l computeInverse() {
        l lVar = new l(this.f37215a.length);
        for (int length = this.f37215a.length - 1; length >= 0; length--) {
            lVar.f37215a[this.f37215a[length]] = length;
        }
        return lVar;
    }

    public boolean equals(Object obj) {
        if (obj instanceof l) {
            return h.equals(this.f37215a, ((l) obj).f37215a);
        }
        return false;
    }

    public byte[] getEncoded() {
        int length = this.f37215a.length;
        int iCeilLog256 = i.ceilLog256(length - 1);
        byte[] bArr = new byte[(length * iCeilLog256) + 4];
        j.I2OSP(length, bArr, 0);
        for (int i10 = 0; i10 < length; i10++) {
            j.I2OSP(this.f37215a[i10], bArr, (i10 * iCeilLog256) + 4, iCeilLog256);
        }
        return bArr;
    }

    public int[] getVector() {
        return h.clone(this.f37215a);
    }

    public int hashCode() {
        return this.f37215a.hashCode();
    }

    public l rightMultiply(l lVar) {
        int length = lVar.f37215a.length;
        int[] iArr = this.f37215a;
        if (length != iArr.length) {
            throw new IllegalArgumentException("length mismatch");
        }
        l lVar2 = new l(iArr.length);
        for (int length2 = this.f37215a.length - 1; length2 >= 0; length2--) {
            lVar2.f37215a[length2] = this.f37215a[lVar.f37215a[length2]];
        }
        return lVar2;
    }

    public String toString() {
        String str = "[" + this.f37215a[0];
        for (int i10 = 1; i10 < this.f37215a.length; i10++) {
            str = str + ", " + this.f37215a[i10];
        }
        return str + "]";
    }

    public l(int[] iArr) {
        if (a(iArr)) {
            this.f37215a = h.clone(iArr);
            return;
        }
        throw new IllegalArgumentException("array is not a permutation vector");
    }

    public l(byte[] bArr) {
        if (bArr.length > 4) {
            int iOS2IP = j.OS2IP(bArr, 0);
            int iCeilLog256 = i.ceilLog256(iOS2IP - 1);
            if (bArr.length == (iOS2IP * iCeilLog256) + 4) {
                this.f37215a = new int[iOS2IP];
                for (int i10 = 0; i10 < iOS2IP; i10++) {
                    this.f37215a[i10] = j.OS2IP(bArr, (i10 * iCeilLog256) + 4, iCeilLog256);
                }
                if (!a(this.f37215a)) {
                    throw new IllegalArgumentException("invalid encoding");
                }
                return;
            }
            throw new IllegalArgumentException("invalid encoding");
        }
        throw new IllegalArgumentException("invalid encoding");
    }

    public l(int i10, SecureRandom secureRandom) {
        if (i10 > 0) {
            this.f37215a = new int[i10];
            int[] iArr = new int[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                iArr[i11] = i11;
            }
            int i12 = i10;
            for (int i13 = 0; i13 < i10; i13++) {
                int iA = p.a(secureRandom, i12);
                i12--;
                this.f37215a[i13] = iArr[iA];
                iArr[iA] = iArr[i12];
            }
            return;
        }
        throw new IllegalArgumentException("invalid length");
    }
}
