package org.spongycastle.asn1;

import org.spongycastle.util.Strings;

/* JADX INFO: loaded from: classes7.dex */
public class m1 extends r implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f36622a;

    public m1(byte[] bArr) {
        this.f36622a = org.spongycastle.util.a.clone(bArr);
    }

    public static m1 getInstance(Object obj) {
        if (obj == null || (obj instanceof m1)) {
            return (m1) obj;
        }
        if (!(obj instanceof byte[])) {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
        try {
            return (m1) r.fromByteArray((byte[]) obj);
        } catch (Exception e10) {
            throw new IllegalArgumentException("encoding error in getInstance: " + e10.toString());
        }
    }

    @Override // org.spongycastle.asn1.r
    public boolean asn1Equals(r rVar) {
        if (rVar instanceof m1) {
            return org.spongycastle.util.a.areEqual(this.f36622a, ((m1) rVar).f36622a);
        }
        return false;
    }

    @Override // org.spongycastle.asn1.r
    public int b() {
        return a2.a(this.f36622a.length) + 1 + this.f36622a.length;
    }

    @Override // org.spongycastle.asn1.r
    public void encode(q qVar) {
        qVar.f(21, this.f36622a);
    }

    public byte[] getOctets() {
        return org.spongycastle.util.a.clone(this.f36622a);
    }

    @Override // org.spongycastle.asn1.x
    public String getString() {
        return Strings.fromByteArray(this.f36622a);
    }

    @Override // org.spongycastle.asn1.r, org.spongycastle.asn1.m
    public int hashCode() {
        return org.spongycastle.util.a.hashCode(this.f36622a);
    }

    @Override // org.spongycastle.asn1.r
    public boolean isConstructed() {
        return false;
    }

    public static m1 getInstance(y yVar, boolean z10) {
        r object = yVar.getObject();
        if (!z10 && !(object instanceof m1)) {
            return new m1(((o) object).getOctets());
        }
        return getInstance(object);
    }
}
