package org.spongycastle.asn1;

import org.spongycastle.util.Strings;

/* JADX INFO: loaded from: classes7.dex */
public class h1 extends r implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f36605a;

    public h1(byte[] bArr) {
        this.f36605a = org.spongycastle.util.a.clone(bArr);
    }

    public static h1 getInstance(Object obj) {
        if (obj == null || (obj instanceof h1)) {
            return (h1) obj;
        }
        if (!(obj instanceof byte[])) {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
        try {
            return (h1) r.fromByteArray((byte[]) obj);
        } catch (Exception e10) {
            throw new IllegalArgumentException("encoding error in getInstance: " + e10.toString());
        }
    }

    @Override // org.spongycastle.asn1.r
    public boolean asn1Equals(r rVar) {
        if (rVar instanceof h1) {
            return org.spongycastle.util.a.areEqual(this.f36605a, ((h1) rVar).f36605a);
        }
        return false;
    }

    @Override // org.spongycastle.asn1.r
    public int b() {
        return a2.a(this.f36605a.length) + 1 + this.f36605a.length;
    }

    @Override // org.spongycastle.asn1.r
    public void encode(q qVar) {
        qVar.f(20, this.f36605a);
    }

    public byte[] getOctets() {
        return org.spongycastle.util.a.clone(this.f36605a);
    }

    @Override // org.spongycastle.asn1.x
    public String getString() {
        return Strings.fromByteArray(this.f36605a);
    }

    @Override // org.spongycastle.asn1.r, org.spongycastle.asn1.m
    public int hashCode() {
        return org.spongycastle.util.a.hashCode(this.f36605a);
    }

    @Override // org.spongycastle.asn1.r
    public boolean isConstructed() {
        return false;
    }

    public String toString() {
        return getString();
    }

    public h1(String str) {
        this.f36605a = Strings.toByteArray(str);
    }

    public static h1 getInstance(y yVar, boolean z10) {
        r object = yVar.getObject();
        if (!z10 && !(object instanceof h1)) {
            return new h1(o.getInstance(object).getOctets());
        }
        return getInstance(object);
    }
}
