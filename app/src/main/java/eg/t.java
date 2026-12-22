package eg;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class t extends r {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final BigInteger f24505c;

    public t(BigInteger bigInteger, p pVar) {
        super(true, pVar);
        this.f24505c = pVar.validatePrivateScalar(bigInteger);
    }

    public BigInteger getD() {
        return this.f24505c;
    }
}
