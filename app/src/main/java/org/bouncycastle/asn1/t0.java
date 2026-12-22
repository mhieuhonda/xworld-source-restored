package org.bouncycastle.asn1;

import org.bouncycastle.util.Strings;

/* JADX INFO: loaded from: classes7.dex */
public abstract class t0 extends y implements g0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p0 f35070b = new a(t0.class, 26);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f35071a;

    public class a extends p0 {
        public a(Class cls, int i10) {
            super(cls, i10);
        }

        @Override // org.bouncycastle.asn1.p0
        public y d(s1 s1Var) {
            return t0.h(s1Var.getOctets());
        }
    }

    public t0(String str) {
        this.f35071a = Strings.toByteArray(str);
    }

    public static t0 getInstance(Object obj) {
        if (obj == null || (obj instanceof t0)) {
            return (t0) obj;
        }
        if (obj instanceof f) {
            y aSN1Primitive = ((f) obj).toASN1Primitive();
            if (aSN1Primitive instanceof t0) {
                return (t0) aSN1Primitive;
            }
        }
        if (!(obj instanceof byte[])) {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
        try {
            return (t0) f35070b.b((byte[]) obj);
        } catch (Exception e10) {
            throw new IllegalArgumentException("encoding error in getInstance: " + e10.toString());
        }
    }

    public static t0 h(byte[] bArr) {
        return new e2(bArr, false);
    }

    @Override // org.bouncycastle.asn1.y
    public final boolean b(y yVar) {
        if (yVar instanceof t0) {
            return org.bouncycastle.util.a.areEqual(this.f35071a, ((t0) yVar).f35071a);
        }
        return false;
    }

    @Override // org.bouncycastle.asn1.y
    public final void c(x xVar, boolean z10) {
        xVar.m(z10, 26, this.f35071a);
    }

    @Override // org.bouncycastle.asn1.y
    public final boolean d() {
        return false;
    }

    @Override // org.bouncycastle.asn1.y
    public final int e(boolean z10) {
        return x.e(z10, this.f35071a.length);
    }

    public final byte[] getOctets() {
        return org.bouncycastle.util.a.clone(this.f35071a);
    }

    @Override // org.bouncycastle.asn1.g0
    public final String getString() {
        return Strings.fromByteArray(this.f35071a);
    }

    @Override // org.bouncycastle.asn1.y, org.bouncycastle.asn1.s
    public final int hashCode() {
        return org.bouncycastle.util.a.hashCode(this.f35071a);
    }

    public String toString() {
        return getString();
    }

    public t0(byte[] bArr, boolean z10) {
        this.f35071a = z10 ? org.bouncycastle.util.a.clone(bArr) : bArr;
    }

    public static t0 getInstance(j0 j0Var, boolean z10) {
        return (t0) f35070b.e(j0Var, z10);
    }
}
