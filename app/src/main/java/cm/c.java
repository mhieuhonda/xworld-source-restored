package cm;

import org.bouncycastle.pqc.crypto.xmss.n;
import org.spongycastle.asn1.x0;
import org.spongycastle.crypto.l;

/* JADX INFO: loaded from: classes7.dex */
public abstract class c {
    public static bl.a a(String str) {
        if (str.equals("SHA-1")) {
            return new bl.a(tk.b.idSHA1, x0.INSTANCE);
        }
        if (str.equals("SHA-224")) {
            return new bl.a(rk.b.id_sha224, x0.INSTANCE);
        }
        if (str.equals(n.SHA_256)) {
            return new bl.a(rk.b.id_sha256, x0.INSTANCE);
        }
        if (str.equals("SHA-384")) {
            return new bl.a(rk.b.id_sha384, x0.INSTANCE);
        }
        if (str.equals(n.SHA_512)) {
            return new bl.a(rk.b.id_sha512, x0.INSTANCE);
        }
        throw new IllegalArgumentException("unrecognised digest algorithm: " + str);
    }

    public static l b(bl.a aVar) {
        if (aVar.getAlgorithm().equals(tk.b.idSHA1)) {
            return org.spongycastle.crypto.util.a.createSHA1();
        }
        if (aVar.getAlgorithm().equals(rk.b.id_sha224)) {
            return org.spongycastle.crypto.util.a.createSHA224();
        }
        if (aVar.getAlgorithm().equals(rk.b.id_sha256)) {
            return org.spongycastle.crypto.util.a.createSHA256();
        }
        if (aVar.getAlgorithm().equals(rk.b.id_sha384)) {
            return org.spongycastle.crypto.util.a.createSHA384();
        }
        if (aVar.getAlgorithm().equals(rk.b.id_sha512)) {
            return org.spongycastle.crypto.util.a.createSHA512();
        }
        throw new IllegalArgumentException("unrecognised OID in digest algorithm identifier: " + aVar.getAlgorithm());
    }
}
