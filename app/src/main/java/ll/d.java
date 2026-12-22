package ll;

import java.math.BigInteger;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes7.dex */
public class d implements a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final BigInteger f33032c = BigInteger.valueOf(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public BigInteger f33033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public SecureRandom f33034b;

    @Override // ll.a
    public void init(BigInteger bigInteger, SecureRandom secureRandom) {
        this.f33033a = bigInteger;
        this.f33034b = secureRandom;
    }

    @Override // ll.a
    public boolean isDeterministic() {
        return false;
    }

    @Override // ll.a
    public BigInteger nextK() {
        int iBitLength = this.f33033a.bitLength();
        while (true) {
            BigInteger bigInteger = new BigInteger(iBitLength, this.f33034b);
            if (!bigInteger.equals(f33032c) && bigInteger.compareTo(this.f33033a) < 0) {
                return bigInteger;
            }
        }
    }

    @Override // ll.a
    public void init(BigInteger bigInteger, BigInteger bigInteger2, byte[] bArr) {
        throw new IllegalStateException("Operation not supported");
    }
}
