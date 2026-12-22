package im;

import java.security.spec.KeySpec;

/* JADX INFO: loaded from: classes7.dex */
public class a implements KeySpec {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public short[][] f25791a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public short[] f25792b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public short[][] f25793c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public short[] f25794d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[] f25795e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public yl.a[] f25796f;

    public a(short[][] sArr, short[] sArr2, short[][] sArr3, short[] sArr4, int[] iArr, yl.a[] aVarArr) {
        this.f25791a = sArr;
        this.f25792b = sArr2;
        this.f25793c = sArr3;
        this.f25794d = sArr4;
        this.f25795e = iArr;
        this.f25796f = aVarArr;
    }

    public short[] getB1() {
        return this.f25792b;
    }

    public short[] getB2() {
        return this.f25794d;
    }

    public short[][] getInvA1() {
        return this.f25791a;
    }

    public short[][] getInvA2() {
        return this.f25793c;
    }

    public yl.a[] getLayers() {
        return this.f25796f;
    }

    public int[] getVi() {
        return this.f25795e;
    }
}
