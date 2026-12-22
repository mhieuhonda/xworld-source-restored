package org.spongycastle.pqc.crypto.xmss;

import j$.util.DesugarCollections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public final class h implements r {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Map f37118c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f37119a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f37120b;

    static {
        HashMap map = new HashMap();
        map.put(a(org.bouncycastle.pqc.crypto.xmss.n.SHA_256, 32, 16, 67), new h(16777217, "WOTSP_SHA2-256_W16"));
        map.put(a(org.bouncycastle.pqc.crypto.xmss.n.SHA_512, 64, 16, 131), new h(33554434, "WOTSP_SHA2-512_W16"));
        map.put(a(org.bouncycastle.pqc.crypto.xmss.n.SHAKE128, 32, 16, 67), new h(50331651, "WOTSP_SHAKE128_W16"));
        map.put(a(org.bouncycastle.pqc.crypto.xmss.n.SHAKE256, 64, 16, 131), new h(67108868, "WOTSP_SHAKE256_W16"));
        f37118c = DesugarCollections.unmodifiableMap(map);
    }

    public h(int i10, String str) {
        this.f37119a = i10;
        this.f37120b = str;
    }

    public static String a(String str, int i10, int i11, int i12) {
        if (str == null) {
            throw new NullPointerException("algorithmName == null");
        }
        return str + "-" + i10 + "-" + i11 + "-" + i12;
    }

    public static h lookup(String str, int i10, int i11, int i12) {
        if (str != null) {
            return (h) f37118c.get(a(str, i10, i11, i12));
        }
        throw new NullPointerException("algorithmName == null");
    }

    @Override // org.spongycastle.pqc.crypto.xmss.r
    public int getOid() {
        return this.f37119a;
    }

    @Override // org.spongycastle.pqc.crypto.xmss.r
    public String toString() {
        return this.f37120b;
    }
}
