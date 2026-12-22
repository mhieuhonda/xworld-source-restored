package org.bouncycastle.asn1;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import org.bouncycastle.util.Strings;

/* JADX INFO: loaded from: classes7.dex */
public abstract class v extends y implements w {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p0 f35084b = new a(v.class, 4);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final byte[] f35085c = new byte[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f35086a;

    public class a extends p0 {
        public a(Class cls, int i10) {
            super(cls, i10);
        }

        @Override // org.bouncycastle.asn1.p0
        public y c(b0 b0Var) {
            return b0Var.l();
        }

        @Override // org.bouncycastle.asn1.p0
        public y d(s1 s1Var) {
            return s1Var;
        }
    }

    public v(byte[] bArr) {
        if (bArr == null) {
            throw new NullPointerException("'string' cannot be null");
        }
        this.f35086a = bArr;
    }

    public static v getInstance(Object obj) {
        if (obj == null || (obj instanceof v)) {
            return (v) obj;
        }
        if (obj instanceof f) {
            y aSN1Primitive = ((f) obj).toASN1Primitive();
            if (aSN1Primitive instanceof v) {
                return (v) aSN1Primitive;
            }
        } else if (obj instanceof byte[]) {
            try {
                return (v) f35084b.b((byte[]) obj);
            } catch (IOException e10) {
                throw new IllegalArgumentException("failed to construct OCTET STRING from byte[]: " + e10.getMessage());
            }
        }
        throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
    }

    public static v h(byte[] bArr) {
        return new s1(bArr);
    }

    @Override // org.bouncycastle.asn1.y
    public boolean b(y yVar) {
        if (yVar instanceof v) {
            return org.bouncycastle.util.a.areEqual(this.f35086a, ((v) yVar).f35086a);
        }
        return false;
    }

    @Override // org.bouncycastle.asn1.y
    public y f() {
        return new s1(this.f35086a);
    }

    @Override // org.bouncycastle.asn1.y
    public y g() {
        return new s1(this.f35086a);
    }

    @Override // org.bouncycastle.asn1.w, org.bouncycastle.asn1.r2
    public y getLoadedObject() {
        return toASN1Primitive();
    }

    @Override // org.bouncycastle.asn1.w
    public InputStream getOctetStream() {
        return new ByteArrayInputStream(this.f35086a);
    }

    public byte[] getOctets() {
        return this.f35086a;
    }

    public int getOctetsLength() {
        return getOctets().length;
    }

    @Override // org.bouncycastle.asn1.y, org.bouncycastle.asn1.s
    public int hashCode() {
        return org.bouncycastle.util.a.hashCode(getOctets());
    }

    public w parser() {
        return this;
    }

    public String toString() {
        return "#" + Strings.fromByteArray(org.bouncycastle.util.encoders.d.encode(this.f35086a));
    }

    public static v getInstance(j0 j0Var, boolean z10) {
        return (v) f35084b.e(j0Var, z10);
    }
}
