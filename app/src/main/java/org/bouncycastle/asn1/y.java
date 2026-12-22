package org.bouncycastle.asn1;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes7.dex */
public abstract class y extends s {
    public static y fromByteArray(byte[] bArr) throws IOException {
        o oVar = new o(bArr);
        try {
            y object = oVar.readObject();
            if (oVar.available() == 0) {
                return object;
            }
            throw new IOException("Extra data detected in stream");
        } catch (ClassCastException unused) {
            throw new IOException("cannot recognise object in stream");
        }
    }

    public abstract boolean b(y yVar);

    public abstract void c(x xVar, boolean z10);

    public abstract boolean d();

    public abstract int e(boolean z10);

    @Override // org.bouncycastle.asn1.s
    public void encodeTo(OutputStream outputStream) throws IOException {
        x xVarCreate = x.create(outputStream);
        xVarCreate.s(this, true);
        xVarCreate.a();
    }

    @Override // org.bouncycastle.asn1.s
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && b(((f) obj).toASN1Primitive());
    }

    public y f() {
        return this;
    }

    public y g() {
        return this;
    }

    @Override // org.bouncycastle.asn1.s
    public abstract int hashCode();

    @Override // org.bouncycastle.asn1.s, org.bouncycastle.asn1.f
    public final y toASN1Primitive() {
        return this;
    }

    @Override // org.bouncycastle.asn1.s
    public void encodeTo(OutputStream outputStream, String str) throws IOException {
        x xVarCreate = x.create(outputStream, str);
        xVarCreate.s(this, true);
        xVarCreate.a();
    }

    public final boolean equals(f fVar) {
        if (this != fVar) {
            return fVar != null && b(fVar.toASN1Primitive());
        }
        return true;
    }

    public final boolean equals(y yVar) {
        return this == yVar || b(yVar);
    }
}
