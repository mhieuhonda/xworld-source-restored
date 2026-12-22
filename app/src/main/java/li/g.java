package li;

/* JADX INFO: loaded from: classes7.dex */
public class g extends d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f33015c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f33016d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public org.bouncycastle.pqc.legacy.math.linearalgebra.c f33017e;

    public g(int i10, int i11, org.bouncycastle.pqc.legacy.math.linearalgebra.c cVar) {
        super(false, null);
        this.f33015c = i10;
        this.f33016d = i11;
        this.f33017e = new org.bouncycastle.pqc.legacy.math.linearalgebra.c(cVar);
    }

    public org.bouncycastle.pqc.legacy.math.linearalgebra.c getG() {
        return this.f33017e;
    }

    public int getK() {
        return this.f33017e.getNumRows();
    }

    public int getN() {
        return this.f33015c;
    }

    public int getT() {
        return this.f33016d;
    }
}
