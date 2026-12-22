package org.spongycastle.pqc.crypto.xmss;

import j$.util.DesugarCollections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements r {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Map f37092c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f37093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f37094b;

    static {
        HashMap map = new HashMap();
        map.put(a(org.bouncycastle.pqc.crypto.xmss.n.SHA_256, 32, 16, 67, 10), new b(16777217, "XMSS_SHA2-256_W16_H10"));
        map.put(a(org.bouncycastle.pqc.crypto.xmss.n.SHA_256, 32, 16, 67, 16), new b(33554434, "XMSS_SHA2-256_W16_H16"));
        map.put(a(org.bouncycastle.pqc.crypto.xmss.n.SHA_256, 32, 16, 67, 20), new b(50331651, "XMSS_SHA2-256_W16_H20"));
        map.put(a(org.bouncycastle.pqc.crypto.xmss.n.SHA_512, 64, 16, 131, 10), new b(67108868, "XMSS_SHA2-512_W16_H10"));
        map.put(a(org.bouncycastle.pqc.crypto.xmss.n.SHA_512, 64, 16, 131, 16), new b(83886085, "XMSS_SHA2-512_W16_H16"));
        map.put(a(org.bouncycastle.pqc.crypto.xmss.n.SHA_512, 64, 16, 131, 20), new b(100663302, "XMSS_SHA2-512_W16_H20"));
        map.put(a(org.bouncycastle.pqc.crypto.xmss.n.SHAKE128, 32, 16, 67, 10), new b(117440519, "XMSS_SHAKE128_W16_H10"));
        map.put(a(org.bouncycastle.pqc.crypto.xmss.n.SHAKE128, 32, 16, 67, 16), new b(134217736, "XMSS_SHAKE128_W16_H16"));
        map.put(a(org.bouncycastle.pqc.crypto.xmss.n.SHAKE128, 32, 16, 67, 20), new b(150994953, "XMSS_SHAKE128_W16_H20"));
        map.put(a(org.bouncycastle.pqc.crypto.xmss.n.SHAKE256, 64, 16, 131, 10), new b(167772170, "XMSS_SHAKE256_W16_H10"));
        map.put(a(org.bouncycastle.pqc.crypto.xmss.n.SHAKE256, 64, 16, 131, 16), new b(184549387, "XMSS_SHAKE256_W16_H16"));
        map.put(a(org.bouncycastle.pqc.crypto.xmss.n.SHAKE256, 64, 16, 131, 20), new b(201326604, "XMSS_SHAKE256_W16_H20"));
        f37092c = DesugarCollections.unmodifiableMap(map);
    }

    public b(int i10, String str) {
        this.f37093a = i10;
        this.f37094b = str;
    }

    public static String a(String str, int i10, int i11, int i12, int i13) {
        if (str == null) {
            throw new NullPointerException("algorithmName == null");
        }
        return str + "-" + i10 + "-" + i11 + "-" + i12 + "-" + i13;
    }

    public static b lookup(String str, int i10, int i11, int i12, int i13) {
        if (str != null) {
            return (b) f37092c.get(a(str, i10, i11, i12, i13));
        }
        throw new NullPointerException("algorithmName == null");
    }

    @Override // org.spongycastle.pqc.crypto.xmss.r
    public int getOid() {
        return this.f37093a;
    }

    @Override // org.spongycastle.pqc.crypto.xmss.r
    public String toString() {
        return this.f37094b;
    }
}
