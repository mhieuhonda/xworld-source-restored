package org.spongycastle.jcajce.provider.asymmetric.dsa;

import bl.x;
import il.i;
import il.j;
import java.math.BigInteger;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.interfaces.DSAParams;
import java.security.interfaces.DSAPrivateKey;
import java.security.interfaces.DSAPublicKey;
import org.spongycastle.asn1.n;
import org.spongycastle.asn1.x9.o;
import org.spongycastle.util.d;
import tk.b;

/* JADX INFO: loaded from: classes7.dex */
public class a {
    public static final n[] dsaOids = {o.id_dsa, b.dsaWithSHA1};

    public static String a(BigInteger bigInteger, DSAParams dSAParams) {
        return new d(org.spongycastle.util.a.concatenate(bigInteger.toByteArray(), dSAParams.getP().toByteArray(), dSAParams.getQ().toByteArray(), dSAParams.getG().toByteArray())).toString();
    }

    public static i b(DSAParams dSAParams) {
        if (dSAParams != null) {
            return new i(dSAParams.getP(), dSAParams.getQ(), dSAParams.getG());
        }
        return null;
    }

    public static il.a generatePrivateKeyParameter(PrivateKey privateKey) throws InvalidKeyException {
        if (!(privateKey instanceof DSAPrivateKey)) {
            throw new InvalidKeyException("can't identify DSA private key.");
        }
        DSAPrivateKey dSAPrivateKey = (DSAPrivateKey) privateKey;
        return new j(dSAPrivateKey.getX(), new i(dSAPrivateKey.getParams().getP(), dSAPrivateKey.getParams().getQ(), dSAPrivateKey.getParams().getG()));
    }

    public static il.a generatePublicKeyParameter(PublicKey publicKey) throws InvalidKeyException {
        if (publicKey instanceof BCDSAPublicKey) {
            return ((BCDSAPublicKey) publicKey).engineGetKeyParameters();
        }
        if (publicKey instanceof DSAPublicKey) {
            return new BCDSAPublicKey((DSAPublicKey) publicKey).engineGetKeyParameters();
        }
        try {
            return new BCDSAPublicKey(x.getInstance(publicKey.getEncoded())).engineGetKeyParameters();
        } catch (Exception unused) {
            throw new InvalidKeyException("can't identify DSA public key: " + publicKey.getClass().getName());
        }
    }

    public static boolean isDsaOid(n nVar) {
        int i10 = 0;
        while (true) {
            n[] nVarArr = dsaOids;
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
