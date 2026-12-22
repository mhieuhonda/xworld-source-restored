package org.spongycastle.jcajce.provider.asymmetric.rsa;

import bl.g0;
import java.math.BigInteger;
import org.spongycastle.asn1.n;
import org.spongycastle.util.d;
import uk.c;

/* JADX INFO: loaded from: classes7.dex */
public class a {
    public static final n[] rsaOids = {c.rsaEncryption, g0.id_ea_rsa, c.id_RSAES_OAEP, c.id_RSASSA_PSS};

    public static String a(BigInteger bigInteger, BigInteger bigInteger2) {
        return new d(org.spongycastle.util.a.concatenate(bigInteger.toByteArray(), bigInteger2.toByteArray())).toString();
    }

    public static boolean isRsaOid(n nVar) {
        int i10 = 0;
        while (true) {
            n[] nVarArr = rsaOids;
            if (i10 == nVarArr.length) {
                return false;
            }
            if (nVar.equals(nVarArr[i10])) {
                return true;
            }
            i10++;
        }
    }
}
