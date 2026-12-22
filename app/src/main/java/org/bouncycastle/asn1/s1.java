package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public class s1 extends v {
    public s1(f fVar) throws IOException {
        super(fVar.toASN1Primitive().getEncoded("DER"));
    }

    public static void i(x xVar, boolean z10, byte[] bArr, int i10, int i11) throws IOException {
        xVar.n(z10, 4, bArr, i10, i11);
    }

    public static int j(boolean z10, int i10) {
        return x.e(z10, i10);
    }

    @Override // org.bouncycastle.asn1.y
    public void c(x xVar, boolean z10) {
        xVar.m(z10, 4, this.f35086a);
    }

    @Override // org.bouncycastle.asn1.y
    public boolean d() {
        return false;
    }

    @Override // org.bouncycastle.asn1.y
    public int e(boolean z10) {
        return x.e(z10, this.f35086a.length);
    }

    @Override // org.bouncycastle.asn1.v, org.bouncycastle.asn1.y
    public y f() {
        return this;
    }

    @Override // org.bouncycastle.asn1.v, org.bouncycastle.asn1.y
    public y g() {
        return this;
    }

    public s1(byte[] bArr) {
        super(bArr);
    }
}
