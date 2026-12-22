package eg;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class s extends p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public org.bouncycastle.asn1.u f24500g;

    public s(org.bouncycastle.asn1.u uVar, p pVar) {
        super(pVar.getCurve(), pVar.getG(), pVar.getN(), pVar.getH(), pVar.getSeed());
        this.f24500g = uVar;
    }

    public org.bouncycastle.asn1.u getName() {
        return this.f24500g;
    }

    public s(org.bouncycastle.asn1.u uVar, org.bouncycastle.asn1.x9.g gVar) {
        super(gVar);
        this.f24500g = uVar;
    }

    public s(org.bouncycastle.asn1.u uVar, org.bouncycastle.math.ec.e eVar, org.bouncycastle.math.ec.i iVar, BigInteger bigInteger) {
        this(uVar, eVar, iVar, bigInteger, org.bouncycastle.math.ec.d.ONE, null);
    }

    public s(org.bouncycastle.asn1.u uVar, org.bouncycastle.math.ec.e eVar, org.bouncycastle.math.ec.i iVar, BigInteger bigInteger, BigInteger bigInteger2) {
        this(uVar, eVar, iVar, bigInteger, bigInteger2, null);
    }

    public s(org.bouncycastle.asn1.u uVar, org.bouncycastle.math.ec.e eVar, org.bouncycastle.math.ec.i iVar, BigInteger bigInteger, BigInteger bigInteger2, byte[] bArr) {
        super(eVar, iVar, bigInteger, bigInteger2, bArr);
        this.f24500g = uVar;
    }
}
