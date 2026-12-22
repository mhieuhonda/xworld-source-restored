package org.bouncycastle.asn1;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class p extends y {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p0 f35050c = new a(p.class, 2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f35051a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f35052b;

    public class a extends p0 {
        public a(Class cls, int i10) {
            super(cls, i10);
        }

        @Override // org.bouncycastle.asn1.p0
        public y d(s1 s1Var) {
            return p.h(s1Var.getOctets());
        }
    }

    public p(long j10) {
        this.f35051a = BigInteger.valueOf(j10).toByteArray();
        this.f35052b = 0;
    }

    public static p getInstance(Object obj) {
        if (obj == null || (obj instanceof p)) {
            return (p) obj;
        }
        if (!(obj instanceof byte[])) {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
        try {
            return (p) f35050c.b((byte[]) obj);
        } catch (Exception e10) {
            throw new IllegalArgumentException("encoding error in getInstance: " + e10.toString());
        }
    }

    public static p h(byte[] bArr) {
        return new p(bArr, false);
    }

    public static int i(byte[] bArr, int i10, int i11) {
        int length = bArr.length;
        int iMax = Math.max(i10, length - 4);
        int i12 = i11 & bArr[iMax];
        while (true) {
            iMax++;
            if (iMax >= length) {
                return i12;
            }
            i12 = (i12 << 8) | (bArr[iMax] & 255);
        }
    }

    public static boolean j(byte[] bArr) {
        int length = bArr.length;
        if (length != 0) {
            return (length == 1 || bArr[0] != (bArr[1] >> 7) || org.bouncycastle.util.o.isOverrideSet("org.bouncycastle.asn1.allow_unsafe_integer")) ? false : true;
        }
        return true;
    }

    public static long k(byte[] bArr, int i10, int i11) {
        int length = bArr.length;
        int iMax = Math.max(i10, length - 8);
        long j10 = i11 & bArr[iMax];
        while (true) {
            iMax++;
            if (iMax >= length) {
                return j10;
            }
            j10 = (j10 << 8) | ((long) (bArr[iMax] & 255));
        }
    }

    public static int l(byte[] bArr) {
        int length = bArr.length - 1;
        int i10 = 0;
        while (i10 < length) {
            int i11 = i10 + 1;
            if (bArr[i10] != (bArr[i11] >> 7)) {
                break;
            }
            i10 = i11;
        }
        return i10;
    }

    @Override // org.bouncycastle.asn1.y
    public boolean b(y yVar) {
        if (yVar instanceof p) {
            return org.bouncycastle.util.a.areEqual(this.f35051a, ((p) yVar).f35051a);
        }
        return false;
    }

    @Override // org.bouncycastle.asn1.y
    public void c(x xVar, boolean z10) {
        xVar.m(z10, 2, this.f35051a);
    }

    @Override // org.bouncycastle.asn1.y
    public boolean d() {
        return false;
    }

    @Override // org.bouncycastle.asn1.y
    public int e(boolean z10) {
        return x.e(z10, this.f35051a.length);
    }

    public BigInteger getPositiveValue() {
        return new BigInteger(1, this.f35051a);
    }

    public BigInteger getValue() {
        return new BigInteger(this.f35051a);
    }

    public boolean hasValue(int i10) {
        byte[] bArr = this.f35051a;
        int length = bArr.length;
        int i11 = this.f35052b;
        return length - i11 <= 4 && i(bArr, i11, -1) == i10;
    }

    @Override // org.bouncycastle.asn1.y, org.bouncycastle.asn1.s
    public int hashCode() {
        return org.bouncycastle.util.a.hashCode(this.f35051a);
    }

    public int intPositiveValueExact() {
        byte[] bArr = this.f35051a;
        int length = bArr.length;
        int i10 = this.f35052b;
        int i11 = length - i10;
        if (i11 > 4 || (i11 == 4 && (bArr[i10] & 128) != 0)) {
            throw new ArithmeticException("ASN.1 Integer out of positive int range");
        }
        return i(bArr, i10, 255);
    }

    public int intValueExact() {
        byte[] bArr = this.f35051a;
        int length = bArr.length;
        int i10 = this.f35052b;
        if (length - i10 <= 4) {
            return i(bArr, i10, -1);
        }
        throw new ArithmeticException("ASN.1 Integer out of int range");
    }

    public long longValueExact() {
        byte[] bArr = this.f35051a;
        int length = bArr.length;
        int i10 = this.f35052b;
        if (length - i10 <= 8) {
            return k(bArr, i10, -1);
        }
        throw new ArithmeticException("ASN.1 Integer out of long range");
    }

    public String toString() {
        return getValue().toString();
    }

    public p(BigInteger bigInteger) {
        this.f35051a = bigInteger.toByteArray();
        this.f35052b = 0;
    }

    public static p getInstance(j0 j0Var, boolean z10) {
        return (p) f35050c.e(j0Var, z10);
    }

    public boolean hasValue(long j10) {
        byte[] bArr = this.f35051a;
        int length = bArr.length;
        int i10 = this.f35052b;
        return length - i10 <= 8 && k(bArr, i10, -1) == j10;
    }

    public p(byte[] bArr) {
        this(bArr, true);
    }

    public boolean hasValue(BigInteger bigInteger) {
        return bigInteger != null && i(this.f35051a, this.f35052b, -1) == bigInteger.intValue() && getValue().equals(bigInteger);
    }

    public p(byte[] bArr, boolean z10) {
        if (j(bArr)) {
            throw new IllegalArgumentException("malformed integer");
        }
        this.f35051a = z10 ? org.bouncycastle.util.a.clone(bArr) : bArr;
        this.f35052b = l(bArr);
    }
}
