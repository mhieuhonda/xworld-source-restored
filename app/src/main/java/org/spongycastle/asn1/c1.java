package org.spongycastle.asn1;

import org.spongycastle.util.Strings;

/* JADX INFO: loaded from: classes7.dex */
public class c1 extends r implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f36587a;

    public c1(byte[] bArr) {
        this.f36587a = bArr;
    }

    public static c1 getInstance(Object obj) {
        if (obj == null || (obj instanceof c1)) {
            return (c1) obj;
        }
        if (!(obj instanceof byte[])) {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
        try {
            return (c1) r.fromByteArray((byte[]) obj);
        } catch (Exception e10) {
            throw new IllegalArgumentException("encoding error in getInstance: " + e10.toString());
        }
    }

    public static boolean isPrintableString(String str) {
        for (int length = str.length() - 1; length >= 0; length--) {
            char cCharAt = str.charAt(length);
            if (cCharAt > 127) {
                return false;
            }
            if (('a' > cCharAt || cCharAt > 'z') && (('A' > cCharAt || cCharAt > 'Z') && (('0' > cCharAt || cCharAt > '9') && cCharAt != ' ' && cCharAt != ':' && cCharAt != '=' && cCharAt != '?'))) {
                switch (cCharAt) {
                    case '\'':
                    case '(':
                    case ')':
                        continue;
                    default:
                        switch (cCharAt) {
                            case '+':
                            case ',':
                            case '-':
                            case '.':
                            case '/':
                                break;
                            default:
                                return false;
                        }
                        break;
                }
            }
        }
        return true;
    }

    @Override // org.spongycastle.asn1.r
    public boolean asn1Equals(r rVar) {
        if (rVar instanceof c1) {
            return org.spongycastle.util.a.areEqual(this.f36587a, ((c1) rVar).f36587a);
        }
        return false;
    }

    @Override // org.spongycastle.asn1.r
    public int b() {
        return a2.a(this.f36587a.length) + 1 + this.f36587a.length;
    }

    @Override // org.spongycastle.asn1.r
    public void encode(q qVar) {
        qVar.f(19, this.f36587a);
    }

    public byte[] getOctets() {
        return org.spongycastle.util.a.clone(this.f36587a);
    }

    @Override // org.spongycastle.asn1.x
    public String getString() {
        return Strings.fromByteArray(this.f36587a);
    }

    @Override // org.spongycastle.asn1.r, org.spongycastle.asn1.m
    public int hashCode() {
        return org.spongycastle.util.a.hashCode(this.f36587a);
    }

    @Override // org.spongycastle.asn1.r
    public boolean isConstructed() {
        return false;
    }

    public String toString() {
        return getString();
    }

    public c1(String str) {
        this(str, false);
    }

    public c1(String str, boolean z10) {
        if (z10 && !isPrintableString(str)) {
            throw new IllegalArgumentException("string contains illegal characters");
        }
        this.f36587a = Strings.toByteArray(str);
    }

    public static c1 getInstance(y yVar, boolean z10) {
        r object = yVar.getObject();
        if (!z10 && !(object instanceof c1)) {
            return new c1(o.getInstance(object).getOctets());
        }
        return getInstance(object);
    }
}
