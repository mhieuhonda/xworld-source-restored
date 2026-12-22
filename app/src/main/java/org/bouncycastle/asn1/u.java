package org.bouncycastle.asn1;

import j$.util.concurrent.ConcurrentHashMap;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes7.dex */
public class u extends y {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p0 f35075c = new a(u.class, 6);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ConcurrentMap f35076d = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f35077a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f35078b;

    public class a extends p0 {
        public a(Class cls, int i10) {
            super(cls, i10);
        }

        @Override // org.bouncycastle.asn1.p0
        public y d(s1 s1Var) {
            return u.j(s1Var.getOctets(), false);
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f35079a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final byte[] f35080b;

        public b(byte[] bArr) {
            this.f35079a = org.bouncycastle.util.a.hashCode(bArr);
            this.f35080b = bArr;
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                return org.bouncycastle.util.a.areEqual(this.f35080b, ((b) obj).f35080b);
            }
            return false;
        }

        public int hashCode() {
            return this.f35079a;
        }
    }

    public u(String str) {
        i(str);
        byte[] bArrM = m(str);
        h(bArrM.length);
        this.f35077a = bArrM;
        this.f35078b = str;
    }

    public static u fromContents(byte[] bArr) {
        if (bArr != null) {
            return j(bArr, true);
        }
        throw new NullPointerException("'contents' cannot be null");
    }

    public static u getInstance(Object obj) {
        if (obj == null || (obj instanceof u)) {
            return (u) obj;
        }
        if (obj instanceof f) {
            y aSN1Primitive = ((f) obj).toASN1Primitive();
            if (aSN1Primitive instanceof u) {
                return (u) aSN1Primitive;
            }
        } else if (obj instanceof byte[]) {
            try {
                return (u) f35075c.b((byte[]) obj);
            } catch (IOException e10) {
                throw new IllegalArgumentException("failed to construct object identifier from byte[]: " + e10.getMessage());
            }
        }
        throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
    }

    public static void h(int i10) {
        if (i10 > 4096) {
            throw new IllegalArgumentException("exceeded OID contents length limit");
        }
    }

    public static void i(String str) {
        if (str == null) {
            throw new NullPointerException("'identifier' cannot be null");
        }
        if (str.length() > 16385) {
            throw new IllegalArgumentException("exceeded OID contents length limit");
        }
        if (k(str)) {
            return;
        }
        throw new IllegalArgumentException("string " + str + " not a valid OID");
    }

    public static u j(byte[] bArr, boolean z10) {
        h(bArr.length);
        u uVar = (u) f35076d.get(new b(bArr));
        if (uVar != null) {
            return uVar;
        }
        if (!a0.k(bArr)) {
            throw new IllegalArgumentException("invalid OID contents");
        }
        if (z10) {
            bArr = org.bouncycastle.util.a.clone(bArr);
        }
        return new u(bArr, null);
    }

    public static boolean k(String str) {
        char cCharAt;
        if (str.length() < 3 || str.charAt(1) != '.' || (cCharAt = str.charAt(0)) < '0' || cCharAt > '2' || !a0.l(str, 2)) {
            return false;
        }
        if (cCharAt == '2' || str.length() == 3 || str.charAt(3) == '.') {
            return true;
        }
        return (str.length() == 4 || str.charAt(4) == '.') && str.charAt(2) < '4';
    }

    private static String l(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder();
        boolean z10 = true;
        BigInteger bigIntegerShiftLeft = null;
        long j10 = 0;
        for (int i10 = 0; i10 != bArr.length; i10++) {
            byte b10 = bArr[i10];
            if (j10 <= 72057594037927808L) {
                long j11 = j10 + ((long) (b10 & 127));
                if ((b10 & 128) == 0) {
                    if (z10) {
                        if (j11 < 40) {
                            sb2.append('0');
                        } else if (j11 < 80) {
                            sb2.append('1');
                            j11 -= 40;
                        } else {
                            sb2.append('2');
                            j11 -= 80;
                        }
                        z10 = false;
                    }
                    sb2.append(he.e.EXTENSION_SEPARATOR);
                    sb2.append(j11);
                    j10 = 0;
                } else {
                    j10 = j11 << 7;
                }
            } else {
                if (bigIntegerShiftLeft == null) {
                    bigIntegerShiftLeft = BigInteger.valueOf(j10);
                }
                BigInteger bigIntegerOr = bigIntegerShiftLeft.or(BigInteger.valueOf(b10 & 127));
                if ((b10 & 128) == 0) {
                    if (z10) {
                        sb2.append('2');
                        bigIntegerOr = bigIntegerOr.subtract(BigInteger.valueOf(80L));
                        z10 = false;
                    }
                    sb2.append(he.e.EXTENSION_SEPARATOR);
                    sb2.append(bigIntegerOr);
                    bigIntegerShiftLeft = null;
                    j10 = 0;
                } else {
                    bigIntegerShiftLeft = bigIntegerOr.shiftLeft(7);
                }
            }
        }
        return sb2.toString();
    }

