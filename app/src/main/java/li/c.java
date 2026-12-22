package li;

/* JADX INFO: loaded from: classes7.dex */
public class c extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f32997c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f32998d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public org.bouncycastle.pqc.legacy.math.linearalgebra.c f32999e;

    public c(int i10, int i11, org.bouncycastle.pqc.legacy.math.linearalgebra.c cVar, String str) {
        super(false, str);
        this.f32997c = i10;
        this.f32998d = i11;
        this.f32999e = new org.bouncycastle.pqc.legacy.math.linearalgebra.c(cVar);
    }

    public org.bouncycastle.pqc.legacy.math.linearalgebra.c getG() {
        return this.f32999e;
    }

    public int getK() {
        return this.f32999e.getNumRows();
    }

    public int getN() {
        return this.f32997c;
    }

    public int getT() {
        return this.f32998d;
    }
}
