package org.bouncycastle.asn1;

import org.bouncycastle.util.Strings;

/* JADX INFO: loaded from: classes7.dex */
public abstract class n0 extends y implements g0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p0 f35041b = new a(n0.class, 12);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f35042a;

    public class a extends p0 {
        public a(Class cls, int i10) {
            super(cls, i10);
        }

        @Override // org.bouncycastle.asn1.p0
        public y d(s1 s1Var) {
            return n0.h(s1Var.getOctets());
        }
    }

    public n0(String str) {
        this(Strings.toUTF8ByteArray(str), false);
    }

    public static n0 getInstance(Object obj) {
        if (obj == null || (obj instanceof n0)) {
            return (n0) obj;
        }
        if (obj instanceof f) {
            y aSN1Primitive = ((f) obj).toASN1Primitive();
            if (aSN1Primitive instanceof n0) {
                return (n0) aSN1Primitive;
            }
        }
        if (!(obj instanceof byte[])) {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
        try {
            return (n0) f35041b.b((byte[]) obj);
        } catch (Exception e10) {
            throw new IllegalArgumentException("encoding error in getInstance: " + e10.toString());
        }
    }

    public static n0 h(byte[] bArr) {
        return new b2(bArr, false);
    }

    @Override // org.bouncycastle.asn1.y
    public final boolean b(y yVar) {
        if (yVar instanceof n0) {
            return org.bouncycastle.util.a.areEqual(this.f35042a, ((n0) yVar).f35042a);
        }
        return false;
    }

    @Override // org.bouncycastle.asn1.y
    public final void c(x xVar, boolean z10) {
        xVar.m(z10, 12, this.f35042a);
    }

    @Override // org.bouncycastle.asn1.y
    public final boolean d() {
        return false;
    }

    @Override // org.bouncycastle.asn1.y
    public final int e(boolean z10) {
        return x.e(z10, this.f35042a.length);
    }

    @Override // org.bouncycastle.asn1.g0
    public final String getString() {
        return Strings.fromUTF8ByteArray(this.f35042a);
    }

    @Override // org.bouncycastle.asn1.y, org.bouncycastle.asn1.s
    public final int hashCode() {
        return org.bouncycastle.util.a.hashCode(this.f35042a);
    }

    public String toString() {
        return getString();
    }

    public n0(byte[] bArr, boolean z10) {
        this.f35042a = z10 ? org.bouncycastle.util.a.clone(bArr) : bArr;
    }

    public static n0 getInstance(j0 j0Var, boolean z10) {
        return (n0) f35041b.e(j0Var, z10);
    }
}
