package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public class f2 extends b {
    public f2(byte b10, int i10) {
        super(b10, i10);
    }

    public static void i(x xVar, boolean z10, byte b10, byte[] bArr, int i10, int i11) throws IOException {
        xVar.l(z10, 3, b10, bArr, i10, i11);
    }

    public static void j(x xVar, boolean z10, byte[] bArr, int i10, int i11) throws IOException {
        xVar.n(z10, 3, bArr, i10, i11);
    }

    public static int k(boolean z10, int i10) {
        return x.e(z10, i10);
    }

    @Override // org.bouncycastle.asn1.y
    public void c(x xVar, boolean z10) {
        xVar.m(z10, 3, this.f34966a);
    }

    @Override // org.bouncycastle.asn1.y
    public boolean d() {
        return false;
    }

    @Override // org.bouncycastle.asn1.y
    public int e(boolean z10) {
        return x.e(z10, this.f34966a.length);
    }

    @Override // org.bouncycastle.asn1.b, org.bouncycastle.asn1.y
    public y g() {
        return this;
    }

    public f2(int i10) {
        super(b.getBytes(i10), b.getPadBits(i10));
    }

    public f2(f fVar) throws IOException {
        super(fVar.toASN1Primitive().getEncoded("DER"), 0);
    }

    public f2(byte[] bArr) {
        this(bArr, 0);
    }

    public f2(byte[] bArr, int i10) {
        super(bArr, i10);
    }

    public f2(byte[] bArr, boolean z10) {
        super(bArr, z10);
    }
}
