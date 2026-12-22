package org.spongycastle.asn1;

import j$.util.concurrent.ConcurrentHashMap;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes7.dex */
public class n extends r {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ConcurrentMap f36623c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f36624a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f36625b;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f36626a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final byte[] f36627b;

        public a(byte[] bArr) {
            this.f36626a = org.spongycastle.util.a.hashCode(bArr);
            this.f36627b = bArr;
        }

        public boolean equals(Object obj) {
            if (obj instanceof a) {
                return org.spongycastle.util.a.areEqual(this.f36627b, ((a) obj).f36627b);
            }
            return false;
        }

        public int hashCode() {
            return this.f36626a;
        }
    }

    public n(byte[] bArr) {
        boolean z10;
        StringBuffer stringBuffer = new StringBuffer();
        boolean z11 = true;
        long j10 = 0;
        BigInteger bigIntegerShiftLeft = null;
        for (int i10 = 0; i10 != bArr.length; i10++) {
            byte b10 = bArr[i10];
            if (j10 <= 72057594037927808L) {
                z10 = z11;
                long j11 = j10 + ((long) (b10 & 127));
                if ((b10 & 128) == 0) {
                    if (z10) {
                        if (j11 < 40) {
                            stringBuffer.append('0');
                        } else if (j11 < 80) {
                            stringBuffer.append('1');
                            j11 -= 40;
                        } else {
                            stringBuffer.append('2');
                            j11 -= 80;
                        }
                        z11 = false;
                    } else {
                        z11 = z10;
                    }
                    stringBuffer.append(he.e.EXTENSION_SEPARATOR);
                    stringBuffer.append(j11);
                    j10 = 0;
                } else {
                    j10 = j11 << 7;
                    z11 = z10;
                }
            } else {
                z10 = z11;
                BigInteger bigIntegerOr = (bigIntegerShiftLeft == null ? BigInteger.valueOf(j10) : bigIntegerShiftLeft).or(BigInteger.valueOf(b10 & 127));
                if ((b10 & 128) == 0) {
                    if (z10) {
                        stringBuffer.append('2');
                        bigIntegerOr = bigIntegerOr.subtract(BigInteger.valueOf(80L));
                        z11 = false;
                    } else {
                        z11 = z10;
                    }
                    stringBuffer.append(he.e.EXTENSION_SEPARATOR);
                    stringBuffer.append(bigIntegerOr);
                    j10 = 0;
                    bigIntegerShiftLeft = null;
                } else {
                    bigIntegerShiftLeft = bigIntegerOr.shiftLeft(7);
                    z11 = z10;
                }
            }
        }
        this.f36624a = stringBuffer.toString();
        this.f36625b = org.spongycastle.util.a.clone(bArr);
    }

    public static n f(byte[] bArr) {
        n nVar = (n) f36623c.get(new a(bArr));
        return nVar == null ? new n(bArr) : nVar;
    }

    public static n getInstance(Object obj) {
        if (obj == null || (obj instanceof n)) {
            return (n) obj;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (fVar.toASN1Primitive() instanceof n) {
                return (n) fVar.toASN1Primitive();
            }
        }
        if (!(obj instanceof byte[])) {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
        try {
            return (n) r.fromByteArray((byte[]) obj);
        } catch (IOException e10) {
            throw new IllegalArgumentException("failed to construct object identifier from byte[]: " + e10.getMessage());
        }
    }

    public static boolean h(String str, int i10) {
        boolean z10;
        char cCharAt;
        int length = str.length();
        do {
            z10 = false;
            while (true) {
                length--;
                if (length < i10) {
                    return z10;
                }
                cCharAt = str.charAt(length);
                if ('0' > cCharAt || cCharAt > '9') {
                    break;
                }
                z10 = true;
            }
            if (cCharAt != '.') {
                break;
            }
        } while (z10);
        return false;
    }

    public static boolean i(String str) {
        char cCharAt;
        if (str.length() < 3 || str.charAt(1) != '.' || (cCharAt = str.charAt(0)) < '0' || cCharAt > '2') {
            return false;
        }
        return h(str, 2);
    }

    @Override // org.spongycastle.asn1.r
    public boolean asn1Equals(r rVar) {
        if (rVar == this) {
            return true;
        }
        if (rVar instanceof n) {
            return this.f36624a.equals(((n) rVar).f36624a);
        }
        return false;
    }

    @Override // org.spongycastle.asn1.r
    public int b() {
        int length = g().length;
        return a2.a(length) + 1 + length;
    }

    public n branch(String str) {
        return new n(this, str);
    }

    public final void e(ByteArrayOutputStream byteArrayOutputStream) {
        z1 z1Var = new z1(this.f36624a);
        int i10 = Integer.parseInt(z1Var.nextToken()) * 40;
        String strNextToken = z1Var.nextToken();
        if (strNextToken.length() <= 18) {
            j(byteArrayOutputStream, ((long) i10) + Long.parseLong(strNextToken));
        } else {
            k(byteArrayOutputStream, new BigInteger(strNextToken).add(BigInteger.valueOf(i10)));
        }
        while (z1Var.hasMoreTokens()) {
            String strNextToken2 = z1Var.nextToken();
            if (strNextToken2.length() <= 18) {
                j(byteArrayOutputStream, Long.parseLong(strNextToken2));
            } else {
                k(byteArrayOutputStream, new BigInteger(strNextToken2));
            }
        }
    }

    @Override // org.spongycastle.asn1.r
    public void encode(q qVar) {
        byte[] bArrG = g();
        qVar.write(6);
        qVar.h(bArrG.length);
        qVar.c(bArrG);
    }

    public final synchronized byte[] g() {
        try {
            if (this.f36625b == null) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                e(byteArrayOutputStream);
                this.f36625b = byteArrayOutputStream.toByteArray();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f36625b;
    }

    public String getId() {
        return this.f36624a;
    }

    @Override // org.spongycastle.asn1.r, org.spongycastle.asn1.m
    public int hashCode() {
        return this.f36624a.hashCode();
    }

    public n intern() {
        a aVar = new a(g());
        ConcurrentMap concurrentMap = f36623c;
        n nVar = (n) concurrentMap.get(aVar);
        if (nVar != null) {
            return nVar;
        }
        n nVar2 = (n) concurrentMap.putIfAbsent(aVar, this);
        return nVar2 == null ? this : nVar2;
    }

    @Override // org.spongycastle.asn1.r
    public boolean isConstructed() {
        return false;
    }

    public final void j(ByteArrayOutputStream byteArrayOutputStream, long j10) {
        byte[] bArr = new byte[9];
        int i10 = 8;
        bArr[8] = (byte) (((int) j10) & 127);
        while (j10 >= 128) {
            j10 >>= 7;
            i10--;
            bArr[i10] = (byte) ((((int) j10) & 127) | 128);
        }
        byteArrayOutputStream.write(bArr, i10, 9 - i10);
    }

    public final void k(ByteArrayOutputStream byteArrayOutputStream, BigInteger bigInteger) {
        int iBitLength = (bigInteger.bitLength() + 6) / 7;
        if (iBitLength == 0) {
            byteArrayOutputStream.write(0);
            return;
        }
        byte[] bArr = new byte[iBitLength];
        int i10 = iBitLength - 1;
        for (int i11 = i10; i11 >= 0; i11--) {
            bArr[i11] = (byte) ((bigInteger.intValue() & 127) | 128);
            bigInteger = bigInteger.shiftRight(7);
        }
        bArr[i10] = (byte) (bArr[i10] & 127);
        byteArrayOutputStream.write(bArr, 0, iBitLength);
    }

    public boolean on(n nVar) {
        String id2 = getId();
        String id3 = nVar.getId();
        return id2.length() > id3.length() && id2.charAt(id3.length()) == '.' && id2.startsWith(id3);
    }

    public String toString() {
        return getId();
    }

    public static n getInstance(y yVar, boolean z10) {
        r object = yVar.getObject();
        if (!z10 && !(object instanceof n)) {
            return f(o.getInstance(yVar.getObject()).getOctets());
        }
        return getInstance(object);
    }

    public n(String str) {
        if (str != null) {
            if (i(str)) {
                this.f36624a = str;
                return;
            }
            throw new IllegalArgumentException("string " + str + " not an OID");
        }
        throw new IllegalArgumentException("'identifier' cannot be null");
    }

    public n(n nVar, String str) {
        if (h(str, 0)) {
            this.f36624a = nVar.getId() + v8.a.JWT_DELIMITER + str;
            return;
        }
        throw new IllegalArgumentException("string " + str + " not a valid OID branch");
    }
}
