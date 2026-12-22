package org.spongycastle.jcajce.util;

import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.pqc.crypto.xmss.n;

/* JADX INFO: loaded from: classes7.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Map f36916a;

    static {
        HashMap map = new HashMap();
        f36916a = map;
        map.put(uk.c.md2, "MD2");
        f36916a.put(uk.c.md4, "MD4");
        f36916a.put(uk.c.md5, "MD5");
        f36916a.put(tk.b.idSHA1, "SHA-1");
        f36916a.put(rk.b.id_sha224, "SHA-224");
        f36916a.put(rk.b.id_sha256, n.SHA_256);
        f36916a.put(rk.b.id_sha384, "SHA-384");
        f36916a.put(rk.b.id_sha512, n.SHA_512);
        f36916a.put(xk.b.ripemd128, "RIPEMD-128");
        f36916a.put(xk.b.ripemd160, "RIPEMD-160");
        f36916a.put(xk.b.ripemd256, "RIPEMD-128");
        f36916a.put(ok.a.ripemd128, "RIPEMD-128");
        f36916a.put(ok.a.ripemd160, "RIPEMD-160");
        f36916a.put(kk.a.gostR3411, "GOST3411");
        f36916a.put(mk.a.Tiger_192, "Tiger");
        f36916a.put(ok.a.whirlpool, "Whirlpool");
        f36916a.put(rk.b.id_sha3_224, "SHA3-224");
        f36916a.put(rk.b.id_sha3_256, sh.a.SHA3_256);
        f36916a.put(rk.b.id_sha3_384, "SHA3-384");
        f36916a.put(rk.b.id_sha3_512, "SHA3-512");
        f36916a.put(lk.b.sm3, "SM3");
    }

    public static String getDigestName(org.spongycastle.asn1.n nVar) {
        String str = (String) f36916a.get(nVar);
        return str != null ? str : nVar.getId();
    }
}
