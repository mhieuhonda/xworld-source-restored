package com.tapjoy.internal;

import com.google.common.base.Ascii;
import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
public class x8 implements Serializable, Comparable<x8> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final char[] f23399d = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final x8 f23400e = new x8((byte[]) new byte[0].clone());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f23401a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient int f23402b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public transient String f23403c;

    public x8(byte[] bArr) {
        this.f23401a = bArr;
    }

    public String a() {
        byte[] bArr = this.f23401a;
        char[] cArr = new char[bArr.length * 2];
        int i10 = 0;
        for (byte b10 : bArr) {
            int i11 = i10 + 1;
            char[] cArr2 = f23399d;
            cArr[i10] = cArr2[(b10 >> 4) & 15];
            i10 += 2;
            cArr[i11] = cArr2[b10 & Ascii.SI];
        }
        return new String(cArr);
    }

    public int b() {
        return this.f23401a.length;
    }

    public String c() {
        String str = this.f23403c;
        if (str != null) {
            return str;
        }
        String str2 = new String(this.f23401a, j9.f22849a);
        this.f23403c = str2;
        return str2;
    }

    @Override // java.lang.Comparable
    public int compareTo(x8 x8Var) {
        x8 x8Var2 = x8Var;
        int iB = b();
        int iB2 = x8Var2.b();
        int iMin = Math.min(iB, iB2);
        for (int i10 = 0; i10 < iMin; i10++) {
            int iA = a(i10) & 255;
            int iA2 = x8Var2.a(i10) & 255;
            if (iA != iA2) {
                return iA < iA2 ? -1 : 1;
            }
        }
        if (iB == iB2) {
            return 0;
        }
        return iB < iB2 ? -1 : 1;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof x8) {
            x8 x8Var = (x8) obj;
            int iB = x8Var.b();
            byte[] bArr = this.f23401a;
            if (iB == bArr.length && x8Var.a(0, bArr, 0, bArr.length)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i10 = this.f23402b;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = Arrays.hashCode(this.f23401a);
        this.f23402b = iHashCode;
        return iHashCode;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0032, code lost:
    
        r3 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String toString() {
        /*
            Method dump skipped, instruction units count: 213
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tapjoy.internal.x8.toString():java.lang.String");
    }

    public x8 a(int i10, int i11) {
        if (i10 >= 0) {
            byte[] bArr = this.f23401a;
            if (i11 > bArr.length) {
                StringBuilder sbA = w1.a("endIndex > length(");
                sbA.append(this.f23401a.length);
                sbA.append(")");
                throw new IllegalArgumentException(sbA.toString());
            }
            int i12 = i11 - i10;
            if (i12 >= 0) {
                if (i10 == 0 && i11 == bArr.length) {
                    return this;
                }
                byte[] bArr2 = new byte[i12];
                System.arraycopy(bArr, i10, bArr2, 0, i12);
                return new x8(bArr2);
            }
            throw new IllegalArgumentException("endIndex < beginIndex");
        }
        throw new IllegalArgumentException("beginIndex < 0");
    }

    public byte a(int i10) {
        return this.f23401a[i10];
    }

    public void a(u8 u8Var) {
        byte[] bArr = this.f23401a;
        u8Var.a(bArr, 0, bArr.length);
    }

    public boolean a(int i10, byte[] bArr, int i11, int i12) {
        if (i10 < 0) {
            return false;
        }
        byte[] bArr2 = this.f23401a;
        return i10 <= bArr2.length - i12 && i11 >= 0 && i11 <= bArr.length - i12 && j9.a(bArr2, i10, bArr, i11, i12);
    }
}
