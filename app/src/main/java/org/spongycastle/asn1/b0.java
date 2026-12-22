package org.spongycastle.asn1;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public class b0 extends a {
    public b0(int i10, f fVar) throws IOException {
        this(true, i10, fVar);
    }

    public static byte[] f(g gVar) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        for (int i10 = 0; i10 != gVar.size(); i10++) {
            try {
                byteArrayOutputStream.write(((m) gVar.get(i10)).getEncoded("BER"));
            } catch (IOException e10) {
                throw new ASN1ParsingException("malformed object: " + e10, e10);
            }
        }
        return byteArrayOutputStream.toByteArray();
    }

    public static byte[] g(boolean z10, f fVar) throws IOException {
        byte[] encoded = fVar.toASN1Primitive().getEncoded("BER");
        if (z10) {
            return encoded;
        }
        int lengthOfHeader = a.getLengthOfHeader(encoded);
        int length = encoded.length - lengthOfHeader;
        byte[] bArr = new byte[length];
        System.arraycopy(encoded, lengthOfHeader, bArr, 0, length);
        return bArr;
    }

    @Override // org.spongycastle.asn1.r
    public void encode(q qVar) throws IOException {
        qVar.i(this.isConstructed ? 96 : 64, this.tag);
        qVar.write(128);
        qVar.c(this.octets);
        qVar.write(0);
        qVar.write(0);
    }

    public b0(boolean z10, int i10, f fVar) throws IOException {
        super(z10 || fVar.toASN1Primitive().isConstructed(), i10, g(z10, fVar));
    }

    public b0(int i10, g gVar) {
        super(true, i10, f(gVar));
    }
}
