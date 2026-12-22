package wl;

/* JADX INFO: loaded from: classes7.dex */
public class c extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f47574c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f47575d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public org.spongycastle.pqc.math.linearalgebra.c f47576e;

    public c(int i10, int i11, org.spongycastle.pqc.math.linearalgebra.c cVar, String str) {
        super(false, str);
        this.f47574c = i10;
        this.f47575d = i11;
        this.f47576e = new org.spongycastle.pqc.math.linearalgebra.c(cVar);
    }

    public org.spongycastle.pqc.math.linearalgebra.c getG() {
        return this.f47576e;
    }

    public int getK() {
        return this.f47576e.getNumRows();
    }

    public int getN() {
        return this.f47574c;
    }

    public int getT() {
        return this.f47575d;
    }
}
