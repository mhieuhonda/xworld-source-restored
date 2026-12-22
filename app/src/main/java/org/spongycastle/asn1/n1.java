package org.spongycastle.asn1;

import org.spongycastle.util.Strings;

/* JADX INFO: loaded from: classes7.dex */
public class n1 extends r implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f36628a;

    public n1(byte[] bArr) {
        this.f36628a = bArr;
    }

    public static n1 getInstance(Object obj) {
        if (obj == null || (obj instanceof n1)) {
            return (n1) obj;
        }
        if (!(obj instanceof byte[])) {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
        try {
            return (n1) r.fromByteArray((byte[]) obj);
        } catch (Exception e10) {
            throw new IllegalArgumentException("encoding error in getInstance: " + e10.toString());
        }
    }

    @Override // org.spongycastle.asn1.r
    public boolean asn1Equals(r rVar) {
        if (rVar instanceof n1) {
            return org.spongycastle.util.a.areEqual(this.f36628a, ((n1) rVar).f36628a);
        }
        return false;
    }

    @Override // org.spongycastle.asn1.r
    public int b() {
        return a2.a(this.f36628a.length) + 1 + this.f36628a.length;
    }

    @Override // org.spongycastle.asn1.r
    public void encode(q qVar) {
        qVar.f(26, this.f36628a);
    }

    public byte[] getOctets() {
        return org.spongycastle.util.a.clone(this.f36628a);
    }

    @Override // org.spongycastle.asn1.x
    public String getString() {
        return Strings.fromByteArray(this.f36628a);
    }

    @Override // org.spongycastle.asn1.r, org.spongycastle.asn1.m
    public int hashCode() {
        return org.spongycastle.util.a.hashCode(this.f36628a);
    }

    @Override // org.spongycastle.asn1.r
    public boolean isConstructed() {
        return false;
    }

    public String toString() {
        return getString();
    }

    public n1(String str) {
        this.f36628a = Strings.toByteArray(str);
    }

    public static n1 getInstance(y yVar, boolean z10) {
        r object = yVar.getObject();
        if (!z10 && !(object instanceof n1)) {
            return new n1(o.getInstance(object).getOctets());
        }
        return getInstance(object);
    }
}
