package eg;

/* JADX INFO: loaded from: classes7.dex */
public class q extends s {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final org.bouncycastle.asn1.u f24492h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final org.bouncycastle.asn1.u f24493i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final org.bouncycastle.asn1.u f24494j;

    public q(p pVar, org.bouncycastle.asn1.u uVar, org.bouncycastle.asn1.u uVar2) {
        this(pVar, uVar, uVar2, null);
    }

    public org.bouncycastle.asn1.u getDigestParamSet() {
        return this.f24493i;
    }

    public org.bouncycastle.asn1.u getEncryptionParamSet() {
        return this.f24494j;
    }

    public org.bouncycastle.asn1.u getPublicKeyParamSet() {
        return this.f24492h;
    }

    public q(p pVar, org.bouncycastle.asn1.u uVar, org.bouncycastle.asn1.u uVar2, org.bouncycastle.asn1.u uVar3) {
        super(uVar, pVar);
        if ((pVar instanceof s) && !uVar.equals((org.bouncycastle.asn1.y) ((s) pVar).getName())) {
            throw new IllegalArgumentException("named parameters do not match publicKeyParamSet value");
        }
        this.f24492h = uVar;
        this.f24493i = uVar2;
        this.f24494j = uVar3;
    }
}
