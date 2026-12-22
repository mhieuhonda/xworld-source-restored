package li;

import org.bouncycastle.pqc.legacy.math.linearalgebra.l;
import org.bouncycastle.pqc.legacy.math.linearalgebra.m;
import org.bouncycastle.pqc.legacy.math.linearalgebra.o;

/* JADX INFO: loaded from: classes7.dex */
public class b extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f32990c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f32991d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public org.bouncycastle.pqc.legacy.math.linearalgebra.e f32992e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public m f32993f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public l f32994g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public org.bouncycastle.pqc.legacy.math.linearalgebra.c f32995h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public m[] f32996i;

    public b(int i10, int i11, org.bouncycastle.pqc.legacy.math.linearalgebra.e eVar, m mVar, org.bouncycastle.pqc.legacy.math.linearalgebra.c cVar, l lVar, String str) {
        super(true, str);
        this.f32990c = i10;
        this.f32991d = i11;
        this.f32992e = eVar;
        this.f32993f = mVar;
        this.f32995h = cVar;
        this.f32994g = lVar;
        this.f32996i = new o(eVar, mVar).getSquareRootMatrix();
    }

    public org.bouncycastle.pqc.legacy.math.linearalgebra.e getField() {
        return this.f32992e;
    }

    public m getGoppaPoly() {
        return this.f32993f;
    }

    public org.bouncycastle.pqc.legacy.math.linearalgebra.c getH() {
        return this.f32995h;
    }

    public int getK() {
        return this.f32991d;
    }

    public int getN() {
        return this.f32990c;
    }

    public l getP() {
        return this.f32994g;
    }

    public m[] getQInv() {
        return this.f32996i;
    }

    public int getT() {
        return this.f32993f.getDegree();
    }

    public b(int i10, int i11, org.bouncycastle.pqc.legacy.math.linearalgebra.e eVar, m mVar, l lVar, String str) {
        this(i10, i11, eVar, mVar, org.bouncycastle.pqc.legacy.math.linearalgebra.g.createCanonicalCheckMatrix(eVar, mVar), lVar, str);
    }
}
