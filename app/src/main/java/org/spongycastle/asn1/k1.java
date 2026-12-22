package org.spongycastle.asn1;

import org.spongycastle.util.Strings;

/* JADX INFO: loaded from: classes7.dex */
public class k1 extends r implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f36613a;

    public k1(byte[] bArr) {
        this.f36613a = bArr;
    }

    public static k1 getInstance(Object obj) {
        if (obj == null || (obj instanceof k1)) {
            return (k1) obj;
        }
        if (!(obj instanceof byte[])) {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
        try {
            return (k1) r.fromByteArray((byte[]) obj);
        } catch (Exception e10) {
            throw new IllegalArgumentException("encoding error in getInstance: " + e10.toString());
        }
    }

    @Override // org.spongycastle.asn1.r
    public boolean asn1Equals(r rVar) {
        if (rVar instanceof k1) {
            return org.spongycastle.util.a.areEqual(this.f36613a, ((k1) rVar).f36613a);
        }
        return false;
    }

    @Override // org.spongycastle.asn1.r
    public int b() {
        return a2.a(this.f36613a.length) + 1 + this.f36613a.length;
    }

    @Override // org.spongycastle.asn1.r
    public void encode(q qVar) {
        qVar.f(12, this.f36613a);
    }

    @Override // org.spongycastle.asn1.x
    public String getString() {
        return Strings.fromUTF8ByteArray(this.f36613a);
    }

    @Override // org.spongycastle.asn1.r, org.spongycastle.asn1.m
    public int hashCode() {
        return org.spongycastle.util.a.hashCode(this.f36613a);
    }

    @Override // org.spongycastle.asn1.r
    public boolean isConstructed() {
        return false;
    }

    public String toString() {
        return getString();
    }

    public k1(String str) {
        this.f36613a = Strings.toUTF8ByteArray(str);
    }

    public static k1 getInstance(y yVar, boolean z10) {
        r object = yVar.getObject();
        if (!z10 && !(object instanceof k1)) {
            return new k1(o.getInstance(object).getOctets());
        }
        return getInstance(object);
    }
}
