package ni;

/* JADX INFO: loaded from: classes7.dex */
public abstract class h extends i {
    public h(int i10, int i11, int i12, int i13, int i14) {
        super(i10, i11, i12, i13, i14);
    }

    @Override // ni.i
    public org.bouncycastle.pqc.math.ntru.e createPolynomial() {
        return n() == 1373 ? new org.bouncycastle.pqc.math.ntru.c(this) : new org.bouncycastle.pqc.math.ntru.d(this);
    }

    @Override // ni.i
    public int sampleFgBytes() {
        return sampleIidBytes() * 2;
    }

    @Override // ni.i
    public int sampleRmBytes() {
        return sampleIidBytes() * 2;
    }
}
