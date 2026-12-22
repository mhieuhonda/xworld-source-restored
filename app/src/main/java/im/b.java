package im;

import java.security.spec.KeySpec;

/* JADX INFO: loaded from: classes7.dex */
public class b implements KeySpec {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public short[][] f25797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public short[][] f25798b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public short[] f25799c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f25800d;

    public b(int i10, short[][] sArr, short[][] sArr2, short[] sArr3) {
        this.f25800d = i10;
        this.f25797a = sArr;
        this.f25798b = sArr2;
        this.f25799c = sArr3;
    }

    public short[][] getCoeffQuadratic() {
        return this.f25797a;
    }

    public short[] getCoeffScalar() {
        return this.f25799c;
    }

    public short[][] getCoeffSingular() {
        return this.f25798b;
    }

    public int getDocLength() {
        return this.f25800d;
    }
}
