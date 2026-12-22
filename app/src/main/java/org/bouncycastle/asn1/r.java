package org.bouncycastle.asn1;

import org.bouncycastle.util.Strings;

/* JADX INFO: loaded from: classes7.dex */
public abstract class r extends y implements g0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p0 f35060b = new a(r.class, 18);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f35061a;

    public class a extends p0 {
        public a(Class cls, int i10) {
            super(cls, i10);
        }

        @Override // org.bouncycastle.asn1.p0
        public y d(s1 s1Var) {
            return r.h(s1Var.getOctets());
        }
    }

    public r(String str, boolean z10) {
        if (z10 && !isNumericString(str)) {
            throw new IllegalArgumentException("string contains illegal characters");
        }
        this.f35061a = Strings.toByteArray(str);
    }

    public static r getInstance(Object obj) {
        if (obj == null || (obj instanceof r)) {
            return (r) obj;
        }
        if (obj instanceof f) {
            y aSN1Primitive = ((f) obj).toASN1Primitive();
            if (aSN1Primitive instanceof r) {
                return (r) aSN1Primitive;
            }
        }
        if (!(obj instanceof byte[])) {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
        try {
            return (r) f35060b.b((byte[]) obj);
        } catch (Exception e10) {
            throw new IllegalArgumentException("encoding error in getInstance: " + e10.toString());
        }
    }

    public static r h(byte[] bArr) {
        return new r1(bArr, false);
    }

    public static boolean isNumericString(String str) {
        for (int length = str.length() - 1; length >= 0; length--) {
            char cCharAt = str.charAt(length);
            if (cCharAt > 127) {
                return false;
            }
            if (('0' > cCharAt || cCharAt > '9') && cCharAt != ' ') {
                return false;
            }
        }
        return true;
    }

    @Override // org.bouncycastle.asn1.y
    public final boolean b(y yVar) {
        if (yVar instanceof r) {
            return org.bouncycastle.util.a.areEqual(this.f35061a, ((r) yVar).f35061a);
        }
        return false;
    }

    @Override // org.bouncycastle.asn1.y
    public final void c(x xVar, boolean z10) {
        xVar.m(z10, 18, this.f35061a);
    }

    @Override // org.bouncycastle.asn1.y
    public final boolean d() {
        return false;
    }

    @Override // org.bouncycastle.asn1.y
    public final int e(boolean z10) {
        return x.e(z10, this.f35061a.length);
    }

    public final byte[] getOctets() {
        return org.bouncycastle.util.a.clone(this.f35061a);
    }

    @Override // org.bouncycastle.asn1.g0
    public final String getString() {
        return Strings.fromByteArray(this.f35061a);
    }

    @Override // org.bouncycastle.asn1.y, org.bouncycastle.asn1.s
    public final int hashCode() {
        return org.bouncycastle.util.a.hashCode(this.f35061a);
    }

    public String toString() {
        return getString();
    }

    public r(byte[] bArr, boolean z10) {
        this.f35061a = z10 ? org.bouncycastle.util.a.clone(bArr) : bArr;
    }

    public static r getInstance(j0 j0Var, boolean z10) {
        return (r) f35060b.e(j0Var, z10);
    }
}
