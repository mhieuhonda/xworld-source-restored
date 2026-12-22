package il;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class x implements org.spongycastle.crypto.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public BigInteger f25785a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public BigInteger f25786b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public BigInteger f25787c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a0 f25788d;

    public x(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        this.f25785a = bigInteger;
        this.f25786b = bigInteger2;
        this.f25787c = bigInteger3;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return xVar.getP().equals(this.f25785a) && xVar.getQ().equals(this.f25786b) && xVar.getA().equals(this.f25787c);
    }

    public BigInteger getA() {
        return this.f25787c;
    }

    public BigInteger getP() {
        return this.f25785a;
    }

    public BigInteger getQ() {
        return this.f25786b;
    }

    public a0 getValidationParameters() {
        return this.f25788d;
    }

    public int hashCode() {
        return (this.f25785a.hashCode() ^ this.f25786b.hashCode()) ^ this.f25787c.hashCode();
    }

    public x(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, a0 a0Var) {
        this.f25787c = bigInteger3;
        this.f25785a = bigInteger;
        this.f25786b = bigInteger2;
        this.f25788d = a0Var;
    }
}
