package org.bouncycastle.asn1;

/* JADX INFO: loaded from: classes7.dex */
public abstract class p0 extends l0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i0 f35053b;

    public p0(Class cls, int i10) {
        super(cls);
        this.f35053b = i0.a(0, i10);
    }

    public final y a(y yVar) {
        if (this.f35030a.isInstance(yVar)) {
            return yVar;
        }
        throw new IllegalStateException("unexpected object: " + yVar.getClass().getName());
    }

    public final y b(byte[] bArr) {
        return a(y.fromByteArray(bArr));
    }

    public y c(b0 b0Var) {
        throw new IllegalStateException("unexpected implicit constructed encoding");
    }

    public y d(s1 s1Var) {
        throw new IllegalStateException("unexpected implicit primitive encoding");
    }

    public final y e(j0 j0Var, boolean z10) {
        return a(r0.a(j0Var).n(z10, this));
    }
}
