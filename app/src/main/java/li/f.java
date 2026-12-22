package li;

import org.bouncycastle.pqc.legacy.math.linearalgebra.l;
import org.bouncycastle.pqc.legacy.math.linearalgebra.m;
import org.bouncycastle.pqc.legacy.math.linearalgebra.o;

/* JADX INFO: loaded from: classes7.dex */
public class f extends d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f33006c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f33007d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public org.bouncycastle.pqc.legacy.math.linearalgebra.e f33008e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public m f33009f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public org.bouncycastle.pqc.legacy.math.linearalgebra.c f33010g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public l f33011h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public l f33012i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public org.bouncycastle.pqc.legacy.math.linearalgebra.c f33013j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public m[] f33014k;

    public f(int i10, int i11, org.bouncycastle.pqc.legacy.math.linearalgebra.e eVar, m mVar, l lVar, l lVar2, org.bouncycastle.pqc.legacy.math.linearalgebra.c cVar) {
        super(true, null);
        this.f33007d = i11;
        this.f33006c = i10;
        this.f33008e = eVar;
        this.f33009f = mVar;
        this.f33010g = cVar;
        this.f33011h = lVar;
        this.f33012i = lVar2;
        this.f33013j = org.bouncycastle.pqc.legacy.math.linearalgebra.g.createCanonicalCheckMatrix(eVar, mVar);
        this.f33014k = new o(eVar, mVar).getSquareRootMatrix();
    }

    public org.bouncycastle.pqc.legacy.math.linearalgebra.e getField() {
        return this.f33008e;
    }

    public m getGoppaPoly() {
        return this.f33009f;
    }

    public org.bouncycastle.pqc.legacy.math.linearalgebra.c getH() {
        return this.f33013j;
    }

    public int getK() {
        return this.f33007d;
    }

    public int getN() {
        return this.f33006c;
    }

    public l getP1() {
        return this.f33011h;
    }

    public l getP2() {
        return this.f33012i;
    }

    public m[] getQInv() {
        return this.f33014k;
    }

    public org.bouncycastle.pqc.legacy.math.linearalgebra.c getSInv() {
        return this.f33010g;
    }

    public f(int i10, int i11, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, byte[] bArr6, byte[][] bArr7) {
        super(true, null);
        this.f33006c = i10;
        this.f33007d = i11;
        org.bouncycastle.pqc.legacy.math.linearalgebra.e eVar = new org.bouncycastle.pqc.legacy.math.linearalgebra.e(bArr);
        this.f33008e = eVar;
        this.f33009f = new m(eVar, bArr2);
        this.f33010g = new org.bouncycastle.pqc.legacy.math.linearalgebra.c(bArr3);
        this.f33011h = new l(bArr4);
        this.f33012i = new l(bArr5);
        this.f33013j = new org.bouncycastle.pqc.legacy.math.linearalgebra.c(bArr6);
        this.f33014k = new m[bArr7.length];
        for (int i12 = 0; i12 < bArr7.length; i12++) {
            this.f33014k[i12] = new m(this.f33008e, bArr7[i12]);
        }
    }
}
