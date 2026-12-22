package org.bouncycastle.jcajce.provider.asymmetric.rsa;

import java.math.BigInteger;
import org.bouncycastle.asn1.u;
import org.bouncycastle.asn1.y;
import org.bouncycastle.util.g;
import qf.c;
import wf.n0;

/* JADX INFO: loaded from: classes7.dex */
public class a {
    public static final u[] rsaOids = {c.rsaEncryption, n0.id_ea_rsa, c.id_RSAES_OAEP, c.id_RSASSA_PSS};

    public static String a(BigInteger bigInteger) {
        return new g(bigInteger.toByteArray(), 32).toString();
    }

    public static String b(BigInteger bigInteger) {
        return new g(bigInteger.toByteArray()).toString();
    }

    public static boolean isRsaOid(u uVar) {
        int i10 = 0;
        while (true) {
            u[] uVarArr = rsaOids;
            if (i10 == uVarArr.length) {
                return false;
            }
            if (uVar.equals((y) uVarArr[i10])) {
                return true;
            }
            i10++;
        }
    }
}
