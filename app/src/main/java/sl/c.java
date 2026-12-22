package sl;

import java.math.BigInteger;
import java.security.spec.ECField;
import java.security.spec.ECFieldF2m;
import java.security.spec.ECFieldFp;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.EllipticCurve;

/* JADX INFO: loaded from: classes7.dex */
public class c extends ECParameterSpec {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f45654a;

    public c(String str, org.spongycastle.math.ec.d dVar, org.spongycastle.math.ec.g gVar, BigInteger bigInteger) {
        super(a(dVar, null), c(gVar), bigInteger, 1);
        this.f45654a = str;
    }

    public static EllipticCurve a(org.spongycastle.math.ec.d dVar, byte[] bArr) {
        return new EllipticCurve(b(dVar.getField()), dVar.getA().toBigInteger(), dVar.getB().toBigInteger(), bArr);
    }

    public static ECField b(org.spongycastle.math.field.b bVar) {
        if (org.spongycastle.math.ec.b.isFpField(bVar)) {
            return new ECFieldFp(bVar.getCharacteristic());
        }
        org.spongycastle.math.field.f minimalPolynomial = ((org.spongycastle.math.field.g) bVar).getMinimalPolynomial();
        int[] exponentsPresent = minimalPolynomial.getExponentsPresent();
        return new ECFieldF2m(minimalPolynomial.getDegree(), org.spongycastle.util.a.reverse(org.spongycastle.util.a.copyOfRange(exponentsPresent, 1, exponentsPresent.length - 1)));
    }

    public static ECPoint c(org.spongycastle.math.ec.g gVar) {
        org.spongycastle.math.ec.g gVarNormalize = gVar.normalize();
        return new ECPoint(gVarNormalize.getAffineXCoord().toBigInteger(), gVarNormalize.getAffineYCoord().toBigInteger());
    }

    public String getName() {
        return this.f45654a;
    }

    public c(String str, EllipticCurve ellipticCurve, ECPoint eCPoint, BigInteger bigInteger) {
        super(ellipticCurve, eCPoint, bigInteger, 1);
        this.f45654a = str;
    }

    public c(String str, org.spongycastle.math.ec.d dVar, org.spongycastle.math.ec.g gVar, BigInteger bigInteger, BigInteger bigInteger2) {
        super(a(dVar, null), c(gVar), bigInteger, bigInteger2.intValue());
        this.f45654a = str;
    }

    public c(String str, EllipticCurve ellipticCurve, ECPoint eCPoint, BigInteger bigInteger, BigInteger bigInteger2) {
        super(ellipticCurve, eCPoint, bigInteger, bigInteger2.intValue());
        this.f45654a = str;
    }

    public c(String str, org.spongycastle.math.ec.d dVar, org.spongycastle.math.ec.g gVar, BigInteger bigInteger, BigInteger bigInteger2, byte[] bArr) {
        super(a(dVar, bArr), c(gVar), bigInteger, bigInteger2.intValue());
        this.f45654a = str;
    }
}
