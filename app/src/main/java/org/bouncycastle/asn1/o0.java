package org.bouncycastle.asn1;

/* JADX INFO: loaded from: classes7.dex */
public abstract class o0 extends y implements g0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p0 f35047b = new a(o0.class, 28);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final char[] f35048c = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f35049a;

    public class a extends p0 {
        public a(Class cls, int i10) {
            super(cls, i10);
        }

        @Override // org.bouncycastle.asn1.p0
        public y d(s1 s1Var) {
            return o0.h(s1Var.getOctets());
        }
    }

    public o0(byte[] bArr, boolean z10) {
        this.f35049a = z10 ? org.bouncycastle.util.a.clone(bArr) : bArr;
    }

    public static o0 getInstance(Object obj) {
        if (obj == null || (obj instanceof o0)) {
            return (o0) obj;
        }
        if (obj instanceof f) {
            y aSN1Primitive = ((f) obj).toASN1Primitive();
            if (aSN1Primitive instanceof o0) {
                return (o0) aSN1Primitive;
            }
        }
        if (!(obj instanceof byte[])) {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
        try {
            return (o0) f35047b.b((byte[]) obj);
        } catch (Exception e10) {
            throw new IllegalArgumentException("encoding error getInstance: " + e10.toString());
        }
    }

    public static o0 h(byte[] bArr) {
        return new c2(bArr, false);
    }

    public static void i(StringBuffer stringBuffer, int i10) {
        char[] cArr = f35048c;
        stringBuffer.append(cArr[(i10 >>> 4) & 15]);
        stringBuffer.append(cArr[i10 & 15]);
    }

    public static void j(StringBuffer stringBuffer, int i10) {
        int i11;
        if (i10 < 128) {
            i(stringBuffer, i10);
            return;
        }
        byte[] bArr = new byte[5];
        int i12 = 5;
        while (true) {
            i11 = i12 - 1;
            bArr[i11] = (byte) i10;
            i10 >>>= 8;
            if (i10 == 0) {
                break;
            } else {
                i12 = i11;
            }
        }
        int i13 = i12 - 2;
        bArr[i13] = (byte) ((5 - i11) | 128);
        while (true) {
            int i14 = i13 + 1;
            i(stringBuffer, bArr[i13]);
            if (i14 >= 5) {
                return;
            } else {
                i13 = i14;
            }
        }
    }

    @Override // org.bouncycastle.asn1.y
    public final boolean b(y yVar) {
        if (yVar instanceof o0) {
            return org.bouncycastle.util.a.areEqual(this.f35049a, ((o0) yVar).f35049a);
        }
        return false;
    }

    @Override // org.bouncycastle.asn1.y
    public final void c(x xVar, boolean z10) {
        xVar.m(z10, 28, this.f35049a);
    }

    @Override // org.bouncycastle.asn1.y
    public final boolean d() {
        return false;
    }

    @Override // org.bouncycastle.asn1.y
    public final int e(boolean z10) {
        return x.e(z10, this.f35049a.length);
    }

    public final byte[] getOctets() {
        return org.bouncycastle.util.a.clone(this.f35049a);
    }

    @Override // org.bouncycastle.asn1.g0
    public final String getString() {
        int length = this.f35049a.length;
        StringBuffer stringBuffer = new StringBuffer(((x.d(length) + length) * 2) + 3);
        stringBuffer.append("#1C");
        j(stringBuffer, length);
        for (int i10 = 0; i10 < length; i10++) {
            i(stringBuffer, this.f35049a[i10]);
        }
        return stringBuffer.toString();
    }

    @Override // org.bouncycastle.asn1.y, org.bouncycastle.asn1.s
    public final int hashCode() {
        return org.bouncycastle.util.a.hashCode(this.f35049a);
    }

    public String toString() {
        return getString();
    }

    public static o0 getInstance(j0 j0Var, boolean z10) {
        return (o0) f35047b.e(j0Var, z10);
    }
}
