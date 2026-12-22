package com.tapjoy.internal;

import java.io.EOFException;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes6.dex */
public final class u8 implements w8, v8, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d9 f23244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f23245b;

    @Override // com.tapjoy.internal.w8
    public long b() {
        long jF;
        long j10 = this.f23245b;
        if (j10 < 8) {
            StringBuilder sbA = w1.a("size < 8: ");
            sbA.append(this.f23245b);
            throw new IllegalStateException(sbA.toString());
        }
        d9 d9Var = this.f23244a;
        int i10 = d9Var.f22552b;
        int i11 = d9Var.f22553c;
        if (i11 - i10 < 8) {
            jF = ((((long) f()) & 4294967295L) << 32) | (4294967295L & ((long) f()));
        } else {
            byte[] bArr = d9Var.f22551a;
            int i12 = i10 + 7;
            long j11 = ((((long) bArr[i10 + 1]) & 255) << 48) | ((((long) bArr[i10]) & 255) << 56) | ((((long) bArr[i10 + 2]) & 255) << 40) | ((((long) bArr[i10 + 3]) & 255) << 32) | ((((long) bArr[i10 + 4]) & 255) << 24) | ((((long) bArr[i10 + 5]) & 255) << 16) | ((((long) bArr[i10 + 6]) & 255) << 8);
            int i13 = i10 + 8;
            long j12 = j11 | (((long) bArr[i12]) & 255);
            this.f23245b = j10 - 8;
            if (i13 == i11) {
                this.f23244a = d9Var.a();
                e9.a(d9Var);
            } else {
                d9Var.f22552b = i13;
            }
            jF = j12;
        }
        return j9.a(jF);
    }

    @Override // com.tapjoy.internal.w8
    public boolean c() {
        return this.f23245b == 0;
    }

    @Override // com.tapjoy.internal.h9, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // com.tapjoy.internal.w8
    public void d(long j10) throws EOFException {
        if (this.f23245b < j10) {
            throw new EOFException();
        }
    }

    public byte[] e() {
        try {
            return e(this.f23245b);
        } catch (EOFException e10) {
            throw new AssertionError(e10);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u8)) {
            return false;
        }
        u8 u8Var = (u8) obj;
        long j10 = this.f23245b;
        if (j10 != u8Var.f23245b) {
            return false;
        }
        long j11 = 0;
        if (j10 == 0) {
            return true;
        }
        d9 d9Var = this.f23244a;
        d9 d9Var2 = u8Var.f23244a;
        int i10 = d9Var.f22552b;
        int i11 = d9Var2.f22552b;
        while (j11 < this.f23245b) {
            long jMin = Math.min(d9Var.f22553c - i10, d9Var2.f22553c - i11);
            int i12 = 0;
            while (i12 < jMin) {
                int i13 = i10 + 1;
                int i14 = i11 + 1;
                if (d9Var.f22551a[i10] != d9Var2.f22551a[i11]) {
                    return false;
                }
                i12++;
                i10 = i13;
                i11 = i14;
            }
            if (i10 == d9Var.f22553c) {
                d9Var = d9Var.f22556f;
                i10 = d9Var.f22552b;
            }
            if (i11 == d9Var2.f22553c) {
                d9Var2 = d9Var2.f22556f;
                i11 = d9Var2.f22552b;
            }
            j11 += jMin;
        }
        return true;
    }

    public int f() {
        long j10 = this.f23245b;
        if (j10 < 4) {
            StringBuilder sbA = w1.a("size < 4: ");
            sbA.append(this.f23245b);
            throw new IllegalStateException(sbA.toString());
        }
        d9 d9Var = this.f23244a;
        int i10 = d9Var.f22552b;
        int i11 = d9Var.f22553c;
        if (i11 - i10 < 4) {
            return ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8) | (readByte() & 255);
        }
        byte[] bArr = d9Var.f22551a;
        int i12 = ((bArr[i10 + 1] & 255) << 16) | ((bArr[i10] & 255) << 24);
        int i13 = i10 + 3;
        int i14 = i12 | ((bArr[i10 + 2] & 255) << 8);
        int i15 = i10 + 4;
        int i16 = (bArr[i13] & 255) | i14;
        this.f23245b = j10 - 4;
        if (i15 != i11) {
            d9Var.f22552b = i15;
            return i16;
        }
        this.f23244a = d9Var.a();
        e9.a(d9Var);
        return i16;
    }

    @Override // com.tapjoy.internal.g9, java.io.Flushable
    public void flush() {
    }

    public long g() {
        return this.f23245b;
    }

    public int hashCode() {
        d9 d9Var = this.f23244a;
        if (d9Var == null) {
            return 0;
        }
        int i10 = 1;
        do {
            int i11 = d9Var.f22553c;
            for (int i12 = d9Var.f22552b; i12 < i11; i12++) {
                i10 = (i10 * 31) + d9Var.f22551a[i12];
            }
            d9Var = d9Var.f22556f;
        } while (d9Var != this.f23244a);
        return i10;
    }

    @Override // com.tapjoy.internal.w8
    public byte readByte() {
        long j10 = this.f23245b;
        if (j10 == 0) {
            throw new IllegalStateException("size == 0");
        }
        d9 d9Var = this.f23244a;
        int i10 = d9Var.f22552b;
        int i11 = d9Var.f22553c;
        int i12 = i10 + 1;
        byte b10 = d9Var.f22551a[i10];
        this.f23245b = j10 - 1;
        if (i12 != i11) {
            d9Var.f22552b = i12;
            return b10;
        }
        this.f23244a = d9Var.a();
        e9.a(d9Var);
        return b10;
    }

    @Override // com.tapjoy.internal.w8
    public void skip(long j10) throws EOFException {
        while (j10 > 0) {
            if (this.f23244a == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j10, r0.f22553c - r0.f22552b);
            long j11 = iMin;
            this.f23245b -= j11;
            j10 -= j11;
            d9 d9Var = this.f23244a;
            int i10 = d9Var.f22552b + iMin;
            d9Var.f22552b = i10;
            if (i10 == d9Var.f22553c) {
                this.f23244a = d9Var.a();
                e9.a(d9Var);
            }
        }
    }

    public String toString() {
        long j10 = this.f23245b;
        if (j10 <= 2147483647L) {
            int i10 = (int) j10;
            return (i10 == 0 ? x8.f23400e : new f9(this, i10)).toString();
        }
        StringBuilder sbA = w1.a("size > Integer.MAX_VALUE: ");
        sbA.append(this.f23245b);
        throw new IllegalArgumentException(sbA.toString());
    }

    @Override // com.tapjoy.internal.w8
    public String c(long j10) {
        Charset charset = j9.f22849a;
        j9.a(this.f23245b, 0L, j10);
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        if (j10 > 2147483647L) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + j10);
        }
        if (j10 == 0) {
            return "";
        }
        d9 d9Var = this.f23244a;
        int i10 = d9Var.f22552b;
        if (((long) i10) + j10 > d9Var.f22553c) {
            return new String(e(j10), charset);
        }
        String str = new String(d9Var.f22551a, i10, (int) j10, charset);
        int i11 = (int) (((long) d9Var.f22552b) + j10);
        d9Var.f22552b = i11;
        this.f23245b -= j10;
        if (i11 == d9Var.f22553c) {
            this.f23244a = d9Var.a();
            e9.a(d9Var);
        }
        return str;
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public u8 m4367clone() {
        u8 u8Var = new u8();
        if (this.f23245b == 0) {
            return u8Var;
        }
        d9 d9Var = new d9(this.f23244a);
        u8Var.f23244a = d9Var;
        d9Var.f22557g = d9Var;
        d9Var.f22556f = d9Var;
        for (d9 d9Var2 = this.f23244a.f22556f; d9Var2 != this.f23244a; d9Var2 = d9Var2.f22556f) {
            u8Var.f23244a.f22557g.a(new d9(d9Var2));
        }
        u8Var.f23245b = this.f23245b;
        return u8Var;
    }

    public void d() {
        try {
            skip(this.f23245b);
        } catch (EOFException e10) {
            throw new AssertionError(e10);
        }
    }

    @Override // com.tapjoy.internal.v8
    public u8 writeByte(int i10) {
        d9 d9VarB = b(1);
        byte[] bArr = d9VarB.f22551a;
        int i11 = d9VarB.f22553c;
        d9VarB.f22553c = i11 + 1;
        bArr[i11] = (byte) i10;
        this.f23245b++;
        return this;
    }

    public byte[] e(long j10) throws EOFException {
        int iMin;
        j9.a(this.f23245b, 0L, j10);
        if (j10 <= 2147483647L) {
            int i10 = (int) j10;
            byte[] bArr = new byte[i10];
            int i11 = 0;
            while (i11 < i10) {
                int i12 = i10 - i11;
                j9.a(i10, i11, i12);
                d9 d9Var = this.f23244a;
                if (d9Var == null) {
                    iMin = -1;
                } else {
                    iMin = Math.min(i12, d9Var.f22553c - d9Var.f22552b);
                    System.arraycopy(d9Var.f22551a, d9Var.f22552b, bArr, i11, iMin);
                    int i13 = d9Var.f22552b + iMin;
                    d9Var.f22552b = i13;
                    this.f23245b -= (long) iMin;
                    if (i13 == d9Var.f22553c) {
                        this.f23244a = d9Var.a();
                        e9.a(d9Var);
                    }
                }
                if (iMin == -1) {
                    throw new EOFException();
                }
                i11 += iMin;
            }
            return bArr;
        }
        throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + j10);
    }

    @Override // com.tapjoy.internal.w8
    public int a() {
        return j9.a(f());
    }

    @Override // com.tapjoy.internal.v8
    public u8 a(x8 x8Var) {
        if (x8Var != null) {
            x8Var.a(this);
            return this;
        }
        throw new IllegalArgumentException("byteString == null");
    }

    @Override // com.tapjoy.internal.v8
    public v8 a(x8 x8Var) {
        if (x8Var != null) {
            x8Var.a(this);
            return this;
        }
        throw new IllegalArgumentException("byteString == null");
    }

    @Override // com.tapjoy.internal.v8
    public u8 a(String str) {
        char cCharAt;
        int length = str.length();
        if (length >= 0) {
            if (length > str.length()) {
                throw new IllegalArgumentException("endIndex > string.length: " + length + " > " + str.length());
            }
            int i10 = 0;
            while (i10 < length) {
                char cCharAt2 = str.charAt(i10);
                if (cCharAt2 < 128) {
                    d9 d9VarB = b(1);
                    byte[] bArr = d9VarB.f22551a;
                    int i11 = d9VarB.f22553c - i10;
                    int iMin = Math.min(length, 8192 - i11);
                    int i12 = i10 + 1;
                    bArr[i10 + i11] = (byte) cCharAt2;
                    while (true) {
                        i10 = i12;
                        if (i10 >= iMin || (cCharAt = str.charAt(i10)) >= 128) {
                            break;
                        }
                        i12 = i10 + 1;
                        bArr[i10 + i11] = (byte) cCharAt;
                    }
                    int i13 = d9VarB.f22553c;
                    int i14 = (i11 + i10) - i13;
                    d9VarB.f22553c = i13 + i14;
                    this.f23245b += (long) i14;
                } else {
                    if (cCharAt2 < 2048) {
                        writeByte((cCharAt2 >> 6) | 192);
                        writeByte((cCharAt2 & '?') | 128);
                    } else if (cCharAt2 >= 55296 && cCharAt2 <= 57343) {
                        int i15 = i10 + 1;
                        char cCharAt3 = i15 < length ? str.charAt(i15) : (char) 0;
                        if (cCharAt2 <= 56319 && cCharAt3 >= 56320 && cCharAt3 <= 57343) {
                            int i16 = (((cCharAt2 & 10239) << 10) | (9215 & cCharAt3)) + 65536;
                            writeByte((i16 >> 18) | 240);
                            writeByte(((i16 >> 12) & 63) | 128);
                            writeByte(((i16 >> 6) & 63) | 128);
                            writeByte((i16 & 63) | 128);
                            i10 += 2;
                        } else {
                            writeByte(63);
                            i10 = i15;
                        }
                    } else {
                        writeByte((cCharAt2 >> '\f') | 224);
                        writeByte(((cCharAt2 >> 6) & 63) | 128);
                        writeByte((cCharAt2 & '?') | 128);
                    }
                    i10++;
                }
            }
            return this;
        }
        throw new IllegalArgumentException("endIndex < beginIndex: " + length + " < 0");
    }

    @Override // com.tapjoy.internal.w8
    public x8 b(long j10) {
        return new x8(e(j10));
    }

    public d9 b(int i10) {
        if (i10 >= 1 && i10 <= 8192) {
            d9 d9Var = this.f23244a;
            if (d9Var == null) {
                d9 d9VarA = e9.a();
                this.f23244a = d9VarA;
                d9VarA.f22557g = d9VarA;
                d9VarA.f22556f = d9VarA;
                return d9VarA;
            }
            d9 d9Var2 = d9Var.f22557g;
            return (d9Var2.f22553c + i10 > 8192 || !d9Var2.f22555e) ? d9Var2.a(e9.a()) : d9Var2;
        }
        throw new IllegalArgumentException();
    }

    @Override // com.tapjoy.internal.h9
    public long b(u8 u8Var, long j10) {
        if (u8Var == null) {
            throw new IllegalArgumentException("sink == null");
        }
        if (j10 >= 0) {
            long j11 = this.f23245b;
            if (j11 == 0) {
                return -1L;
            }
            if (j10 > j11) {
                j10 = j11;
            }
            u8Var.a(this, j10);
            return j10;
        }
        throw new IllegalArgumentException("byteCount < 0: " + j10);
    }

    public u8 a(byte[] bArr, int i10, int i11) {
        if (bArr != null) {
            long j10 = i11;
            j9.a(bArr.length, i10, j10);
            int i12 = i11 + i10;
            while (i10 < i12) {
                d9 d9VarB = b(1);
                int iMin = Math.min(i12 - i10, 8192 - d9VarB.f22553c);
                System.arraycopy(bArr, i10, d9VarB.f22551a, d9VarB.f22553c, iMin);
                i10 += iMin;
                d9VarB.f22553c += iMin;
            }
            this.f23245b += j10;
            return this;
        }
        throw new IllegalArgumentException("source == null");
    }

    @Override // com.tapjoy.internal.v8
    public u8 a(int i10) {
        int iA = j9.a(i10);
        d9 d9VarB = b(4);
        byte[] bArr = d9VarB.f22551a;
        int i11 = d9VarB.f22553c;
        bArr[i11] = (byte) ((iA >>> 24) & 255);
        bArr[i11 + 1] = (byte) ((iA >>> 16) & 255);
        bArr[i11 + 2] = (byte) ((iA >>> 8) & 255);
        bArr[i11 + 3] = (byte) (iA & 255);
        d9VarB.f22553c = i11 + 4;
        this.f23245b += 4;
        return this;
    }

    @Override // com.tapjoy.internal.v8
    public u8 a(long j10) {
        long jA = j9.a(j10);
        d9 d9VarB = b(8);
        byte[] bArr = d9VarB.f22551a;
        int i10 = d9VarB.f22553c;
        bArr[i10] = (byte) ((jA >>> 56) & 255);
        bArr[i10 + 1] = (byte) ((jA >>> 48) & 255);
        bArr[i10 + 2] = (byte) ((jA >>> 40) & 255);
        bArr[i10 + 3] = (byte) ((jA >>> 32) & 255);
        bArr[i10 + 4] = (byte) ((jA >>> 24) & 255);
        bArr[i10 + 5] = (byte) ((jA >>> 16) & 255);
        bArr[i10 + 6] = (byte) ((jA >>> 8) & 255);
        bArr[i10 + 7] = (byte) (jA & 255);
        d9VarB.f22553c = i10 + 8;
        this.f23245b += 8;
        return this;
    }

    @Override // com.tapjoy.internal.g9
    public void a(u8 u8Var, long j10) {
        if (u8Var == null) {
            throw new IllegalArgumentException("source == null");
        }
        if (u8Var != this) {
            j9.a(u8Var.f23245b, 0L, j10);
            while (j10 > 0) {
                d9 d9Var = u8Var.f23244a;
                if (j10 < d9Var.f22553c - d9Var.f22552b) {
                    d9 d9Var2 = this.f23244a;
                    d9 d9Var3 = d9Var2 != null ? d9Var2.f22557g : null;
                    if (d9Var3 != null && d9Var3.f22555e) {
                        if ((((long) d9Var3.f22553c) + j10) - ((long) (d9Var3.f22554d ? 0 : d9Var3.f22552b)) <= 8192) {
                            d9Var.a(d9Var3, (int) j10);
                            u8Var.f23245b -= j10;
                            this.f23245b += j10;
                            return;
                        }
                    }
                    u8Var.f23244a = d9Var.a((int) j10);
                }
                d9 d9Var4 = u8Var.f23244a;
                long j11 = d9Var4.f22553c - d9Var4.f22552b;
                u8Var.f23244a = d9Var4.a();
                d9 d9Var5 = this.f23244a;
                if (d9Var5 == null) {
                    this.f23244a = d9Var4;
                    d9Var4.f22557g = d9Var4;
                    d9Var4.f22556f = d9Var4;
                } else {
                    d9 d9VarA = d9Var5.f22557g.a(d9Var4);
                    d9 d9Var6 = d9VarA.f22557g;
                    if (d9Var6 != d9VarA) {
                        if (d9Var6.f22555e) {
                            int i10 = d9VarA.f22553c - d9VarA.f22552b;
                            if (i10 <= (8192 - d9Var6.f22553c) + (d9Var6.f22554d ? 0 : d9Var6.f22552b)) {
                                d9VarA.a(d9Var6, i10);
                                d9VarA.a();
                                e9.a(d9VarA);
                            }
                        }
                    } else {
                        throw new IllegalStateException();
                    }
                }
                u8Var.f23245b -= j11;
                this.f23245b += j11;
                j10 -= j11;
            }
            return;
        }
        throw new IllegalArgumentException("source == this");
    }
}
