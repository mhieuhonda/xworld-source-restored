package dh;

import java.math.BigInteger;
import java.security.spec.AlgorithmParameterSpec;

/* JADX INFO: loaded from: classes7.dex */
public class h implements AlgorithmParameterSpec {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public BigInteger f24231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public BigInteger f24232b;

    public h(BigInteger bigInteger, BigInteger bigInteger2) {
        this.f24231a = bigInteger;
        this.f24232b = bigInteger2;
    }

    public BigInteger getG() {
        return this.f24232b;
    }

    public BigInteger getP() {
        return this.f24231a;
    }
}
