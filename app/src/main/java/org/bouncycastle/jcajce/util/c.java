package org.bouncycastle.jcajce.util;

import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.asn1.q1;
import org.bouncycastle.asn1.u;
import org.bouncycastle.pqc.crypto.xmss.n;

/* JADX INFO: loaded from: classes7.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Map f35462a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Map f35463b = new HashMap();

    static {
        f35462a.put(qf.c.md2, "MD2");
        f35462a.put(qf.c.md4, "MD4");
        f35462a.put(qf.c.md5, "MD5");
        Map map = f35462a;
        u uVar = tg.b.idSHA1;
        map.put(uVar, "SHA-1");
        Map map2 = f35462a;
        u uVar2 = of.b.id_sha224;
        map2.put(uVar2, "SHA-224");
        Map map3 = f35462a;
        u uVar3 = of.b.id_sha256;
        map3.put(uVar3, n.SHA_256);
        Map map4 = f35462a;
        u uVar4 = of.b.id_sha384;
        map4.put(uVar4, "SHA-384");
        Map map5 = f35462a;
        u uVar5 = of.b.id_sha512;
        map5.put(uVar5, n.SHA_512);
        f35462a.put(of.b.id_sha512_224, "SHA-512(224)");
        f35462a.put(of.b.id_sha512_256, "SHA-512(256)");
        f35462a.put(sf.b.ripemd128, "RIPEMD-128");
        f35462a.put(sf.b.ripemd160, "RIPEMD-160");
        f35462a.put(sf.b.ripemd256, "RIPEMD-128");
        f35462a.put(pg.a.ripemd128, "RIPEMD-128");
        f35462a.put(pg.a.ripemd160, "RIPEMD-160");
        f35462a.put(mf.a.gostR3411, "GOST3411");
        f35462a.put(mg.a.Tiger_192, "Tiger");
        f35462a.put(pg.a.whirlpool, "Whirlpool");
        Map map6 = f35462a;
        u uVar6 = of.b.id_sha3_224;
        map6.put(uVar6, "SHA3-224");
        Map map7 = f35462a;
        u uVar7 = of.b.id_sha3_256;
        map7.put(uVar7, sh.a.SHA3_256);
        Map map8 = f35462a;
        u uVar8 = of.b.id_sha3_384;
        map8.put(uVar8, "SHA3-384");
        Map map9 = f35462a;
        u uVar9 = of.b.id_sha3_512;
        map9.put(uVar9, "SHA3-512");
        f35462a.put(of.b.id_shake128, n.SHAKE128);
        f35462a.put(of.b.id_shake256, n.SHAKE256);
        f35462a.put(nf.b.sm3, "SM3");
        Map map10 = f35462a;
        u uVar10 = rg.a.blake3_256;
        map10.put(uVar10, "BLAKE3-256");
        f35463b.put("SHA-1", new wf.b(uVar, q1.INSTANCE));
        f35463b.put("SHA-224", new wf.b(uVar2));
        f35463b.put("SHA224", new wf.b(uVar2));
        f35463b.put(n.SHA_256, new wf.b(uVar3));
        f35463b.put("SHA256", new wf.b(uVar3));
        f35463b.put("SHA-384", new wf.b(uVar4));
        f35463b.put("SHA384", new wf.b(uVar4));
        f35463b.put(n.SHA_512, new wf.b(uVar5));
        f35463b.put("SHA512", new wf.b(uVar5));
        f35463b.put("SHA3-224", new wf.b(uVar6));
        f35463b.put(sh.a.SHA3_256, new wf.b(uVar7));
        f35463b.put("SHA3-384", new wf.b(uVar8));
        f35463b.put("SHA3-512", new wf.b(uVar9));
        f35463b.put("BLAKE3-256", new wf.b(uVar10));
    }

    public static wf.b getDigestAlgID(String str) {
        if (f35463b.containsKey(str)) {
            return (wf.b) f35463b.get(str);
        }
        throw new IllegalArgumentException("unknown digest: " + str);
    }

    public static String getDigestName(u uVar) {
        String str = (String) f35462a.get(uVar);
        return str != null ? str : uVar.getId();
    }
}
