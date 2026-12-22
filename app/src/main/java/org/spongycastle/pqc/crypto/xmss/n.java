package org.spongycastle.pqc.crypto.xmss;

/* JADX INFO: loaded from: classes7.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f37139a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f37140b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f37141c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f37142d;

    public n(int i10, int i11, org.spongycastle.crypto.l lVar) {
        this.f37141c = i10;
        this.f37142d = i11;
        this.f37140b = new s(a(i10, i11), lVar);
        this.f37139a = a.lookup(getDigest().getAlgorithmName(), getDigestSize(), getWinternitzParameter(), getLen(), getHeight(), i11);
    }

    public static int a(int i10, int i11) {
        if (i10 < 2) {
            throw new IllegalArgumentException("totalHeight must be > 1");
        }
        if (i10 % i11 != 0) {
            throw new IllegalArgumentException("layers must divide totalHeight without remainder");
        }
        int i12 = i10 / i11;
        if (i12 != 1) {
            return i12;
        }
        throw new IllegalArgumentException("height / layers must be greater than 1");
    }

    public org.spongycastle.crypto.l getDigest() {
        return this.f37140b.getDigest();
    }

    public int getDigestSize() {
        return this.f37140b.getDigestSize();
    }

    public int getHeight() {
        return this.f37141c;
    }

    public int getLayers() {
        return this.f37142d;
    }

    public int getLen() {
        return this.f37140b.c().getParams().getLen();
    }

    public g getWOTSPlus() {
        return this.f37140b.c();
    }

    public int getWinternitzParameter() {
        return this.f37140b.getWinternitzParameter();
    }

    public s getXMSSParameters() {
        return this.f37140b;
    }
}
