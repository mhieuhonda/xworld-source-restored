package yl;

/* JADX INFO: loaded from: classes7.dex */
public class e extends b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public short[][] f48019c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public short[][] f48020d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public short[] f48021e;

    public e(int i10, short[][] sArr, short[][] sArr2, short[] sArr3) {
        super(false, i10);
        this.f48019c = sArr;
        this.f48020d = sArr2;
        this.f48021e = sArr3;
    }

    public short[][] getCoeffQuadratic() {
        return this.f48019c;
    }

    public short[] getCoeffScalar() {
        return this.f48021e;
    }

    public short[][] getCoeffSingular() {
        return this.f48020d;
    }
}
