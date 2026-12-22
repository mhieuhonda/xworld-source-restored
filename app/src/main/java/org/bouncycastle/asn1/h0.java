package org.bouncycastle.asn1;

import org.bouncycastle.util.Strings;

/* JADX INFO: loaded from: classes7.dex */
public abstract class h0 extends y implements g0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p0 f35008b = new a(h0.class, 20);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f35009a;

    public class a extends p0 {
        public a(Class cls, int i10) {
            super(cls, i10);
        }

        @Override // org.bouncycastle.asn1.p0
        public y d(s1 s1Var) {
            return h0.h(s1Var.getOctets());
        }
    }

    public h0(String str) {
        this.f35009a = Strings.toByteArray(str);
    }

    public static h0 getInstance(Object obj) {
        if (obj == null || (obj instanceof h0)) {
            return (h0) obj;
        }
        if (obj instanceof f) {
            y aSN1Primitive = ((f) obj).toASN1Primitive();
            if (aSN1Primitive instanceof h0) {
                return (h0) aSN1Primitive;
            }
        }
        if (!(obj instanceof byte[])) {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
        try {
            return (h0) f35008b.b((byte[]) obj);
        } catch (Exception e10) {
            throw new IllegalArgumentException("encoding error in getInstance: " + e10.toString());
        }
    }

    public static h0 h(byte[] bArr) {
        return new y1(bArr, false);
    }

    @Override // org.bouncycastle.asn1.y
    public final boolean b(y yVar) {
        if (yVar instanceof h0) {
            return org.bouncycastle.util.a.areEqual(this.f35009a, ((h0) yVar).f35009a);
        }
        return false;
    }

    @Override // org.bouncycastle.asn1.y
    public final void c(x xVar, boolean z10) {
        xVar.m(z10, 20, this.f35009a);
    }

    @Override // org.bouncycastle.asn1.y
    public final boolean d() {
        return false;
    }

    @Override // org.bouncycastle.asn1.y
    public final int e(boolean z10) {
        return x.e(z10, this.f35009a.length);
    }

    public final byte[] getOctets() {
        return org.bouncycastle.util.a.clone(this.f35009a);
    }

    @Override // org.bouncycastle.asn1.g0
    public final String getString() {
        return Strings.fromByteArray(this.f35009a);
    }

    @Override // org.bouncycastle.asn1.y, org.bouncycastle.asn1.s
    public final int hashCode() {
        return org.bouncycastle.util.a.hashCode(this.f35009a);
    }

    public String toString() {
        return getString();
    }

    public h0(byte[] bArr, boolean z10) {
        this.f35009a = z10 ? org.bouncycastle.util.a.clone(bArr) : bArr;
    }

    public static h0 getInstance(j0 j0Var, boolean z10) {
        return (h0) f35008b.e(j0Var, z10);
    }
}
