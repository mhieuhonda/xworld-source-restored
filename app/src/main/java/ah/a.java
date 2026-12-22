package ah;

import java.math.BigInteger;
import javax.crypto.spec.DHParameterSpec;

/* JADX INFO: loaded from: classes7.dex */
public class a extends DHParameterSpec {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BigInteger f367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final BigInteger f368b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f369c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public eg.h f370d;

    public a(eg.e eVar) {
        this(eVar.getP(), eVar.getQ(), eVar.getG(), eVar.getJ(), eVar.getM(), eVar.getL());
        this.f370d = eVar.getValidationParameters();
    }

    public eg.e getDomainParameters() {
        return new eg.e(getP(), getG(), this.f367a, this.f369c, getL(), this.f368b, this.f370d);
    }

    public BigInteger getJ() {
        return this.f368b;
    }

    public int getM() {
        return this.f369c;
    }

    public BigInteger getQ() {
        return this.f367a;
    }

    public a(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        this(bigInteger, bigInteger2, bigInteger3, null, 0);
    }

    public a(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, int i10) {
        this(bigInteger, bigInteger2, bigInteger3, null, i10);
    }

    public a(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, int i10) {
        this(bigInteger, bigInteger2, bigInteger3, bigInteger4, 0, i10);
    }

    public a(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, int i10, int i11) {
        super(bigInteger, bigInteger3, i11);
        this.f367a = bigInteger2;
        this.f368b = bigInteger4;
        this.f369c = i10;
    }
}
