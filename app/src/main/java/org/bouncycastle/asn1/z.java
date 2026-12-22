package org.bouncycastle.asn1;

import org.bouncycastle.util.Strings;

/* JADX INFO: loaded from: classes7.dex */
public abstract class z extends y implements g0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p0 f35168b = new a(z.class, 19);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f35169a;

    public class a extends p0 {
        public a(Class cls, int i10) {
            super(cls, i10);
        }

        @Override // org.bouncycastle.asn1.p0
        public y d(s1 s1Var) {
            return z.h(s1Var.getOctets());
        }
    }

    public z(String str, boolean z10) {
        if (z10 && !isPrintableString(str)) {
            throw new IllegalArgumentException("string contains illegal characters");
        }
        this.f35169a = Strings.toByteArray(str);
    }

    public static z getInstance(Object obj) {
        if (obj == null || (obj instanceof z)) {
            return (z) obj;
        }
        if (obj instanceof f) {
            y aSN1Primitive = ((f) obj).toASN1Primitive();
            if (aSN1Primitive instanceof z) {
                return (z) aSN1Primitive;
            }
        }
        if (!(obj instanceof byte[])) {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
        try {
            return (z) f35168b.b((byte[]) obj);
        } catch (Exception e10) {
            throw new IllegalArgumentException("encoding error in getInstance: " + e10.toString());
        }
    }

    public static z h(byte[] bArr) {
        return new v1(bArr, false);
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

    @Override // org.bouncycastle.asn1.y
    public final boolean b(y yVar) {
        if (yVar instanceof z) {
            return org.bouncycastle.util.a.areEqual(this.f35169a, ((z) yVar).f35169a);
        }
        return false;
    }

    @Override // org.bouncycastle.asn1.y
    public final void c(x xVar, boolean z10) {
        xVar.m(z10, 19, this.f35169a);
    }

    @Override // org.bouncycastle.asn1.y
    public final boolean d() {
        return false;
    }

    @Override // org.bouncycastle.asn1.y
    public final int e(boolean z10) {
        return x.e(z10, this.f35169a.length);
    }

    public final byte[] getOctets() {
        return org.bouncycastle.util.a.clone(this.f35169a);
    }

    @Override // org.bouncycastle.asn1.g0
    public final String getString() {
        return Strings.fromByteArray(this.f35169a);
    }

    @Override // org.bouncycastle.asn1.y, org.bouncycastle.asn1.s
    public final int hashCode() {
        return org.bouncycastle.util.a.hashCode(this.f35169a);
    }

    public String toString() {
        return getString();
    }

    public z(byte[] bArr, boolean z10) {
        this.f35169a = z10 ? org.bouncycastle.util.a.clone(bArr) : bArr;
    }

    public static z getInstance(j0 j0Var, boolean z10) {
        return (z) f35168b.e(j0Var, z10);
    }
}
