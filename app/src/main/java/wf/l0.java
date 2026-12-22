package wf;

import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public abstract class l0 {
    public boolean canBePrintable(String str) {
        return org.bouncycastle.asn1.z.isPrintableString(str);
    }

    public org.bouncycastle.asn1.y convertHexEncoded(String str, int i10) throws IOException {
        return org.bouncycastle.asn1.y.fromByteArray(org.bouncycastle.util.encoders.d.decodeStrict(str, i10, str.length() - i10));
    }

    public abstract org.bouncycastle.asn1.y getConvertedValue(org.bouncycastle.asn1.u uVar, String str);
}
