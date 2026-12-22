package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public abstract class j0 extends y implements k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f35020a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f35021b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f35022c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f35023d;

    public j0(int i10, int i11, int i12, f fVar) {
        if (fVar == null) {
            throw new NullPointerException("'obj' cannot be null");
        }
        if (i11 == 0 || (i11 & 192) != i11) {
            throw new IllegalArgumentException("invalid tag class: " + i11);
        }
        this.f35020a = fVar instanceof e ? 1 : i10;
        this.f35021b = i11;
        this.f35022c = i12;
        this.f35023d = fVar;
    }

    public static j0 getInstance(Object obj) {
        if (obj == null || (obj instanceof j0)) {
            return (j0) obj;
        }
        if (obj instanceof f) {
            y aSN1Primitive = ((f) obj).toASN1Primitive();
            if (aSN1Primitive instanceof j0) {
                return (j0) aSN1Primitive;
            }
        } else if (obj instanceof byte[]) {
            try {
                return j(y.fromByteArray((byte[]) obj));
            } catch (IOException e10) {
                throw new IllegalArgumentException("failed to construct tagged object from byte[]: " + e10.getMessage());
            }
        }
        throw new IllegalArgumentException("unknown object in getInstance: " + obj.getClass().getName());
    }

    public static j0 h(Object obj) {
        if (obj != null) {
            return getInstance(obj);
        }
        throw new NullPointerException("'obj' cannot be null");
    }

    public static j0 i(j0 j0Var, boolean z10) {
        if (!z10) {
            throw new IllegalArgumentException("this method not valid for implicitly tagged tagged objects");
        }
        if (j0Var != null) {
            return j0Var;
        }
        throw new NullPointerException("'taggedObject' cannot be null");
    }

    public static j0 j(y yVar) {
        if (yVar instanceof j0) {
            return (j0) yVar;
        }
        throw new IllegalStateException("unexpected object: " + yVar.getClass().getName());
    }

    public static y k(int i10, int i11, g gVar) {
        return gVar.size() == 1 ? new o2(3, i10, i11, gVar.get(0)) : new o2(4, i10, i11, i2.a(gVar));
    }

    public static y l(int i10, int i11, g gVar) {
        return gVar.size() == 1 ? new d1(3, i10, i11, gVar.get(0)) : new d1(4, i10, i11, w0.a(gVar));
    }

    public static y m(int i10, int i11, byte[] bArr) {
        return new o2(4, i10, i11, new s1(bArr));
    }

    @Override // org.bouncycastle.asn1.y
    public final boolean b(y yVar) {
        if (!(yVar instanceof j0)) {
            return false;
        }
        j0 j0Var = (j0) yVar;
        if (this.f35022c != j0Var.f35022c || this.f35021b != j0Var.f35021b) {
            return false;
        }
        if (this.f35020a != j0Var.f35020a && isExplicit() != j0Var.isExplicit()) {
            return false;
        }
        y aSN1Primitive = this.f35023d.toASN1Primitive();
        y aSN1Primitive2 = j0Var.f35023d.toASN1Primitive();
        if (aSN1Primitive == aSN1Primitive2) {
            return true;
        }
        if (isExplicit()) {
            return aSN1Primitive.b(aSN1Primitive2);
        }
        try {
            return org.bouncycastle.util.a.areEqual(getEncoded(), j0Var.getEncoded());
        } catch (IOException unused) {
            return false;
        }
    }

    @Override // org.bouncycastle.asn1.y
    public y f() {
        return new z1(this.f35020a, this.f35021b, this.f35022c, this.f35023d);
    }

    @Override // org.bouncycastle.asn1.y
    public y g() {
        return new o2(this.f35020a, this.f35021b, this.f35022c, this.f35023d);
    }

    public s getBaseObject() {
        f fVar = this.f35023d;
        return fVar instanceof s ? (s) fVar : fVar.toASN1Primitive();
    }

    public y getBaseUniversal(boolean z10, int i10) {
        p0 p0VarA = q0.a(i10);
        if (p0VarA != null) {
            return n(z10, p0VarA);
        }
        throw new IllegalArgumentException("unsupported UNIVERSAL tag number: " + i10);
    }

    public s getExplicitBaseObject() {
        if (!isExplicit()) {
            throw new IllegalStateException("object implicit - explicit expected.");
        }
        f fVar = this.f35023d;
        return fVar instanceof s ? (s) fVar : fVar.toASN1Primitive();
    }

    public j0 getExplicitBaseTagged() {
        if (isExplicit()) {
            return j(this.f35023d.toASN1Primitive());
        }
        throw new IllegalStateException("object implicit - explicit expected.");
    }

    public j0 getImplicitBaseTagged(int i10, int i11) {
        if (i10 == 0 || (i10 & 192) != i10) {
            throw new IllegalArgumentException("invalid base tag class: " + i10);
        }
        int i12 = this.f35020a;
        if (i12 != 1) {
            return i12 != 2 ? q(i10, i11) : r0.b(j(this.f35023d.toASN1Primitive()), i10, i11);
        }
        throw new IllegalStateException("object explicit - implicit expected.");
    }

    @Override // org.bouncycastle.asn1.k0, org.bouncycastle.asn1.r2
    public final y getLoadedObject() {
        return this;
    }

    @Override // org.bouncycastle.asn1.k0
    public int getTagClass() {
        return this.f35021b;
    }

    @Override // org.bouncycastle.asn1.k0
    public int getTagNo() {
        return this.f35022c;
    }

    @Override // org.bouncycastle.asn1.k0
    public boolean hasContextTag() {
        return this.f35021b == 128;
    }

    @Override // org.bouncycastle.asn1.k0
    public boolean hasTag(int i10, int i11) {
        return this.f35021b == i10 && this.f35022c == i11;
    }

    @Override // org.bouncycastle.asn1.k0
    public boolean hasTagClass(int i10) {
        return this.f35021b == i10;
    }

    @Override // org.bouncycastle.asn1.y, org.bouncycastle.asn1.s
    public int hashCode() {
        return (((this.f35021b * 7919) ^ this.f35022c) ^ (isExplicit() ? 15 : 240)) ^ this.f35023d.toASN1Primitive().hashCode();
    }

    public boolean isExplicit() {
        int i10 = this.f35020a;
        return i10 == 1 || i10 == 3;
    }

    public y n(boolean z10, p0 p0Var) {
        if (z10) {
            if (isExplicit()) {
                return p0Var.a(this.f35023d.toASN1Primitive());
            }
            throw new IllegalStateException("object explicit - implicit expected.");
        }
        if (1 == this.f35020a) {
            throw new IllegalStateException("object explicit - implicit expected.");
        }
        y aSN1Primitive = this.f35023d.toASN1Primitive();
        int i10 = this.f35020a;
        return i10 != 3 ? i10 != 4 ? p0Var.a(aSN1Primitive) : aSN1Primitive instanceof b0 ? p0Var.c((b0) aSN1Primitive) : p0Var.d((s1) aSN1Primitive) : p0Var.c(p(aSN1Primitive));
    }

    public boolean o() {
        int i10 = this.f35020a;
        return i10 == 3 || i10 == 4;
    }

    public abstract b0 p(y yVar);

    @Override // org.bouncycastle.asn1.k0
    public f parseBaseUniversal(boolean z10, int i10) throws IOException {
        y baseUniversal = getBaseUniversal(z10, i10);
        return i10 != 3 ? i10 != 4 ? i10 != 16 ? i10 != 17 ? baseUniversal : ((d0) baseUniversal).parser() : ((b0) baseUniversal).parser() : ((v) baseUniversal).parser() : ((b) baseUniversal).parser();
    }

    @Override // org.bouncycastle.asn1.k0
    public f parseExplicitBaseObject() throws IOException {
        return getExplicitBaseObject();
    }

    @Override // org.bouncycastle.asn1.k0
    public k0 parseExplicitBaseTagged() throws IOException {
        return getExplicitBaseTagged();
    }

    @Override // org.bouncycastle.asn1.k0
    public k0 parseImplicitBaseTagged(int i10, int i11) throws IOException {
        return getImplicitBaseTagged(i10, i11);
    }

    public abstract j0 q(int i10, int i11);

    public String toString() {
        return r0.getTagText(this.f35021b, this.f35022c) + this.f35023d;
    }

    public j0(boolean z10, int i10, int i11, f fVar) {
        this(z10 ? 1 : 2, i10, i11, fVar);
    }

    public static j0 getInstance(Object obj, int i10) {
        return r0.d(h(obj), i10);
    }

    @Override // org.bouncycastle.asn1.k0
    public boolean hasContextTag(int i10) {
        return this.f35021b == 128 && this.f35022c == i10;
    }

    public j0(boolean z10, int i10, f fVar) {
        this(z10, 128, i10, fVar);
    }

    public static j0 getInstance(Object obj, int i10, int i11) {
        return r0.b(h(obj), i10, i11);
    }

    public static j0 getInstance(j0 j0Var, int i10, int i11, boolean z10) {
        return r0.getExplicitBaseTagged(i(j0Var, z10), i10, i11);
    }

    public static j0 getInstance(j0 j0Var, int i10, boolean z10) {
        return r0.getExplicitBaseTagged(i(j0Var, z10), i10);
    }

    public static j0 getInstance(j0 j0Var, boolean z10) {
        return r0.getExplicitContextBaseTagged(i(j0Var, z10));
    }
}
