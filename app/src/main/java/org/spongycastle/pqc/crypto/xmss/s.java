package org.spongycastle.pqc.crypto.xmss;

/* JADX INFO: loaded from: classes7.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f37166a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f37167b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f37168c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f37169d;

    public s(int i10, org.spongycastle.crypto.l lVar) {
        if (i10 < 2) {
            throw new IllegalArgumentException("height must be >= 2");
        }
        if (lVar == null) {
            throw new NullPointerException("digest == null");
        }
        g gVar = new g(new i(lVar));
        this.f37167b = gVar;
        this.f37168c = i10;
        this.f37169d = a();
        this.f37166a = b.lookup(getDigest().getAlgorithmName(), getDigestSize(), getWinternitzParameter(), gVar.getParams().getLen(), i10);
    }

    public final int a() {
        int i10 = 2;
        while (true) {
            int i11 = this.f37168c;
            if (i10 > i11) {
                throw new IllegalStateException("should never happen...");
            }
            if ((i11 - i10) % 2 == 0) {
                return i10;
            }
            i10++;
        }
    }

    public int b() {
        return this.f37169d;
    }

    public g c() {
        return this.f37167b;
    }

    public org.spongycastle.crypto.l getDigest() {
        return this.f37167b.getParams().getDigest();
    }

    public int getDigestSize() {
        return this.f37167b.getParams().getDigestSize();
    }

    public int getHeight() {
        return this.f37168c;
    }

    public int getWinternitzParameter() {
        return this.f37167b.getParams().getWinternitzParameter();
    }
}
