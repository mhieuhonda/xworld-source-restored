package org.spongycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public abstract class y extends r implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f36746a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f36747b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f36748c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public f f36749d;

    public y(boolean z10, int i10, f fVar) {
        this.f36748c = true;
        this.f36749d = null;
        if (fVar instanceof e) {
            this.f36748c = true;
        } else {
            this.f36748c = z10;
        }
        this.f36746a = i10;
        if (this.f36748c) {
            this.f36749d = fVar;
        } else {
            fVar.toASN1Primitive();
            this.f36749d = fVar;
        }
    }

    public static y getInstance(y yVar, boolean z10) {
        if (z10) {
            return (y) yVar.getObject();
        }
        throw new IllegalArgumentException("implicitly tagged tagged object");
    }

    @Override // org.spongycastle.asn1.r
    public boolean asn1Equals(r rVar) {
        if (!(rVar instanceof y)) {
            return false;
        }
        y yVar = (y) rVar;
        if (this.f36746a != yVar.f36746a || this.f36747b != yVar.f36747b || this.f36748c != yVar.f36748c) {
            return false;
        }
        f fVar = this.f36749d;
        return fVar == null ? yVar.f36749d == null : fVar.toASN1Primitive().equals(yVar.f36749d.toASN1Primitive());
    }

    @Override // org.spongycastle.asn1.r
    public r c() {
        return new i1(this.f36748c, this.f36746a, this.f36749d);
    }

    @Override // org.spongycastle.asn1.r
    public r d() {
        return new s1(this.f36748c, this.f36746a, this.f36749d);
    }

    @Override // org.spongycastle.asn1.z, org.spongycastle.asn1.u1
    public r getLoadedObject() {
        return toASN1Primitive();
    }

    public r getObject() {
        f fVar = this.f36749d;
        if (fVar != null) {
            return fVar.toASN1Primitive();
        }
        return null;
    }

    @Override // org.spongycastle.asn1.z
    public f getObjectParser(int i10, boolean z10) throws IOException {
        if (i10 == 4) {
            return o.getInstance(this, z10).parser();
        }
        if (i10 == 16) {
            return s.getInstance(this, z10).parser();
        }
        if (i10 == 17) {
            return u.getInstance(this, z10).parser();
        }
        if (z10) {
            return getObject();
        }
        throw new ASN1Exception("implicit tagging not implemented for tag: " + i10);
    }

    @Override // org.spongycastle.asn1.z
    public int getTagNo() {
        return this.f36746a;
    }

    @Override // org.spongycastle.asn1.r, org.spongycastle.asn1.m
    public int hashCode() {
        int i10 = this.f36746a;
        f fVar = this.f36749d;
        return fVar != null ? i10 ^ fVar.hashCode() : i10;
    }

    public boolean isEmpty() {
        return this.f36747b;
    }

    public boolean isExplicit() {
        return this.f36748c;
    }

    public String toString() {
        return "[" + this.f36746a + "]" + this.f36749d;
    }

    public static y getInstance(Object obj) {
        if (obj != null && !(obj instanceof y)) {
            if (obj instanceof byte[]) {
                try {
                    return getInstance(r.fromByteArray((byte[]) obj));
                } catch (IOException e10) {
                    throw new IllegalArgumentException("failed to construct tagged object from byte[]: " + e10.getMessage());
                }
            }
            throw new IllegalArgumentException("unknown object in getInstance: " + obj.getClass().getName());
        }
        return (y) obj;
    }
}
