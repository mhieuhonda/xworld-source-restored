package org.spongycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public class p0 extends c {
    public p0(byte b10, int i10) {
        this(g(b10), i10);
    }

    public static p0 f(byte[] bArr) {
        if (bArr.length < 1) {
            throw new IllegalArgumentException("truncated BIT STRING detected");
        }
        byte b10 = bArr[0];
        int length = bArr.length - 1;
        byte[] bArr2 = new byte[length];
        if (length != 0) {
            System.arraycopy(bArr, 1, bArr2, 0, bArr.length - 1);
        }
        return new p0(bArr2, b10);
    }

    public static byte[] g(byte b10) {
        return new byte[]{b10};
    }

    public static p0 getInstance(Object obj) {
        if (obj == null || (obj instanceof p0)) {
            return (p0) obj;
        }
        if (obj instanceof o1) {
            o1 o1Var = (o1) obj;
            return new p0(o1Var.data, o1Var.padBits);
        }
        if (!(obj instanceof byte[])) {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
        try {
            return (p0) r.fromByteArray((byte[]) obj);
        } catch (Exception e10) {
            throw new IllegalArgumentException("encoding error in getInstance: " + e10.toString());
        }
    }

    @Override // org.spongycastle.asn1.r
    public int b() {
        return a2.a(this.data.length + 1) + 1 + this.data.length + 1;
    }

    @Override // org.spongycastle.asn1.r
    public void encode(q qVar) {
        byte[] bArrDerForm = c.derForm(this.data, this.padBits);
        int length = bArrDerForm.length;
        byte[] bArr = new byte[length + 1];
        bArr[0] = (byte) getPadBits();
        System.arraycopy(bArrDerForm, 0, bArr, 1, length);
        qVar.f(3, bArr);
    }

    @Override // org.spongycastle.asn1.r
    public boolean isConstructed() {
        return false;
    }

    public p0(byte[] bArr, int i10) {
        super(bArr, i10);
    }

    public p0(byte[] bArr) {
        this(bArr, 0);
    }

    public p0(int i10) {
        super(c.getBytes(i10), c.getPadBits(i10));
    }

    public p0(f fVar) throws IOException {
        super(fVar.toASN1Primitive().getEncoded("DER"), 0);
    }

    public static p0 getInstance(y yVar, boolean z10) {
        r object = yVar.getObject();
        if (!z10 && !(object instanceof p0)) {
            return f(((o) object).getOctets());
        }
        return getInstance(object);
    }
}
