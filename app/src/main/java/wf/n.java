package wf;

import java.io.IOException;
import org.bouncycastle.asn1.s1;
import org.bouncycastle.asn1.w1;

/* JADX INFO: loaded from: classes7.dex */
public class n extends org.bouncycastle.asn1.s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public org.bouncycastle.asn1.u f47478a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f47479b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public org.bouncycastle.asn1.v f47480c;
    public static final org.bouncycastle.asn1.u subjectDirectoryAttributes = new org.bouncycastle.asn1.u("2.5.29.9").intern();
    public static final org.bouncycastle.asn1.u subjectKeyIdentifier = new org.bouncycastle.asn1.u("2.5.29.14").intern();
    public static final org.bouncycastle.asn1.u keyUsage = new org.bouncycastle.asn1.u("2.5.29.15").intern();
    public static final org.bouncycastle.asn1.u privateKeyUsagePeriod = new org.bouncycastle.asn1.u("2.5.29.16").intern();
    public static final org.bouncycastle.asn1.u subjectAlternativeName = new org.bouncycastle.asn1.u("2.5.29.17").intern();
    public static final org.bouncycastle.asn1.u issuerAlternativeName = new org.bouncycastle.asn1.u("2.5.29.18").intern();
    public static final org.bouncycastle.asn1.u basicConstraints = new org.bouncycastle.asn1.u("2.5.29.19").intern();
    public static final org.bouncycastle.asn1.u cRLNumber = new org.bouncycastle.asn1.u("2.5.29.20").intern();
    public static final org.bouncycastle.asn1.u reasonCode = new org.bouncycastle.asn1.u("2.5.29.21").intern();
    public static final org.bouncycastle.asn1.u instructionCode = new org.bouncycastle.asn1.u("2.5.29.23").intern();
    public static final org.bouncycastle.asn1.u invalidityDate = new org.bouncycastle.asn1.u("2.5.29.24").intern();
    public static final org.bouncycastle.asn1.u deltaCRLIndicator = new org.bouncycastle.asn1.u("2.5.29.27").intern();
    public static final org.bouncycastle.asn1.u issuingDistributionPoint = new org.bouncycastle.asn1.u("2.5.29.28").intern();
    public static final org.bouncycastle.asn1.u certificateIssuer = new org.bouncycastle.asn1.u("2.5.29.29").intern();
    public static final org.bouncycastle.asn1.u nameConstraints = new org.bouncycastle.asn1.u("2.5.29.30").intern();
    public static final org.bouncycastle.asn1.u cRLDistributionPoints = new org.bouncycastle.asn1.u("2.5.29.31").intern();
    public static final org.bouncycastle.asn1.u certificatePolicies = new org.bouncycastle.asn1.u("2.5.29.32").intern();
    public static final org.bouncycastle.asn1.u policyMappings = new org.bouncycastle.asn1.u("2.5.29.33").intern();
    public static final org.bouncycastle.asn1.u authorityKeyIdentifier = new org.bouncycastle.asn1.u("2.5.29.35").intern();
    public static final org.bouncycastle.asn1.u policyConstraints = new org.bouncycastle.asn1.u("2.5.29.36").intern();
    public static final org.bouncycastle.asn1.u extendedKeyUsage = new org.bouncycastle.asn1.u("2.5.29.37").intern();
    public static final org.bouncycastle.asn1.u freshestCRL = new org.bouncycastle.asn1.u("2.5.29.46").intern();
    public static final org.bouncycastle.asn1.u inhibitAnyPolicy = new org.bouncycastle.asn1.u("2.5.29.54").intern();
    public static final org.bouncycastle.asn1.u authorityInfoAccess = new org.bouncycastle.asn1.u("1.3.6.1.5.5.7.1.1").intern();
    public static final org.bouncycastle.asn1.u subjectInfoAccess = new org.bouncycastle.asn1.u("1.3.6.1.5.5.7.1.11").intern();
    public static final org.bouncycastle.asn1.u logoType = new org.bouncycastle.asn1.u("1.3.6.1.5.5.7.1.12").intern();
    public static final org.bouncycastle.asn1.u biometricInfo = new org.bouncycastle.asn1.u("1.3.6.1.5.5.7.1.2").intern();
    public static final org.bouncycastle.asn1.u qCStatements = new org.bouncycastle.asn1.u("1.3.6.1.5.5.7.1.3").intern();
    public static final org.bouncycastle.asn1.u auditIdentity = new org.bouncycastle.asn1.u("1.3.6.1.5.5.7.1.4").intern();
    public static final org.bouncycastle.asn1.u noRevAvail = new org.bouncycastle.asn1.u("2.5.29.56").intern();
    public static final org.bouncycastle.asn1.u targetInformation = new org.bouncycastle.asn1.u("2.5.29.55").intern();
    public static final org.bouncycastle.asn1.u expiredCertsOnCRL = new org.bouncycastle.asn1.u("2.5.29.60").intern();
    public static final org.bouncycastle.asn1.u subjectAltPublicKeyInfo = new org.bouncycastle.asn1.u("2.5.29.72").intern();
    public static final org.bouncycastle.asn1.u altSignatureAlgorithm = new org.bouncycastle.asn1.u("2.5.29.73").intern();
    public static final org.bouncycastle.asn1.u altSignatureValue = new org.bouncycastle.asn1.u("2.5.29.74").intern();
    public static final org.bouncycastle.asn1.u deltaCertificateDescriptor = new org.bouncycastle.asn1.u("2.16.840.1.114027.80.6.1");

    public n(org.bouncycastle.asn1.u uVar, org.bouncycastle.asn1.d dVar, org.bouncycastle.asn1.v vVar) {
        this(uVar, dVar.isTrue(), vVar);
    }

    public static org.bouncycastle.asn1.y b(n nVar) {
        try {
            return org.bouncycastle.asn1.y.fromByteArray(nVar.getExtnValue().getOctets());
        } catch (IOException e10) {
            throw new IllegalArgumentException("can't convert extension: " + e10);
        }
    }

    public static n create(org.bouncycastle.asn1.u uVar, boolean z10, org.bouncycastle.asn1.f fVar) throws IOException {
        return new n(uVar, z10, fVar.toASN1Primitive().getEncoded());
    }

    public static n getInstance(Object obj) {
        if (obj instanceof n) {
            return (n) obj;
        }
        if (obj != null) {
            return new n(org.bouncycastle.asn1.b0.getInstance(obj));
        }
        return null;
    }

    @Override // org.bouncycastle.asn1.s
    public boolean equals(Object obj) {
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return nVar.getExtnId().equals((org.bouncycastle.asn1.y) getExtnId()) && nVar.getExtnValue().equals((org.bouncycastle.asn1.y) getExtnValue()) && nVar.isCritical() == isCritical();
    }

    public org.bouncycastle.asn1.u getExtnId() {
        return this.f47478a;
    }

    public org.bouncycastle.asn1.v getExtnValue() {
        return this.f47480c;
    }

    public org.bouncycastle.asn1.f getParsedValue() {
        return b(this);
    }

    @Override // org.bouncycastle.asn1.s
    public int hashCode() {
        return isCritical() ? getExtnValue().hashCode() ^ getExtnId().hashCode() : ~(getExtnValue().hashCode() ^ getExtnId().hashCode());
    }

    public boolean isCritical() {
        return this.f47479b;
    }

    @Override // org.bouncycastle.asn1.s, org.bouncycastle.asn1.f
    public org.bouncycastle.asn1.y toASN1Primitive() {
        org.bouncycastle.asn1.g gVar = new org.bouncycastle.asn1.g(3);
        gVar.add(this.f47478a);
        if (this.f47479b) {
            gVar.add(org.bouncycastle.asn1.d.getInstance(true));
        }
        gVar.add(this.f47480c);
        return new w1(gVar);
    }

    public n(org.bouncycastle.asn1.u uVar, boolean z10, org.bouncycastle.asn1.v vVar) {
        this.f47478a = uVar;
        this.f47479b = z10;
        this.f47480c = vVar;
    }

    public n(org.bouncycastle.asn1.u uVar, boolean z10, byte[] bArr) {
        this(uVar, z10, new s1(org.bouncycastle.util.a.clone(bArr)));
    }

    public n(org.bouncycastle.asn1.b0 b0Var) {
        org.bouncycastle.asn1.f objectAt;
        if (b0Var.size() == 2) {
            this.f47478a = org.bouncycastle.asn1.u.getInstance(b0Var.getObjectAt(0));
            this.f47479b = false;
            objectAt = b0Var.getObjectAt(1);
        } else {
            if (b0Var.size() != 3) {
                throw new IllegalArgumentException("Bad sequence size: " + b0Var.size());
            }
            this.f47478a = org.bouncycastle.asn1.u.getInstance(b0Var.getObjectAt(0));
            this.f47479b = org.bouncycastle.asn1.d.getInstance(b0Var.getObjectAt(1)).isTrue();
            objectAt = b0Var.getObjectAt(2);
        }
        this.f47480c = org.bouncycastle.asn1.v.getInstance(objectAt);
    }
}
