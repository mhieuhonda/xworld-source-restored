package wl;

/* JADX INFO: loaded from: classes7.dex */
public class g extends d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f47592c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f47593d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public org.spongycastle.pqc.math.linearalgebra.c f47594e;

    public g(int i10, int i11, org.spongycastle.pqc.math.linearalgebra.c cVar) {
        super(false, null);
        this.f47592c = i10;
        this.f47593d = i11;
        this.f47594e = new org.spongycastle.pqc.math.linearalgebra.c(cVar);
    }

    public org.spongycastle.pqc.math.linearalgebra.c getG() {
        return this.f47594e;
    }

    public int getK() {
        return this.f47594e.getNumRows();
    }

    public int getN() {
        return this.f47592c;
    }

    public int getT() {
        return this.f47593d;
    }
}
