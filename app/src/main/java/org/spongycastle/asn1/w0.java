package org.spongycastle.asn1;

import org.spongycastle.util.Strings;

/* JADX INFO: loaded from: classes7.dex */
public class w0 extends r implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f36667a;

    public w0(byte[] bArr) {
        this.f36667a = bArr;
    }

    public static w0 getInstance(Object obj) {
        if (obj == null || (obj instanceof w0)) {
            return (w0) obj;
        }
        if (!(obj instanceof byte[])) {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
        try {
            return (w0) r.fromByteArray((byte[]) obj);
        } catch (Exception e10) {
            throw new IllegalArgumentException("encoding error in getInstance: " + e10.toString());
        }
    }

    public static boolean isIA5String(String str) {
        for (int length = str.length() - 1; length >= 0; length--) {
            if (str.charAt(length) > 127) {
                return false;
            }
        }
        return true;
    }

    @Override // org.spongycastle.asn1.r
    public boolean asn1Equals(r rVar) {
        if (rVar instanceof w0) {
            return org.spongycastle.util.a.areEqual(this.f36667a, ((w0) rVar).f36667a);
        }
        return false;
    }

    @Override // org.spongycastle.asn1.r
    public int b() {
        return a2.a(this.f36667a.length) + 1 + this.f36667a.length;
    }

    @Override // org.spongycastle.asn1.r
    public void encode(q qVar) {
        qVar.f(22, this.f36667a);
    }

    public byte[] getOctets() {
        return org.spongycastle.util.a.clone(this.f36667a);
    }

    @Override // org.spongycastle.asn1.x
    public String getString() {
        return Strings.fromByteArray(this.f36667a);
    }

    @Override // org.spongycastle.asn1.r, org.spongycastle.asn1.m
    public int hashCode() {
        return org.spongycastle.util.a.hashCode(this.f36667a);
    }

    @Override // org.spongycastle.asn1.r
    public boolean isConstructed() {
        return false;
    }

    public String toString() {
        return getString();
    }

    public w0(String str) {
        this(str, false);
    }

    public w0(String str, boolean z10) {
        if (str != null) {
            if (z10 && !isIA5String(str)) {
                throw new IllegalArgumentException("string contains illegal characters");
            }
            this.f36667a = Strings.toByteArray(str);
            return;
        }
        throw new NullPointerException("string cannot be null");
    }

    public static w0 getInstance(y yVar, boolean z10) {
        r object = yVar.getObject();
        if (!z10 && !(object instanceof w0)) {
            return new w0(((o) object).getOctets());
        }
        return getInstance(object);
    }
}
