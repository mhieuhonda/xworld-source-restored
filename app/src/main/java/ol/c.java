package ol;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.spongycastle.asn1.n;
import org.spongycastle.crypto.l;
import org.spongycastle.util.Strings;

/* JADX INFO: loaded from: classes7.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Set f34351a = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Set f34352b = new HashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Set f34353c = new HashSet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Set f34354d = new HashSet();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Set f34355e = new HashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static Set f34356f = new HashSet();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static Set f34357g = new HashSet();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static Set f34358h = new HashSet();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static Set f34359i = new HashSet();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static Set f34360j = new HashSet();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static Set f34361k = new HashSet();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static Set f34362l = new HashSet();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static Map f34363m = new HashMap();

    static {
        f34351a.add("MD5");
        Set set = f34351a;
        n nVar = uk.c.md5;
        set.add(nVar.getId());
        f34352b.add("SHA1");
        f34352b.add("SHA-1");
        Set set2 = f34352b;
        n nVar2 = tk.b.idSHA1;
        set2.add(nVar2.getId());
        f34353c.add("SHA224");
        f34353c.add("SHA-224");
        Set set3 = f34353c;
        n nVar3 = rk.b.id_sha224;
        set3.add(nVar3.getId());
        f34354d.add("SHA256");
        f34354d.add(org.bouncycastle.pqc.crypto.xmss.n.SHA_256);
        Set set4 = f34354d;
        n nVar4 = rk.b.id_sha256;
        set4.add(nVar4.getId());
        f34355e.add("SHA384");
        f34355e.add("SHA-384");
        Set set5 = f34355e;
        n nVar5 = rk.b.id_sha384;
        set5.add(nVar5.getId());
        f34356f.add("SHA512");
        f34356f.add(org.bouncycastle.pqc.crypto.xmss.n.SHA_512);
        Set set6 = f34356f;
        n nVar6 = rk.b.id_sha512;
        set6.add(nVar6.getId());
        f34357g.add("SHA512(224)");
        f34357g.add("SHA-512(224)");
        Set set7 = f34357g;
        n nVar7 = rk.b.id_sha512_224;
        set7.add(nVar7.getId());
        f34358h.add("SHA512(256)");
        f34358h.add("SHA-512(256)");
        Set set8 = f34358h;
        n nVar8 = rk.b.id_sha512_256;
        set8.add(nVar8.getId());
        f34359i.add("SHA3-224");
        Set set9 = f34359i;
        n nVar9 = rk.b.id_sha3_224;
        set9.add(nVar9.getId());
        f34360j.add(sh.a.SHA3_256);
        Set set10 = f34360j;
        n nVar10 = rk.b.id_sha3_256;
        set10.add(nVar10.getId());
        f34361k.add("SHA3-384");
        Set set11 = f34361k;
        n nVar11 = rk.b.id_sha3_384;
        set11.add(nVar11.getId());
        f34362l.add("SHA3-512");
        Set set12 = f34362l;
        n nVar12 = rk.b.id_sha3_512;
        set12.add(nVar12.getId());
        f34363m.put("MD5", nVar);
        f34363m.put(nVar.getId(), nVar);
        f34363m.put("SHA1", nVar2);
        f34363m.put("SHA-1", nVar2);
        f34363m.put(nVar2.getId(), nVar2);
        f34363m.put("SHA224", nVar3);
        f34363m.put("SHA-224", nVar3);
        f34363m.put(nVar3.getId(), nVar3);
        f34363m.put("SHA256", nVar4);
        f34363m.put(org.bouncycastle.pqc.crypto.xmss.n.SHA_256, nVar4);
        f34363m.put(nVar4.getId(), nVar4);
        f34363m.put("SHA384", nVar5);
        f34363m.put("SHA-384", nVar5);
        f34363m.put(nVar5.getId(), nVar5);
        f34363m.put("SHA512", nVar6);
        f34363m.put(org.bouncycastle.pqc.crypto.xmss.n.SHA_512, nVar6);
        f34363m.put(nVar6.getId(), nVar6);
        f34363m.put("SHA512(224)", nVar7);
        f34363m.put("SHA-512(224)", nVar7);
        f34363m.put(nVar7.getId(), nVar7);
        f34363m.put("SHA512(256)", nVar8);
        f34363m.put("SHA-512(256)", nVar8);
        f34363m.put(nVar8.getId(), nVar8);
        f34363m.put("SHA3-224", nVar9);
        f34363m.put(nVar9.getId(), nVar9);
        f34363m.put(sh.a.SHA3_256, nVar10);
        f34363m.put(nVar10.getId(), nVar10);
        f34363m.put("SHA3-384", nVar11);
        f34363m.put(nVar11.getId(), nVar11);
        f34363m.put("SHA3-512", nVar12);
        f34363m.put(nVar12.getId(), nVar12);
    }

    public static l getDigest(String str) {
        String upperCase = Strings.toUpperCase(str);
        if (f34352b.contains(upperCase)) {
            return org.spongycastle.crypto.util.a.createSHA1();
        }
        if (f34351a.contains(upperCase)) {
            return org.spongycastle.crypto.util.a.createMD5();
        }
        if (f34353c.contains(upperCase)) {
            return org.spongycastle.crypto.util.a.createSHA224();
        }
        if (f34354d.contains(upperCase)) {
            return org.spongycastle.crypto.util.a.createSHA256();
        }
        if (f34355e.contains(upperCase)) {
            return org.spongycastle.crypto.util.a.createSHA384();
        }
        if (f34356f.contains(upperCase)) {
            return org.spongycastle.crypto.util.a.createSHA512();
        }
        if (f34357g.contains(upperCase)) {
            return org.spongycastle.crypto.util.a.createSHA512_224();
        }
        if (f34358h.contains(upperCase)) {
            return org.spongycastle.crypto.util.a.createSHA512_256();
        }
        if (f34359i.contains(upperCase)) {
            return org.spongycastle.crypto.util.a.createSHA3_224();
        }
        if (f34360j.contains(upperCase)) {
            return org.spongycastle.crypto.util.a.createSHA3_256();
        }
        if (f34361k.contains(upperCase)) {
            return org.spongycastle.crypto.util.a.createSHA3_384();
        }
        if (f34362l.contains(upperCase)) {
            return org.spongycastle.crypto.util.a.createSHA3_512();
        }
        return null;
    }

    public static n getOID(String str) {
        return (n) f34363m.get(str);
    }

    public static boolean isSameDigest(String str, String str2) {
        if (f34352b.contains(str) && f34352b.contains(str2)) {
            return true;
        }
        if (f34353c.contains(str) && f34353c.contains(str2)) {
            return true;
        }
        if (f34354d.contains(str) && f34354d.contains(str2)) {
            return true;
        }
        if (f34355e.contains(str) && f34355e.contains(str2)) {
            return true;
        }
        if (f34356f.contains(str) && f34356f.contains(str2)) {
            return true;
        }
        if (f34357g.contains(str) && f34357g.contains(str2)) {
            return true;
        }
        if (f34358h.contains(str) && f34358h.contains(str2)) {
            return true;
        }
        if (f34359i.contains(str) && f34359i.contains(str2)) {
            return true;
        }
        if (f34360j.contains(str) && f34360j.contains(str2)) {
            return true;
        }
        if (f34361k.contains(str) && f34361k.contains(str2)) {
            return true;
        }
        if (f34362l.contains(str) && f34362l.contains(str2)) {
            return true;
        }
        return f34351a.contains(str) && f34351a.contains(str2);
    }
}
