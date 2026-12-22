package org.spongycastle.asn1;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public class n0 extends a {
    public n0(boolean z10, int i10, byte[] bArr) {
        super(z10, i10, bArr);
    }

    private static byte[] f(g gVar) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        for (int i10 = 0; i10 != gVar.size(); i10++) {
            try {
                byteArrayOutputStream.write(((m) gVar.get(i10)).getEncoded("DER"));
            } catch (IOException e10) {
                throw new ASN1ParsingException("malformed object: " + e10, e10);
            }
        }
        return byteArrayOutputStream.toByteArray();
    }

    private static byte[] g(boolean z10, f fVar) throws IOException {
        byte[] encoded = fVar.toASN1Primitive().getEncoded("DER");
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
        qVar.e(this.isConstructed ? 96 : 64, this.tag, this.octets);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("[");
        if (isConstructed()) {
            stringBuffer.append("CONSTRUCTED ");
        }
        stringBuffer.append("APPLICATION ");
        stringBuffer.append(Integer.toString(getApplicationTag()));
        stringBuffer.append("]");
        if (this.octets != null) {
            stringBuffer.append(" #");
            stringBuffer.append(org.spongycastle.util.encoders.d.toHexString(this.octets));
        } else {
            stringBuffer.append(" #null");
        }
        stringBuffer.append(" ");
        return stringBuffer.toString();
    }

    public n0(int i10, byte[] bArr) {
        this(false, i10, bArr);
    }

    public n0(int i10, f fVar) throws IOException {
        this(true, i10, fVar);
    }

    public n0(boolean z10, int i10, f fVar) throws IOException {
        super(z10 || fVar.toASN1Primitive().isConstructed(), i10, g(z10, fVar));
    }

    public n0(int i10, g gVar) {
        super(true, i10, f(gVar));
    }
}
