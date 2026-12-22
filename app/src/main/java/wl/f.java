package wl;

import org.spongycastle.pqc.math.linearalgebra.l;
import org.spongycastle.pqc.math.linearalgebra.m;
import org.spongycastle.pqc.math.linearalgebra.o;

/* JADX INFO: loaded from: classes7.dex */
public class f extends d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f47583c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f47584d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public org.spongycastle.pqc.math.linearalgebra.e f47585e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public m f47586f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public org.spongycastle.pqc.math.linearalgebra.c f47587g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public l f47588h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public l f47589i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public org.spongycastle.pqc.math.linearalgebra.c f47590j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public m[] f47591k;

    public f(int i10, int i11, org.spongycastle.pqc.math.linearalgebra.e eVar, m mVar, l lVar, l lVar2, org.spongycastle.pqc.math.linearalgebra.c cVar) {
        super(true, null);
        this.f47584d = i11;
        this.f47583c = i10;
        this.f47585e = eVar;
        this.f47586f = mVar;
        this.f47587g = cVar;
        this.f47588h = lVar;
        this.f47589i = lVar2;
        this.f47590j = org.spongycastle.pqc.math.linearalgebra.g.createCanonicalCheckMatrix(eVar, mVar);
        this.f47591k = new o(eVar, mVar).getSquareRootMatrix();
    }

    public org.spongycastle.pqc.math.linearalgebra.e getField() {
        return this.f47585e;
    }

    public m getGoppaPoly() {
        return this.f47586f;
    }

    public org.spongycastle.pqc.math.linearalgebra.c getH() {
        return this.f47590j;
    }

    public int getK() {
        return this.f47584d;
    }

    public int getN() {
        return this.f47583c;
    }

    public l getP1() {
        return this.f47588h;
    }

    public l getP2() {
        return this.f47589i;
    }

    public m[] getQInv() {
        return this.f47591k;
    }

    public org.spongycastle.pqc.math.linearalgebra.c getSInv() {
        return this.f47587g;
    }

    public f(int i10, int i11, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, byte[] bArr6, byte[][] bArr7) {
        super(true, null);
        this.f47583c = i10;
        this.f47584d = i11;
        org.spongycastle.pqc.math.linearalgebra.e eVar = new org.spongycastle.pqc.math.linearalgebra.e(bArr);
        this.f47585e = eVar;
        this.f47586f = new m(eVar, bArr2);
        this.f47587g = new org.spongycastle.pqc.math.linearalgebra.c(bArr3);
        this.f47588h = new l(bArr4);
        this.f47589i = new l(bArr5);
        this.f47590j = new org.spongycastle.pqc.math.linearalgebra.c(bArr6);
        this.f47591k = new m[bArr7.length];
        for (int i12 = 0; i12 < bArr7.length; i12++) {
            this.f47591k[i12] = new m(this.f47585e, bArr7[i12]);
        }
    }
}
