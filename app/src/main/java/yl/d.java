package yl;

/* JADX INFO: loaded from: classes7.dex */
public class d extends b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public short[][] f48013c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public short[] f48014d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public short[][] f48015e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public short[] f48016f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int[] f48017g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public a[] f48018h;

    public d(short[][] sArr, short[] sArr2, short[][] sArr3, short[] sArr4, int[] iArr, a[] aVarArr) {
        super(true, iArr[iArr.length - 1] - iArr[0]);
        this.f48013c = sArr;
        this.f48014d = sArr2;
        this.f48015e = sArr3;
        this.f48016f = sArr4;
        this.f48017g = iArr;
        this.f48018h = aVarArr;
    }

    public short[] getB1() {
        return this.f48014d;
    }

    public short[] getB2() {
        return this.f48016f;
    }

    public short[][] getInvA1() {
        return this.f48013c;
    }

    public short[][] getInvA2() {
        return this.f48015e;
    }

    public a[] getLayers() {
        return this.f48018h;
    }

    public int[] getVi() {
        return this.f48017g;
    }
}
