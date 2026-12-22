package eg;

import java.math.BigInteger;
import org.bouncycastle.util.b;

/* JADX INFO: loaded from: classes7.dex */
public class s0 extends b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b.a f24501d = new b.a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final BigInteger f24502e = new BigInteger("8138e8a0fcf3a4e84a771d40fd305d7f4aa59306d7251de54d98af8fe95729a1f73d893fa424cd2edc8636a6c3285e022b0e3866a565ae8108eed8591cd4fe8d2ce86165a978d719ebf647f362d33fca29cd179fb42401cbaf3df0c614056f9c8f3cfd51e474afb6bc6974f78db8aba8e9e517fded658591ab7502bd41849462f", 16);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public BigInteger f24503b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public BigInteger f24504c;

    public s0(boolean z10, BigInteger bigInteger, BigInteger bigInteger2) {
        this(z10, bigInteger, bigInteger2, false);
    }

    public static int a(int i10) {
        if (i10 >= 1536) {
            return 3;
        }
        if (i10 >= 1024) {
            return 4;
        }
        return i10 >= 512 ? 7 : 50;
    }

    public static boolean b(BigInteger bigInteger) {
        BigInteger bigInteger2 = f24502e;
        if (bigInteger.bitLength() < bigInteger2.bitLength()) {
            bigInteger2 = bigInteger;
            bigInteger = bigInteger2;
        }
        return !org.bouncycastle.util.b.modOddIsCoprimeVar(bigInteger, bigInteger2);
    }

    public static BigInteger c(BigInteger bigInteger, boolean z10) {
        if (!z10) {
            if ((bigInteger.intValue() & 1) == 0) {
                throw new IllegalArgumentException("RSA modulus is even");
            }
            if (org.bouncycastle.util.o.isOverrideSet("org.bouncycastle.rsa.allow_unsafe_mod")) {
                return bigInteger;
            }
            if (org.bouncycastle.util.o.asInteger("org.bouncycastle.rsa.max_size", 16384) < bigInteger.bitLength()) {
                throw new IllegalArgumentException("RSA modulus out of range");
            }
            if (b(bigInteger)) {
                throw new IllegalArgumentException("RSA modulus has a small prime factor");
            }
            int iAsInteger = org.bouncycastle.util.o.asInteger("org.bouncycastle.rsa.max_mr_tests", a(bigInteger.bitLength() / 2));
            if (iAsInteger > 0 && !eh.a.enhancedMRProbablePrimeTest(bigInteger, org.bouncycastle.crypto.i.getSecureRandom(), iAsInteger).isProvablyComposite()) {
                throw new IllegalArgumentException("RSA modulus is not composite");
            }
        }
        f24501d.add(bigInteger);
        return bigInteger;
    }

    public BigInteger getExponent() {
        return this.f24504c;
    }

    public BigInteger getModulus() {
        return this.f24503b;
    }

    public s0(boolean z10, BigInteger bigInteger, BigInteger bigInteger2, boolean z11) {
        super(z10);
        if (!z10 && (bigInteger2.intValue() & 1) == 0) {
            throw new IllegalArgumentException("RSA publicExponent is even");
        }
        this.f24503b = f24501d.contains(bigInteger) ? bigInteger : c(bigInteger, z11);
        this.f24504c = bigInteger2;
    }
}
