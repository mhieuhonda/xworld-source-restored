package il;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class i implements org.spongycastle.crypto.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public BigInteger f25748a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public BigInteger f25749b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public BigInteger f25750c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public l f25751d;

    public i(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        this.f25748a = bigInteger3;
        this.f25750c = bigInteger;
        this.f25749b = bigInteger2;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return iVar.getP().equals(this.f25750c) && iVar.getQ().equals(this.f25749b) && iVar.getG().equals(this.f25748a);
    }

    public BigInteger getG() {
        return this.f25748a;
    }

    public BigInteger getP() {
        return this.f25750c;
    }

    public BigInteger getQ() {
        return this.f25749b;
    }

    public l getValidationParameters() {
        return this.f25751d;
    }

    public int hashCode() {
        return (getP().hashCode() ^ getQ().hashCode()) ^ getG().hashCode();
    }

    public i(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, l lVar) {
        this.f25748a = bigInteger3;
        this.f25750c = bigInteger;
        this.f25749b = bigInteger2;
        this.f25751d = lVar;
    }
}
