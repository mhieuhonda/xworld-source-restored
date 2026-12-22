package org.spongycastle.pqc.crypto.xmss;

import j$.util.DesugarCollections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements r {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Map f37089c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f37090a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f37091b;

    static {
        HashMap map = new HashMap();
        map.put(a(org.bouncycastle.pqc.crypto.xmss.n.SHA_256, 32, 16, 67, 20, 2), new a(16777217, "XMSSMT_SHA2-256_W16_H20_D2"));
        map.put(a(org.bouncycastle.pqc.crypto.xmss.n.SHA_256, 32, 16, 67, 20, 4), new a(16777217, "XMSSMT_SHA2-256_W16_H20_D4"));
        map.put(a(org.bouncycastle.pqc.crypto.xmss.n.SHA_256, 32, 16, 67, 40, 2), new a(16777217, "XMSSMT_SHA2-256_W16_H40_D2"));
        map.put(a(org.bouncycastle.pqc.crypto.xmss.n.SHA_256, 32, 16, 67, 40, 2), new a(16777217, "XMSSMT_SHA2-256_W16_H40_D4"));
        map.put(a(org.bouncycastle.pqc.crypto.xmss.n.SHA_256, 32, 16, 67, 40, 4), new a(16777217, "XMSSMT_SHA2-256_W16_H40_D8"));
        map.put(a(org.bouncycastle.pqc.crypto.xmss.n.SHA_256, 32, 16, 67, 60, 8), new a(16777217, "XMSSMT_SHA2-256_W16_H60_D3"));
        map.put(a(org.bouncycastle.pqc.crypto.xmss.n.SHA_256, 32, 16, 67, 60, 6), new a(16777217, "XMSSMT_SHA2-256_W16_H60_D6"));
        map.put(a(org.bouncycastle.pqc.crypto.xmss.n.SHA_256, 32, 16, 67, 60, 12), new a(16777217, "XMSSMT_SHA2-256_W16_H60_D12"));
        map.put(a("SHA2-512", 64, 16, 131, 20, 2), new a(16777217, "XMSSMT_SHA2-512_W16_H20_D2"));
        map.put(a("SHA2-512", 64, 16, 131, 20, 4), new a(16777217, "XMSSMT_SHA2-512_W16_H20_D4"));
        map.put(a("SHA2-512", 64, 16, 131, 40, 2), new a(16777217, "XMSSMT_SHA2-512_W16_H40_D2"));
        map.put(a("SHA2-512", 64, 16, 131, 40, 4), new a(16777217, "XMSSMT_SHA2-512_W16_H40_D4"));
        map.put(a("SHA2-512", 64, 16, 131, 40, 8), new a(16777217, "XMSSMT_SHA2-512_W16_H40_D8"));
        map.put(a("SHA2-512", 64, 16, 131, 60, 3), new a(16777217, "XMSSMT_SHA2-512_W16_H60_D3"));
        map.put(a("SHA2-512", 64, 16, 131, 60, 6), new a(16777217, "XMSSMT_SHA2-512_W16_H60_D6"));
        map.put(a("SHA2-512", 64, 16, 131, 60, 12), new a(16777217, "XMSSMT_SHA2-512_W16_H60_D12"));
        map.put(a(org.bouncycastle.pqc.crypto.xmss.n.SHAKE128, 32, 16, 67, 20, 2), new a(16777217, "XMSSMT_SHAKE128_W16_H20_D2"));
        map.put(a(org.bouncycastle.pqc.crypto.xmss.n.SHAKE128, 32, 16, 67, 20, 4), new a(16777217, "XMSSMT_SHAKE128_W16_H20_D4"));
        map.put(a(org.bouncycastle.pqc.crypto.xmss.n.SHAKE128, 32, 16, 67, 40, 2), new a(16777217, "XMSSMT_SHAKE128_W16_H40_D2"));
        map.put(a(org.bouncycastle.pqc.crypto.xmss.n.SHAKE128, 32, 16, 67, 40, 4), new a(16777217, "XMSSMT_SHAKE128_W16_H40_D4"));
        map.put(a(org.bouncycastle.pqc.crypto.xmss.n.SHAKE128, 32, 16, 67, 40, 8), new a(16777217, "XMSSMT_SHAKE128_W16_H40_D8"));
        map.put(a(org.bouncycastle.pqc.crypto.xmss.n.SHAKE128, 32, 16, 67, 60, 3), new a(16777217, "XMSSMT_SHAKE128_W16_H60_D3"));
        map.put(a(org.bouncycastle.pqc.crypto.xmss.n.SHAKE128, 32, 16, 67, 60, 6), new a(16777217, "XMSSMT_SHAKE128_W16_H60_D6"));
        map.put(a(org.bouncycastle.pqc.crypto.xmss.n.SHAKE128, 32, 16, 67, 60, 12), new a(16777217, "XMSSMT_SHAKE128_W16_H60_D12"));
        map.put(a(org.bouncycastle.pqc.crypto.xmss.n.SHAKE256, 64, 16, 131, 20, 2), new a(16777217, "XMSSMT_SHAKE256_W16_H20_D2"));
        map.put(a(org.bouncycastle.pqc.crypto.xmss.n.SHAKE256, 64, 16, 131, 20, 4), new a(16777217, "XMSSMT_SHAKE256_W16_H20_D4"));
        map.put(a(org.bouncycastle.pqc.crypto.xmss.n.SHAKE256, 64, 16, 131, 40, 2), new a(16777217, "XMSSMT_SHAKE256_W16_H40_D2"));
        map.put(a(org.bouncycastle.pqc.crypto.xmss.n.SHAKE256, 64, 16, 131, 40, 4), new a(16777217, "XMSSMT_SHAKE256_W16_H40_D4"));
        map.put(a(org.bouncycastle.pqc.crypto.xmss.n.SHAKE256, 64, 16, 131, 40, 8), new a(16777217, "XMSSMT_SHAKE256_W16_H40_D8"));
        map.put(a(org.bouncycastle.pqc.crypto.xmss.n.SHAKE256, 64, 16, 131, 60, 3), new a(16777217, "XMSSMT_SHAKE256_W16_H60_D3"));
        map.put(a(org.bouncycastle.pqc.crypto.xmss.n.SHAKE256, 64, 16, 131, 60, 6), new a(16777217, "XMSSMT_SHAKE256_W16_H60_D6"));
        map.put(a(org.bouncycastle.pqc.crypto.xmss.n.SHAKE256, 64, 16, 131, 60, 12), new a(16777217, "XMSSMT_SHAKE256_W16_H60_D12"));
        f37089c = DesugarCollections.unmodifiableMap(map);
    }

    public a(int i10, String str) {
        this.f37090a = i10;
        this.f37091b = str;
    }

    public static String a(String str, int i10, int i11, int i12, int i13, int i14) {
        if (str == null) {
            throw new NullPointerException("algorithmName == null");
        }
        return str + "-" + i10 + "-" + i11 + "-" + i12 + "-" + i13 + "-" + i14;
    }

    public static a lookup(String str, int i10, int i11, int i12, int i13, int i14) {
        if (str != null) {
            return (a) f37089c.get(a(str, i10, i11, i12, i13, i14));
        }
        throw new NullPointerException("algorithmName == null");
    }

    @Override // org.spongycastle.pqc.crypto.xmss.r
    public int getOid() {
        return this.f37090a;
    }

    @Override // org.spongycastle.pqc.crypto.xmss.r
    public String toString() {
        return this.f37091b;
    }
}
