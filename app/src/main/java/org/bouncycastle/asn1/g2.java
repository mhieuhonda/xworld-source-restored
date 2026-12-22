package org.bouncycastle.asn1;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes7.dex */
public class g2 implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q2 f35002a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f35003b = 0;

    public g2(q2 q2Var) {
        this.f35002a = q2Var;
    }

    public final InputStream a(boolean z10) throws IOException {
        int iE = this.f35002a.e();
        if (iE < 1) {
            throw new IllegalStateException("content octets cannot be empty");
        }
        int i10 = this.f35002a.read();
        this.f35003b = i10;
        if (i10 > 0) {
            if (iE < 2) {
                throw new IllegalStateException("zero length data with non-zero pad bits");
            }
            if (i10 > 7) {
                throw new IllegalStateException("pad bits cannot be greater than 7 or less than 0");
            }
            if (z10) {
                throw new IOException("expected octet-aligned bitstring, but found padBits: " + this.f35003b);
            }
        }
        return this.f35002a;
    }

    @Override // org.bouncycastle.asn1.c
    public InputStream getBitStream() throws IOException {
        return a(false);
    }

    @Override // org.bouncycastle.asn1.c, org.bouncycastle.asn1.r2
    public y getLoadedObject() throws IOException {
        return b.h(this.f35002a.g());
    }

    @Override // org.bouncycastle.asn1.c
    public InputStream getOctetStream() throws IOException {
        return a(true);
    }

    @Override // org.bouncycastle.asn1.c
    public int getPadBits() {
        return this.f35003b;
    }

    @Override // org.bouncycastle.asn1.c, org.bouncycastle.asn1.f
    public y toASN1Primitive() {
        try {
            return getLoadedObject();
        } catch (IOException e10) {
            throw new ASN1ParsingException("IOException converting stream to byte array: " + e10.getMessage(), e10);
        }
    }
}
