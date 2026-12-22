package org.spongycastle.asn1;

import org.spongycastle.util.Strings;

/* JADX INFO: loaded from: classes7.dex */
public class t0 extends r implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f36649a;

    public t0(byte[] bArr) {
        this.f36649a = bArr;
    }

    public static t0 getInstance(Object obj) {
        if (obj == null || (obj instanceof t0)) {
            return (t0) obj;
        }
        if (!(obj instanceof byte[])) {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
        try {
            return (t0) r.fromByteArray((byte[]) obj);
        } catch (Exception e10) {
            throw new IllegalArgumentException("encoding error in getInstance: " + e10.toString());
        }
    }

    @Override // org.spongycastle.asn1.r
    public boolean asn1Equals(r rVar) {
        if (rVar instanceof t0) {
            return org.spongycastle.util.a.areEqual(this.f36649a, ((t0) rVar).f36649a);
        }
        return false;
    }

    @Override // org.spongycastle.asn1.r
    public int b() {
        return a2.a(this.f36649a.length) + 1 + this.f36649a.length;
    }

    @Override // org.spongycastle.asn1.r
    public void encode(q qVar) {
        qVar.f(27, this.f36649a);
    }

    public byte[] getOctets() {
        return org.spongycastle.util.a.clone(this.f36649a);
    }

    @Override // org.spongycastle.asn1.x
    public String getString() {
        return Strings.fromByteArray(this.f36649a);
    }

    @Override // org.spongycastle.asn1.r, org.spongycastle.asn1.m
    public int hashCode() {
        return org.spongycastle.util.a.hashCode(this.f36649a);
    }

    @Override // org.spongycastle.asn1.r
    public boolean isConstructed() {
        return false;
    }

    public String toString() {
        return getString();
    }

    public t0(String str) {
        this.f36649a = Strings.toByteArray(str);
    }

    public static t0 getInstance(y yVar, boolean z10) {
        r object = yVar.getObject();
        if (!z10 && !(object instanceof t0)) {
            return new t0(((o) object).getOctets());
        }
        return getInstance(object);
    }
}
