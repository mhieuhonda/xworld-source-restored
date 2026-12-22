package org.bouncycastle.asn1;

import org.bouncycastle.util.Strings;

/* JADX INFO: loaded from: classes7.dex */
public abstract class n extends y implements g0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p0 f35039b = new a(n.class, 22);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f35040a;

    public class a extends p0 {
        public a(Class cls, int i10) {
            super(cls, i10);
        }

        @Override // org.bouncycastle.asn1.p0
        public y d(s1 s1Var) {
            return n.h(s1Var.getOctets());
        }
    }

    public n(String str, boolean z10) {
        if (str == null) {
            throw new NullPointerException("'string' cannot be null");
        }
        if (z10 && !isIA5String(str)) {
            throw new IllegalArgumentException("'string' contains illegal characters");
        }
        this.f35040a = Strings.toByteArray(str);
    }

    public static n getInstance(Object obj) {
        if (obj == null || (obj instanceof n)) {
            return (n) obj;
        }
        if (obj instanceof f) {
            y aSN1Primitive = ((f) obj).toASN1Primitive();
            if (aSN1Primitive instanceof n) {
                return (n) aSN1Primitive;
            }
        }
        if (!(obj instanceof byte[])) {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
        try {
            return (n) f35039b.b((byte[]) obj);
        } catch (Exception e10) {
            throw new IllegalArgumentException("encoding error in getInstance: " + e10.toString());
        }
    }

    public static n h(byte[] bArr) {
        return new p1(bArr, false);
    }

    public static boolean isIA5String(String str) {
        for (int length = str.length() - 1; length >= 0; length--) {
            if (str.charAt(length) > 127) {
                return false;
            }
        }
        return true;
    }

    @Override // org.bouncycastle.asn1.y
    public final boolean b(y yVar) {
        if (yVar instanceof n) {
            return org.bouncycastle.util.a.areEqual(this.f35040a, ((n) yVar).f35040a);
        }
        return false;
    }

    @Override // org.bouncycastle.asn1.y
    public final void c(x xVar, boolean z10) {
        xVar.m(z10, 22, this.f35040a);
    }

    @Override // org.bouncycastle.asn1.y
    public final boolean d() {
        return false;
    }

    @Override // org.bouncycastle.asn1.y
    public final int e(boolean z10) {
        return x.e(z10, this.f35040a.length);
    }

    public final byte[] getOctets() {
        return org.bouncycastle.util.a.clone(this.f35040a);
    }

    @Override // org.bouncycastle.asn1.g0
    public final String getString() {
        return Strings.fromByteArray(this.f35040a);
    }

    @Override // org.bouncycastle.asn1.y, org.bouncycastle.asn1.s
    public final int hashCode() {
        return org.bouncycastle.util.a.hashCode(this.f35040a);
    }

    public String toString() {
        return getString();
    }

    public n(byte[] bArr, boolean z10) {
        this.f35040a = z10 ? org.bouncycastle.util.a.clone(bArr) : bArr;
    }

    public static n getInstance(j0 j0Var, boolean z10) {
        return (n) f35039b.e(j0Var, z10);
    }
}
