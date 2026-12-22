package org.bouncycastle.pqc.crypto.xmss;

import j$.util.DesugarCollections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements t {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Map f36164c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f36165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f36166b;

    static {
        HashMap map = new HashMap();
        map.put(a(n.SHA_256, 32, 16, 67, 10), new b(1, "XMSS_SHA2_10_256"));
        map.put(a(n.SHA_256, 32, 16, 67, 16), new b(2, "XMSS_SHA2_16_256"));
        map.put(a(n.SHA_256, 32, 16, 67, 20), new b(3, "XMSS_SHA2_20_256"));
        map.put(a(n.SHA_512, 64, 16, 131, 10), new b(4, "XMSS_SHA2_10_512"));
        map.put(a(n.SHA_512, 64, 16, 131, 16), new b(5, "XMSS_SHA2_16_512"));
        map.put(a(n.SHA_512, 64, 16, 131, 20), new b(6, "XMSS_SHA2_20_512"));
        map.put(a(n.SHAKE128, 32, 16, 67, 10), new b(7, "XMSS_SHAKE_10_256"));
        map.put(a(n.SHAKE128, 32, 16, 67, 16), new b(8, "XMSS_SHAKE_16_256"));
        map.put(a(n.SHAKE128, 32, 16, 67, 20), new b(9, "XMSS_SHAKE_20_256"));
        map.put(a(n.SHAKE256, 64, 16, 131, 10), new b(10, "XMSS_SHAKE_10_512"));
        map.put(a(n.SHAKE256, 64, 16, 131, 16), new b(11, "XMSS_SHAKE_16_512"));
        map.put(a(n.SHAKE256, 64, 16, 131, 20), new b(12, "XMSS_SHAKE_20_512"));
        f36164c = DesugarCollections.unmodifiableMap(map);
    }

    public b(int i10, String str) {
        this.f36165a = i10;
        this.f36166b = str;
    }

    public static String a(String str, int i10, int i11, int i12, int i13) {
        if (str == null) {
            throw new NullPointerException("algorithmName == null");
        }
        return str + "-" + i10 + "-" + i11 + "-" + i12 + "-" + i13;
    }

    public static b lookup(String str, int i10, int i11, int i12, int i13) {
        if (str != null) {
            return (b) f36164c.get(a(str, i10, i11, i12, i13));
        }
        throw new NullPointerException("algorithmName == null");
    }

    @Override // org.bouncycastle.pqc.crypto.xmss.t
    public int getOid() {
        return this.f36165a;
    }

    @Override // org.bouncycastle.pqc.crypto.xmss.t
    public String toString() {
        return this.f36166b;
    }
}
