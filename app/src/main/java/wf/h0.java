package wf;

import java.io.IOException;
import org.bouncycastle.asn1.b2;
import org.bouncycastle.asn1.n1;
import org.bouncycastle.asn1.p1;
import org.bouncycastle.asn1.v1;

/* JADX INFO: loaded from: classes7.dex */
public class h0 extends l0 {
    @Override // wf.l0
    public org.bouncycastle.asn1.y getConvertedValue(org.bouncycastle.asn1.u uVar, String str) {
        if (str.length() == 0 || str.charAt(0) != '#') {
            if (str.length() != 0 && str.charAt(0) == '\\') {
                str = str.substring(1);
            }
            return (uVar.equals((org.bouncycastle.asn1.y) org.bouncycastle.asn1.x500.style.c.EmailAddress) || uVar.equals((org.bouncycastle.asn1.y) org.bouncycastle.asn1.x500.style.c.DC)) ? new p1(str) : uVar.equals((org.bouncycastle.asn1.y) org.bouncycastle.asn1.x500.style.c.DATE_OF_BIRTH) ? new n1(str) : (uVar.equals((org.bouncycastle.asn1.y) org.bouncycastle.asn1.x500.style.c.C) || uVar.equals((org.bouncycastle.asn1.y) org.bouncycastle.asn1.x500.style.c.SERIALNUMBER) || uVar.equals((org.bouncycastle.asn1.y) org.bouncycastle.asn1.x500.style.c.DN_QUALIFIER) || uVar.equals((org.bouncycastle.asn1.y) org.bouncycastle.asn1.x500.style.c.TELEPHONE_NUMBER)) ? new v1(str) : new b2(str);
        }
        try {
            return convertHexEncoded(str, 1);
        } catch (IOException unused) {
            throw new RuntimeException("can't recode value for oid " + uVar.getId());
        }
    }
}
