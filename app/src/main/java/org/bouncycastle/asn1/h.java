package org.bouncycastle.asn1;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class h extends y {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p0 f35004c = new a(h.class, 10);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final h[] f35005d = new h[12];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f35006a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f35007b;

    public class a extends p0 {
        public a(Class cls, int i10) {
            super(cls, i10);
        }

        @Override // org.bouncycastle.asn1.p0
        public y d(s1 s1Var) {
            return h.h(s1Var.getOctets(), false);
        }
    }

    public h(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("enumerated must be non-negative");
        }
        this.f35006a = BigInteger.valueOf(i10).toByteArray();
        this.f35007b = 0;
    }

    public static h getInstance(Object obj) {
        if (obj == null || (obj instanceof h)) {
            return (h) obj;
        }
        if (!(obj instanceof byte[])) {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
        try {
            return (h) f35004c.b((byte[]) obj);
        } catch (Exception e10) {
            throw new IllegalArgumentException("encoding error in getInstance: " + e10.toString());
        }
    }

    public static h h(byte[] bArr, boolean z10) {
        if (bArr.length > 1) {
            return new h(bArr, z10);
        }
        if (bArr.length == 0) {
            throw new IllegalArgumentException("ENUMERATED has zero length");
        }
        int i10 = bArr[0] & 255;
        h[] hVarArr = f35005d;
        if (i10 >= hVarArr.length) {
            return new h(bArr, z10);
        }
        h hVar = hVarArr[i10];
        if (hVar != null) {
            return hVar;
        }
        h hVar2 = new h(bArr, z10);
        hVarArr[i10] = hVar2;
        return hVar2;
    }

    @Override // org.bouncycastle.asn1.y
    public boolean b(y yVar) {
        if (yVar instanceof h) {
            return org.bouncycastle.util.a.areEqual(this.f35006a, ((h) yVar).f35006a);
        }
        return false;
    }

    @Override // org.bouncycastle.asn1.y
    public void c(x xVar, boolean z10) {
        xVar.m(z10, 10, this.f35006a);
    }

    @Override // org.bouncycastle.asn1.y
    public boolean d() {
        return false;
    }

    @Override // org.bouncycastle.asn1.y
    public int e(boolean z10) {
        return x.e(z10, this.f35006a.length);
    }

    public BigInteger getValue() {
        return new BigInteger(this.f35006a);
    }

    public boolean hasValue(int i10) {
        byte[] bArr = this.f35006a;
        int length = bArr.length;
        int i11 = this.f35007b;
        return length - i11 <= 4 && p.i(bArr, i11, -1) == i10;
    }

    @Override // org.bouncycastle.asn1.y, org.bouncycastle.asn1.s
    public int hashCode() {
        return org.bouncycastle.util.a.hashCode(this.f35006a);
    }

    public int intValueExact() {
        byte[] bArr = this.f35006a;
        int length = bArr.length;
        int i10 = this.f35007b;
        if (length - i10 <= 4) {
            return p.i(bArr, i10, -1);
        }
        throw new ArithmeticException("ASN.1 Enumerated out of int range");
    }

    public h(BigInteger bigInteger) {
        if (bigInteger.signum() < 0) {
            throw new IllegalArgumentException("enumerated must be non-negative");
        }
        this.f35006a = bigInteger.toByteArray();
        this.f35007b = 0;
    }

    public static h getInstance(j0 j0Var, boolean z10) {
        return (h) f35004c.e(j0Var, z10);
    }

    public boolean hasValue(BigInteger bigInteger) {
        return bigInteger != null && p.i(this.f35006a, this.f35007b, -1) == bigInteger.intValue() && getValue().equals(bigInteger);
    }

    public h(byte[] bArr) {
        this(bArr, true);
    }

    public h(byte[] bArr, boolean z10) {
        if (p.j(bArr)) {
            throw new IllegalArgumentException("malformed enumerated");
        }
        if ((bArr[0] & 128) != 0) {
            throw new IllegalArgumentException("enumerated must be non-negative");
        }
        this.f35006a = z10 ? org.bouncycastle.util.a.clone(bArr) : bArr;
        this.f35007b = p.l(bArr);
    }
}
