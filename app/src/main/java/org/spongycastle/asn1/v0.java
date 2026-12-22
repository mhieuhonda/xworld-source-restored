package org.spongycastle.asn1;

import org.spongycastle.util.Strings;

/* JADX INFO: loaded from: classes7.dex */
public class v0 extends r implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f36659a;

    public v0(byte[] bArr) {
        this.f36659a = org.spongycastle.util.a.clone(bArr);
    }

    public static v0 getInstance(Object obj) {
        if (obj == null || (obj instanceof v0)) {
            return (v0) obj;
        }
        if (!(obj instanceof byte[])) {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
        try {
            return (v0) r.fromByteArray((byte[]) obj);
        } catch (Exception e10) {
            throw new IllegalArgumentException("encoding error in getInstance: " + e10.toString());
        }
    }

    @Override // org.spongycastle.asn1.r
    public boolean asn1Equals(r rVar) {
        if (rVar instanceof v0) {
            return org.spongycastle.util.a.areEqual(this.f36659a, ((v0) rVar).f36659a);
        }
        return false;
    }

    @Override // org.spongycastle.asn1.r
    public int b() {
        return a2.a(this.f36659a.length) + 1 + this.f36659a.length;
    }

    @Override // org.spongycastle.asn1.r
    public void encode(q qVar) {
        qVar.f(25, this.f36659a);
    }

    public byte[] getOctets() {
        return org.spongycastle.util.a.clone(this.f36659a);
    }

    @Override // org.spongycastle.asn1.x
    public String getString() {
        return Strings.fromByteArray(this.f36659a);
    }

    @Override // org.spongycastle.asn1.r, org.spongycastle.asn1.m
    public int hashCode() {
        return org.spongycastle.util.a.hashCode(this.f36659a);
    }

    @Override // org.spongycastle.asn1.r
    public boolean isConstructed() {
        return false;
    }

    public static v0 getInstance(y yVar, boolean z10) {
        r object = yVar.getObject();
        if (!z10 && !(object instanceof v0)) {
            return new v0(((o) object).getOctets());
        }
        return getInstance(object);
    }
}