    private static byte[] m(String str) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        x2 x2Var = new x2(str);
        int i10 = Integer.parseInt(x2Var.nextToken()) * 40;
        String strNextToken = x2Var.nextToken();
        if (strNextToken.length() <= 18) {
            a0.o(byteArrayOutputStream, ((long) i10) + Long.parseLong(strNextToken));
        } else {
            a0.p(byteArrayOutputStream, new BigInteger(strNextToken).add(BigInteger.valueOf(i10)));
        }
        while (x2Var.hasMoreTokens()) {
            String strNextToken2 = x2Var.nextToken();
            if (strNextToken2.length() <= 18) {
                a0.o(byteArrayOutputStream, Long.parseLong(strNextToken2));
            } else {
                a0.p(byteArrayOutputStream, new BigInteger(strNextToken2));
            }
        }
        return byteArrayOutputStream.toByteArray();
    }

    public static u tryFromID(String str) {
        if (str == null) {
            throw new NullPointerException("'identifier' cannot be null");
        }
        if (str.length() > 16385 || !k(str)) {
            return null;
        }
        byte[] bArrM = m(str);
        if (bArrM.length <= 4096) {
            return new u(bArrM, str);
        }
        return null;
    }

    @Override // org.bouncycastle.asn1.y
    public boolean b(y yVar) {
        if (this == yVar) {
            return true;
        }
        if (yVar instanceof u) {
            return org.bouncycastle.util.a.areEqual(this.f35077a, ((u) yVar).f35077a);
        }
        return false;
    }

    public u branch(String str) {
        a0.i(str);
        byte[] bArrN = a0.n(str);
        h(this.f35077a.length + bArrN.length);
        return new u(org.bouncycastle.util.a.concatenate(this.f35077a, bArrN), getId() + v8.a.JWT_DELIMITER + str);
    }

    @Override // org.bouncycastle.asn1.y
    public void c(x xVar, boolean z10) {
        xVar.m(z10, 6, this.f35077a);
    }

    @Override // org.bouncycastle.asn1.y
    public boolean d() {
        return false;
    }

    @Override // org.bouncycastle.asn1.y
    public int e(boolean z10) {
        return x.e(z10, this.f35077a.length);
    }

    public synchronized String getId() {
        try {
            if (this.f35078b == null) {
                this.f35078b = l(this.f35077a);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f35078b;
    }

    @Override // org.bouncycastle.asn1.y, org.bouncycastle.asn1.s
    public int hashCode() {
        return org.bouncycastle.util.a.hashCode(this.f35077a);
    }

    public u intern() {
        b bVar = new b(this.f35077a);
        ConcurrentMap concurrentMap = f35076d;
        u uVar = (u) concurrentMap.get(bVar);
        if (uVar != null) {
            return uVar;
        }
        synchronized (concurrentMap) {
            try {
                if (concurrentMap.containsKey(bVar)) {
                    return (u) concurrentMap.get(bVar);
                }
                concurrentMap.put(bVar, this);
                return this;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public boolean on(u uVar) {
        byte[] bArr = this.f35077a;
        byte[] bArr2 = uVar.f35077a;
        int length = bArr2.length;
        return bArr.length > length && org.bouncycastle.util.a.areEqual(bArr, 0, length, bArr2, 0, length);
    }

    public String toString() {
        return getId();
    }

    public u(byte[] bArr, String str) {
        this.f35077a = bArr;
        this.f35078b = str;
    }

    public static u getInstance(j0 j0Var, boolean z10) {
        if (!z10 && !j0Var.o() && j0Var.hasContextTag()) {
            y aSN1Primitive = j0Var.getBaseObject().toASN1Primitive();
            if (!(aSN1Primitive instanceof u)) {
                return fromContents(v.getInstance(aSN1Primitive).getOctets());
            }
        }
        return (u) f35075c.e(j0Var, z10);
    }
}
