package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public class i1 extends b {
    public i1(byte b10, int i10) {
        super(b10, i10);
    }

    public static i1 convert(b bVar) {
        return (i1) bVar.f();
    }

    @Override // org.bouncycastle.asn1.y
    public void c(x xVar, boolean z10) throws IOException {
        byte[] bArr = this.f34966a;
        int i10 = bArr[0] & 255;
        int length = bArr.length - 1;
        byte b10 = bArr[length];
        byte b11 = (byte) ((255 << i10) & b10);
        if (b10 == b11) {
            xVar.m(z10, 3, bArr);
        } else {
            xVar.o(z10, 3, bArr, 0, length, b11);
        }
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
    public y f() {
        return this;
    }

    @Override // org.bouncycastle.asn1.b, org.bouncycastle.asn1.y
    public y g() {
        return this;
    }

    public i1(int i10) {
        super(b.getBytes(i10), b.getPadBits(i10));
    }

    public i1(f fVar) throws IOException {
        super(fVar.toASN1Primitive().getEncoded("DER"), 0);
    }

    public i1(byte[] bArr) {
        this(bArr, 0);
    }

    public i1(byte[] bArr, int i10) {
        super(bArr, i10);
    }

    public i1(byte[] bArr, boolean z10) {
        super(bArr, z10);
    }
}
