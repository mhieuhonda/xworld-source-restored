package ii;

import org.bouncycastle.asn1.u;
import org.bouncycastle.asn1.y;
import org.bouncycastle.crypto.o;
import org.bouncycastle.pqc.crypto.xmss.n;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a {
    public static u a(String str) {
        if (str.equals(n.SHA_256)) {
            return of.b.id_sha256;
        }
        if (str.equals(n.SHA_512)) {
            return of.b.id_sha512;
        }
        if (str.equals(n.SHAKE128)) {
            return of.b.id_shake128;
        }
        if (str.equals(n.SHAKE256)) {
            return of.b.id_shake256;
        }
        throw new IllegalArgumentException("unrecognized digest: " + str);
    }

    public static byte[] getDigestResult(o oVar) {
        byte[] bArr = new byte[oVar.getDigestSize()];
        oVar.doFinal(bArr, 0);
        return bArr;
    }

    public static String getXMSSDigestName(u uVar) {
        if (uVar.equals((y) of.b.id_sha256)) {
            return "SHA256";
        }
        if (uVar.equals((y) of.b.id_sha512)) {
            return "SHA512";
        }
        if (uVar.equals((y) of.b.id_shake128)) {
            return n.SHAKE128;
        }
        if (uVar.equals((y) of.b.id_shake256)) {
            return n.SHAKE256;
        }
        throw new IllegalArgumentException("unrecognized digest OID: " + uVar);
    }
}
