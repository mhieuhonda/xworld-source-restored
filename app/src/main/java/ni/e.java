package ni;

/* JADX INFO: loaded from: classes7.dex */
public abstract class e extends i {
    public e(int i10, int i11, int i12, int i13, int i14) {
        super(i10, i11, i12, i13, i14);
    }

    @Override // ni.i
    public org.bouncycastle.pqc.math.ntru.e createPolynomial() {
        return new org.bouncycastle.pqc.math.ntru.b(this);
    }

    @Override // ni.i
    public int sampleFgBytes() {
        return sampleIidBytes() + sampleFixedTypeBytes();
    }

    @Override // ni.i
    public int sampleRmBytes() {
        return sampleIidBytes() + sampleFixedTypeBytes();
    }

    public int weight() {
        return (q() / 8) - 2;
    }
}
