package org.spongycastle.asn1;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class h extends r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static h[] f36602b = new h[12];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f36603a;

    public h(int i10) {
        this.f36603a = BigInteger.valueOf(i10).toByteArray();
    }

    public static h e(byte[] bArr) {
        if (bArr.length > 1) {
            return new h(bArr);
        }
        if (bArr.length == 0) {
            throw new IllegalArgumentException("ENUMERATED has zero length");
        }
        int i10 = bArr[0] & 255;
        h[] hVarArr = f36602b;
        if (i10 >= hVarArr.length) {
            return new h(org.spongycastle.util.a.clone(bArr));
        }
        h hVar = hVarArr[i10];
        if (hVar != null) {
            return hVar;
        }
        h hVar2 = new h(org.spongycastle.util.a.clone(bArr));
        hVarArr[i10] = hVar2;
        return hVar2;
    }

    public static h getInstance(Object obj) {
        if (obj == null || (obj instanceof h)) {
            return (h) obj;
        }
        if (!(obj instanceof byte[])) {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
        try {
            return (h) r.fromByteArray((byte[]) obj);
        } catch (Exception e10) {
            throw new IllegalArgumentException("encoding error in getInstance: " + e10.toString());
        }
    }

    @Override // org.spongycastle.asn1.r
    public boolean asn1Equals(r rVar) {
        if (rVar instanceof h) {
            return org.spongycastle.util.a.areEqual(this.f36603a, ((h) rVar).f36603a);
        }
        return false;
    }

    @Override // org.spongycastle.asn1.r
    public int b() {
        return a2.a(this.f36603a.length) + 1 + this.f36603a.length;
    }

    @Override // org.spongycastle.asn1.r
    public void encode(q qVar) {
        qVar.f(10, this.f36603a);
    }

    public BigInteger getValue() {
        return new BigInteger(this.f36603a);
    }

    @Override // org.spongycastle.asn1.r, org.spongycastle.asn1.m
    public int hashCode() {
        return org.spongycastle.util.a.hashCode(this.f36603a);
    }

    @Override // org.spongycastle.asn1.r
    public boolean isConstructed() {
        return false;
    }

    public h(BigInteger bigInteger) {
        this.f36603a = bigInteger.toByteArray();
    }

    public h(byte[] bArr) {
        if (!org.spongycastle.util.j.isOverrideSet("org.spongycastle.asn1.allow_unsafe_integer") && k.e(bArr)) {
            throw new IllegalArgumentException("malformed enumerated");
        }
        this.f36603a = org.spongycastle.util.a.clone(bArr);
    }

    public static h getInstance(y yVar, boolean z10) {
        r object = yVar.getObject();
        if (!z10 && !(object instanceof h)) {
            return e(((o) object).getOctets());
        }
        return getInstance(object);
    }
}
