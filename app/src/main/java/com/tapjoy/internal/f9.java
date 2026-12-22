package com.tapjoy.internal;

import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
public final class f9 extends x8 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient byte[][] f22677f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final transient int[] f22678g;

    public f9(u8 u8Var, int i10) {
        super(null);
        j9.a(u8Var.f23245b, 0L, i10);
        d9 d9Var = u8Var.f23244a;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i12 < i10) {
            int i14 = d9Var.f22553c;
            int i15 = d9Var.f22552b;
            if (i14 == i15) {
                throw new AssertionError("s.limit == s.pos");
            }
            i12 += i14 - i15;
            i13++;
            d9Var = d9Var.f22556f;
        }
        this.f22677f = new byte[i13][];
        this.f22678g = new int[i13 * 2];
        d9 d9Var2 = u8Var.f23244a;
        int i16 = 0;
        while (i11 < i10) {
            byte[][] bArr = this.f22677f;
            bArr[i16] = d9Var2.f22551a;
            int i17 = d9Var2.f22553c;
            int i18 = d9Var2.f22552b;
            int i19 = (i17 - i18) + i11;
            i11 = i19 > i10 ? i10 : i19;
            int[] iArr = this.f22678g;
            iArr[i16] = i11;
            iArr[bArr.length + i16] = i18;
            d9Var2.f22554d = true;
            i16++;
            d9Var2 = d9Var2.f22556f;
        }
    }

    @Override // com.tapjoy.internal.x8
    public String a() {
        return d().a();
    }

    public final int b(int i10) {
        int iBinarySearch = Arrays.binarySearch(this.f22678g, 0, this.f22677f.length, i10 + 1);
        return iBinarySearch >= 0 ? iBinarySearch : ~iBinarySearch;
    }

    @Override // com.tapjoy.internal.x8
    public String c() {
        return d().c();
    }

    public final x8 d() {
        int[] iArr = this.f22678g;
        byte[][] bArr = this.f22677f;
        byte[] bArr2 = new byte[iArr[bArr.length - 1]];
        int length = bArr.length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            int[] iArr2 = this.f22678g;
            int i12 = iArr2[length + i10];
            int i13 = iArr2[i10];
            System.arraycopy(this.f22677f[i10], i12, bArr2, i11, i13 - i11);
            i10++;
            i11 = i13;
        }
        return new x8(bArr2);
    }

    @Override // com.tapjoy.internal.x8
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof x8) {
            x8 x8Var = (x8) obj;
            if (x8Var.b() == b()) {
                int iB = b();
                if (b() - iB >= 0) {
                    int iB2 = b(0);
                    int i10 = 0;
                    int i11 = 0;
                    while (iB > 0) {
                        int i12 = iB2 == 0 ? 0 : this.f22678g[iB2 - 1];
                        int iMin = Math.min(iB, ((this.f22678g[iB2] - i12) + i12) - i11);
                        int[] iArr = this.f22678g;
                        byte[][] bArr = this.f22677f;
                        if (x8Var.a(i10, bArr[iB2], (i11 - i12) + iArr[bArr.length + iB2], iMin)) {
                            i11 += iMin;
                            i10 += iMin;
                            iB -= iMin;
                            iB2++;
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.tapjoy.internal.x8
    public int hashCode() {
        int i10 = this.f23402b;
        if (i10 != 0) {
            return i10;
        }
        int length = this.f22677f.length;
        int i11 = 0;
        int i12 = 1;
        int i13 = 0;
        while (i11 < length) {
            byte[] bArr = this.f22677f[i11];
            int[] iArr = this.f22678g;
            int i14 = iArr[length + i11];
            int i15 = iArr[i11];
            int i16 = (i15 - i13) + i14;
            while (i14 < i16) {
                i12 = (i12 * 31) + bArr[i14];
                i14++;
            }
            i11++;
            i13 = i15;
        }
        this.f23402b = i12;
        return i12;
    }

    @Override // com.tapjoy.internal.x8
    public String toString() {
        return d().toString();
    }

    @Override // com.tapjoy.internal.x8
    public x8 a(int i10, int i11) {
        return d().a(i10, i11);
    }

    @Override // com.tapjoy.internal.x8
    public int b() {
        return this.f22678g[this.f22677f.length - 1];
    }

    @Override // com.tapjoy.internal.x8
    public byte a(int i10) {
        j9.a(this.f22678g[this.f22677f.length - 1], i10, 1L);
        int iB = b(i10);
        int i11 = iB == 0 ? 0 : this.f22678g[iB - 1];
        int[] iArr = this.f22678g;
        byte[][] bArr = this.f22677f;
        return bArr[iB][(i10 - i11) + iArr[bArr.length + iB]];
    }

    @Override // com.tapjoy.internal.x8
    public void a(u8 u8Var) {
        int length = this.f22677f.length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            int[] iArr = this.f22678g;
            int i12 = iArr[length + i10];
            int i13 = iArr[i10];
            d9 d9Var = new d9(this.f22677f[i10], i12, (i12 + i13) - i11);
            d9 d9Var2 = u8Var.f23244a;
            if (d9Var2 == null) {
                d9Var.f22557g = d9Var;
                d9Var.f22556f = d9Var;
                u8Var.f23244a = d9Var;
            } else {
                d9Var2.f22557g.a(d9Var);
            }
            i10++;
            i11 = i13;
        }
        u8Var.f23245b += (long) i11;
    }

    @Override // com.tapjoy.internal.x8
    public boolean a(int i10, byte[] bArr, int i11, int i12) {
        if (i10 < 0 || i10 > b() - i12 || i11 < 0 || i11 > bArr.length - i12) {
            return false;
        }
        int iB = b(i10);
        while (i12 > 0) {
            int i13 = iB == 0 ? 0 : this.f22678g[iB - 1];
            int iMin = Math.min(i12, ((this.f22678g[iB] - i13) + i13) - i10);
            int[] iArr = this.f22678g;
            byte[][] bArr2 = this.f22677f;
            if (!j9.a(bArr2[iB], (i10 - i13) + iArr[bArr2.length + iB], bArr, i11, iMin)) {
                return false;
            }
            i10 += iMin;
            i11 += iMin;
            i12 -= iMin;
            iB++;
        }
        return true;
    }
}
