package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public class d extends y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte f34976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p0 f34975b = new a(d.class, 1);
    public static final d FALSE = new d((byte) 0);
    public static final d TRUE = new d((byte) -1);

    public class a extends p0 {
        public a(Class cls, int i10) {
            super(cls, i10);
        }

        @Override // org.bouncycastle.asn1.p0
        public y d(s1 s1Var) {
            return d.h(s1Var.getOctets());
        }
    }

    public d(byte b10) {
        this.f34976a = b10;
    }

    public static d getInstance(int i10) {
        return i10 != 0 ? TRUE : FALSE;
    }

    public static d h(byte[] bArr) {
        if (bArr.length != 1) {
            throw new IllegalArgumentException("BOOLEAN value should have 1 byte in it");
        }
        byte b10 = bArr[0];
        return b10 != -1 ? b10 != 0 ? new d(b10) : FALSE : TRUE;
    }

    @Override // org.bouncycastle.asn1.y
    public boolean b(y yVar) {
        return (yVar instanceof d) && isTrue() == ((d) yVar).isTrue();
    }

    @Override // org.bouncycastle.asn1.y
    public void c(x xVar, boolean z10) throws IOException {
        xVar.k(z10, 1, this.f34976a);
    }

    @Override // org.bouncycastle.asn1.y
    public boolean d() {
        return false;
    }

    @Override // org.bouncycastle.asn1.y
    public int e(boolean z10) {
        return x.e(z10, 1);
    }

    @Override // org.bouncycastle.asn1.y
    public y f() {
        return isTrue() ? TRUE : FALSE;
    }

    @Override // org.bouncycastle.asn1.y, org.bouncycastle.asn1.s
    public int hashCode() {
        return isTrue() ? 1 : 0;
    }

    public boolean isTrue() {
        return this.f34976a != 0;
    }

    public String toString() {
        return isTrue() ? "TRUE" : "FALSE";
    }

    public static d getInstance(Object obj) {
        if (obj == null || (obj instanceof d)) {
            return (d) obj;
        }
        if (!(obj instanceof byte[])) {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
        try {
            return (d) f34975b.b((byte[]) obj);
        } catch (IOException e10) {
            throw new IllegalArgumentException("failed to construct boolean from byte[]: " + e10.getMessage());
        }
    }

    public static d getInstance(j0 j0Var, boolean z10) {
        return (d) f34975b.e(j0Var, z10);
    }

    public static d getInstance(boolean z10) {
        return z10 ? TRUE : FALSE;
    }
}
