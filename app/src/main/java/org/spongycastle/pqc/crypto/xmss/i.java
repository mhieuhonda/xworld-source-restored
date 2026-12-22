package org.spongycastle.pqc.crypto.xmss;

/* JADX INFO: loaded from: classes7.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f37121a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final org.spongycastle.crypto.l f37122b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f37123c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f37124d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f37125e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f37126f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f37127g;

    public i(org.spongycastle.crypto.l lVar) {
        if (lVar == null) {
            throw new NullPointerException("digest == null");
        }
        this.f37122b = lVar;
        int digestSize = w.getDigestSize(lVar);
        this.f37123c = digestSize;
        this.f37124d = 16;
        int iCeil = (int) Math.ceil(((double) (digestSize * 8)) / ((double) w.log2(16)));
        this.f37126f = iCeil;
        int iFloor = ((int) Math.floor(w.log2((16 - 1) * iCeil) / w.log2(16))) + 1;
        this.f37127g = iFloor;
        int i10 = iCeil + iFloor;
        this.f37125e = i10;
        h hVarLookup = h.lookup(lVar.getAlgorithmName(), digestSize, 16, i10);
        this.f37121a = hVarLookup;
        if (hVarLookup != null) {
            return;
        }
        throw new IllegalArgumentException("cannot find OID for digest algorithm: " + lVar.getAlgorithmName());
    }

    public org.spongycastle.crypto.l getDigest() {
        return this.f37122b;
    }

    public int getDigestSize() {
        return this.f37123c;
    }

    public int getLen() {
        return this.f37125e;
    }

    public int getLen1() {
        return this.f37126f;
    }

    public int getLen2() {
        return this.f37127g;
    }

    public r getOid() {
        return this.f37121a;
    }

    public int getWinternitzParameter() {
        return this.f37124d;
    }
}
