package ni;

/* JADX INFO: loaded from: classes7.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f33957a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f33958b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f33959c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f33960d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f33961e;

    public i(int i10, int i11, int i12, int i13, int i14) {
        this.f33957a = i10;
        this.f33958b = i11;
        this.f33959c = i12;
        this.f33960d = i13;
        this.f33961e = i14;
    }

    public abstract org.bouncycastle.pqc.math.ntru.e createPolynomial();

    public int logQ() {
        return this.f33958b;
    }

    public int n() {
        return this.f33957a;
    }

    public int ntruCiphertextBytes() {
        return owcpaBytes();
    }

    public int ntruPublicKeyBytes() {
        return owcpaPublicKeyBytes();
    }

    public int ntruSecretKeyBytes() {
        return owcpaSecretKeyBytes() + this.f33960d;
    }

    public int owcpaBytes() {
        return ((this.f33958b * packDegree()) + 7) / 8;
    }

    public int owcpaMsgBytes() {
        return packTrinaryBytes() * 2;
    }

    public int owcpaPublicKeyBytes() {
        return ((this.f33958b * packDegree()) + 7) / 8;
    }

    public int owcpaSecretKeyBytes() {
        return (packTrinaryBytes() * 2) + owcpaPublicKeyBytes();
    }

    public int packDegree() {
        return this.f33957a - 1;
    }

    public int packTrinaryBytes() {
        return (packDegree() + 4) / 5;
    }

    public int prfKeyBytes() {
        return this.f33960d;
    }

    public int q() {
        return 1 << this.f33958b;
    }

    public abstract int sampleFgBytes();

    public int sampleFixedTypeBytes() {
        return (((this.f33957a - 1) * 30) + 7) / 8;
    }

    public int sampleIidBytes() {
        return this.f33957a - 1;
    }

    public abstract int sampleRmBytes();

    public int seedBytes() {
        return this.f33959c;
    }

    public int sharedKeyBytes() {
        return this.f33961e;
    }
}
