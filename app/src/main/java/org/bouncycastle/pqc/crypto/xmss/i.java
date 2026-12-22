package org.bouncycastle.pqc.crypto.xmss;

import j$.util.DesugarCollections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public final class i implements t {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Map f36192c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f36193a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f36194b;

    static {
        HashMap map = new HashMap();
        map.put(a(n.SHA_256, 32, 16, 67), new i(16777217, "WOTSP_SHA2-256_W16"));
        map.put(a(n.SHA_512, 64, 16, 131), new i(33554434, "WOTSP_SHA2-512_W16"));
        map.put(a(n.SHAKE128, 32, 16, 67), new i(50331651, "WOTSP_SHAKE128_W16"));
        map.put(a(n.SHAKE256, 64, 16, 131), new i(67108868, "WOTSP_SHAKE256_W16"));
        f36192c = DesugarCollections.unmodifiableMap(map);
    }

    public i(int i10, String str) {
        this.f36193a = i10;
        this.f36194b = str;
    }

    public static String a(String str, int i10, int i11, int i12) {
        if (str == null) {
            throw new NullPointerException("algorithmName == null");
        }
        return str + "-" + i10 + "-" + i11 + "-" + i12;
    }

    public static i lookup(String str, int i10, int i11, int i12) {
        if (str != null) {
            return (i) f36192c.get(a(str, i10, i11, i12));
        }
        throw new NullPointerException("algorithmName == null");
    }

    @Override // org.bouncycastle.pqc.crypto.xmss.t
    public int getOid() {
        return this.f36193a;
    }

    @Override // org.bouncycastle.pqc.crypto.xmss.t
    public String toString() {
        return this.f36194b;
    }
}
