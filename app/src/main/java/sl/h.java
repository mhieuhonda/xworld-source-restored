package sl;

import java.math.BigInteger;
import java.security.spec.AlgorithmParameterSpec;

/* JADX INFO: loaded from: classes7.dex */
public class h implements AlgorithmParameterSpec {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public BigInteger f45663a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public BigInteger f45664b;

    public h(BigInteger bigInteger, BigInteger bigInteger2) {
        this.f45663a = bigInteger;
        this.f45664b = bigInteger2;
    }

    public BigInteger getG() {
        return this.f45664b;
    }

    public BigInteger getP() {
        return this.f45663a;
    }
}
