package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a extends y implements g0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p0 f34957b = new C0500a(a.class, 30);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final char[] f34958a;

    /* JADX INFO: renamed from: org.bouncycastle.asn1.a$a, reason: collision with other inner class name */
    public class C0500a extends p0 {
        public C0500a(Class cls, int i10) {
            super(cls, i10);
        }

        @Override // org.bouncycastle.asn1.p0
        public y d(s1 s1Var) {
            return a.h(s1Var.getOctets());
        }
    }

    public a(String str) {
        if (str == null) {
            throw new NullPointerException("'string' cannot be null");
        }
        this.f34958a = str.toCharArray();
    }

    public static a getInstance(Object obj) {
        if (obj == null || (obj instanceof a)) {
            return (a) obj;
        }
        if (obj instanceof f) {
            y aSN1Primitive = ((f) obj).toASN1Primitive();
            if (aSN1Primitive instanceof a) {
                return (a) aSN1Primitive;
            }
        }
        if (!(obj instanceof byte[])) {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
        try {
            return (a) f34957b.b((byte[]) obj);
        } catch (Exception e10) {
            throw new IllegalArgumentException("encoding error in getInstance: " + e10.toString());
        }
    }

    public static a h(byte[] bArr) {
        return new h1(bArr);
    }

    public static a i(char[] cArr) {
        return new h1(cArr);
    }

    @Override // org.bouncycastle.asn1.y
    public final boolean b(y yVar) {
        if (yVar instanceof a) {
            return org.bouncycastle.util.a.areEqual(this.f34958a, ((a) yVar).f34958a);
        }
        return false;
    }

    @Override // org.bouncycastle.asn1.y
    public final void c(x xVar, boolean z10) throws IOException {
        int length = this.f34958a.length;
        xVar.q(z10, 30);
        xVar.i(length * 2);
        byte[] bArr = new byte[8];
        int i10 = length & (-4);
        int i11 = 0;
        while (i11 < i10) {
            char[] cArr = this.f34958a;
            char c10 = cArr[i11];
            char c11 = cArr[i11 + 1];
            char c12 = cArr[i11 + 2];
            char c13 = cArr[i11 + 3];
            i11 += 4;
            bArr[0] = (byte) (c10 >> '\b');
            bArr[1] = (byte) c10;
            bArr[2] = (byte) (c11 >> '\b');
            bArr[3] = (byte) c11;
            bArr[4] = (byte) (c12 >> '\b');
            bArr[5] = (byte) c12;
            bArr[6] = (byte) (c13 >> '\b');
            bArr[7] = (byte) c13;
            xVar.h(bArr, 0, 8);
        }
        if (i11 < length) {
            int i12 = 0;
            do {
                char c14 = this.f34958a[i11];
                i11++;
                int i13 = i12 + 1;
                bArr[i12] = (byte) (c14 >> '\b');
                i12 += 2;
                bArr[i13] = (byte) c14;
            } while (i11 < length);
            xVar.h(bArr, 0, i12);
        }
    }

    @Override // org.bouncycastle.asn1.y
    public final boolean d() {
        return false;
    }

    @Override // org.bouncycastle.asn1.y
    public final int e(boolean z10) {
        return x.e(z10, this.f34958a.length * 2);
    }

    @Override // org.bouncycastle.asn1.g0
    public final String getString() {
        return new String(this.f34958a);
    }

    @Override // org.bouncycastle.asn1.y, org.bouncycastle.asn1.s
    public final int hashCode() {
        return org.bouncycastle.util.a.hashCode(this.f34958a);
    }

    public String toString() {
        return getString();
    }

    public a(byte[] bArr) {
        if (bArr == null) {
            throw new NullPointerException("'string' cannot be null");
        }
        int length = bArr.length;
        if ((length & 1) != 0) {
            throw new IllegalArgumentException("malformed BMPString encoding encountered");
        }
        int i10 = length / 2;
        char[] cArr = new char[i10];
        for (int i11 = 0; i11 != i10; i11++) {
            int i12 = i11 * 2;
            cArr[i11] = (char) ((bArr[i12 + 1] & 255) | (bArr[i12] << 8));
        }
        this.f34958a = cArr;
    }

    public static a getInstance(j0 j0Var, boolean z10) {
        return (a) f34957b.e(j0Var, z10);
    }

    public a(char[] cArr) {
        if (cArr == null) {
            throw new NullPointerException("'string' cannot be null");
        }
        this.f34958a = cArr;
    }
}
