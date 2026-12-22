package hg;

import java.math.BigInteger;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes7.dex */
public class e implements a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final BigInteger f25511c = BigInteger.valueOf(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public BigInteger f25512a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public SecureRandom f25513b;

    @Override // hg.a
    public void init(BigInteger bigInteger, BigInteger bigInteger2, byte[] bArr) {
        throw new IllegalStateException("Operation not supported");
    }

    @Override // hg.a
    public boolean isDeterministic() {
        return false;
    }

    @Override // hg.a
    public BigInteger nextK() {
        int iBitLength = this.f25512a.bitLength();
        while (true) {
            BigInteger bigIntegerCreateRandomBigInteger = org.bouncycastle.util.b.createRandomBigInteger(iBitLength, this.f25513b);
            if (!bigIntegerCreateRandomBigInteger.equals(f25511c) && bigIntegerCreateRandomBigInteger.compareTo(this.f25512a) < 0) {
                return bigIntegerCreateRandomBigInteger;
            }
        }
    }

    @Override // hg.a
    public void init(BigInteger bigInteger, SecureRandom secureRandom) {
        this.f25512a = bigInteger;
        this.f25513b = secureRandom;
    }
}
