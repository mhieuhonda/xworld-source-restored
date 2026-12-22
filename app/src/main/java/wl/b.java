package wl;

import org.spongycastle.pqc.math.linearalgebra.l;
import org.spongycastle.pqc.math.linearalgebra.m;
import org.spongycastle.pqc.math.linearalgebra.o;

/* JADX INFO: loaded from: classes7.dex */
public class b extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f47567c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f47568d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public org.spongycastle.pqc.math.linearalgebra.e f47569e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public m f47570f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public l f47571g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public org.spongycastle.pqc.math.linearalgebra.c f47572h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public m[] f47573i;

    public b(int i10, int i11, org.spongycastle.pqc.math.linearalgebra.e eVar, m mVar, l lVar, String str) {
        this(i10, i11, eVar, mVar, org.spongycastle.pqc.math.linearalgebra.g.createCanonicalCheckMatrix(eVar, mVar), lVar, str);
    }

    public org.spongycastle.pqc.math.linearalgebra.e getField() {
        return this.f47569e;
    }

    public m getGoppaPoly() {
        return this.f47570f;
    }

    public org.spongycastle.pqc.math.linearalgebra.c getH() {
        return this.f47572h;
    }

    public int getK() {
        return this.f47568d;
    }

    public int getN() {
        return this.f47567c;
    }

    public l getP() {
        return this.f47571g;
    }

    public m[] getQInv() {
        return this.f47573i;
    }

    public int getT() {
        return this.f47570f.getDegree();
    }

    public b(int i10, int i11, org.spongycastle.pqc.math.linearalgebra.e eVar, m mVar, org.spongycastle.pqc.math.linearalgebra.c cVar, l lVar, String str) {
        super(true, str);
        this.f47567c = i10;
        this.f47568d = i11;
        this.f47569e = eVar;
        this.f47570f = mVar;
        this.f47572h = cVar;
        this.f47571g = lVar;
        this.f47573i = new o(eVar, mVar).getSquareRootMatrix();
    }
}
