package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public abstract class q extends y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p0 f35055a = new a(q.class, 5);

    public class a extends p0 {
        public a(Class cls, int i10) {
            super(cls, i10);
        }

        @Override // org.bouncycastle.asn1.p0
        public y d(s1 s1Var) {
            return q.h(s1Var.getOctets());
        }
    }

    public static q getInstance(Object obj) {
        if (obj instanceof q) {
            return (q) obj;
        }
        if (obj == null) {
            return null;
        }
        try {
            return (q) f35055a.b((byte[]) obj);
        } catch (IOException e10) {
            throw new IllegalArgumentException("failed to construct NULL from byte[]: " + e10.getMessage());
        }
    }

    public static q h(byte[] bArr) {
        if (bArr.length == 0) {
            return q1.INSTANCE;
        }
        throw new IllegalStateException("malformed NULL encoding encountered");
    }

    @Override // org.bouncycastle.asn1.y
    public boolean b(y yVar) {
        return yVar instanceof q;
    }

    @Override // org.bouncycastle.asn1.y, org.bouncycastle.asn1.s
    public int hashCode() {
        return -1;
    }

    public String toString() {
        return "NULL";
    }

    public static q getInstance(j0 j0Var, boolean z10) {
        return (q) f35055a.e(j0Var, z10);
    }
}
