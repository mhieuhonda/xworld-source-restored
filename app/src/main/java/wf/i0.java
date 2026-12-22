package wf;

import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f47447a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public org.bouncycastle.asn1.v f47448b;
    public static final org.bouncycastle.asn1.u subjectDirectoryAttributes = new org.bouncycastle.asn1.u("2.5.29.9");
    public static final org.bouncycastle.asn1.u subjectKeyIdentifier = new org.bouncycastle.asn1.u("2.5.29.14");
    public static final org.bouncycastle.asn1.u keyUsage = new org.bouncycastle.asn1.u("2.5.29.15");
    public static final org.bouncycastle.asn1.u privateKeyUsagePeriod = new org.bouncycastle.asn1.u("2.5.29.16");
    public static final org.bouncycastle.asn1.u subjectAlternativeName = new org.bouncycastle.asn1.u("2.5.29.17");
    public static final org.bouncycastle.asn1.u issuerAlternativeName = new org.bouncycastle.asn1.u("2.5.29.18");
    public static final org.bouncycastle.asn1.u basicConstraints = new org.bouncycastle.asn1.u("2.5.29.19");
    public static final org.bouncycastle.asn1.u cRLNumber = new org.bouncycastle.asn1.u("2.5.29.20");
    public static final org.bouncycastle.asn1.u reasonCode = new org.bouncycastle.asn1.u("2.5.29.21");
    public static final org.bouncycastle.asn1.u instructionCode = new org.bouncycastle.asn1.u("2.5.29.23");
    public static final org.bouncycastle.asn1.u invalidityDate = new org.bouncycastle.asn1.u("2.5.29.24");
    public static final org.bouncycastle.asn1.u deltaCRLIndicator = new org.bouncycastle.asn1.u("2.5.29.27");
    public static final org.bouncycastle.asn1.u issuingDistributionPoint = new org.bouncycastle.asn1.u("2.5.29.28");
    public static final org.bouncycastle.asn1.u certificateIssuer = new org.bouncycastle.asn1.u("2.5.29.29");
    public static final org.bouncycastle.asn1.u nameConstraints = new org.bouncycastle.asn1.u("2.5.29.30");
    public static final org.bouncycastle.asn1.u cRLDistributionPoints = new org.bouncycastle.asn1.u("2.5.29.31");
    public static final org.bouncycastle.asn1.u certificatePolicies = new org.bouncycastle.asn1.u("2.5.29.32");
    public static final org.bouncycastle.asn1.u policyMappings = new org.bouncycastle.asn1.u("2.5.29.33");
    public static final org.bouncycastle.asn1.u authorityKeyIdentifier = new org.bouncycastle.asn1.u("2.5.29.35");
    public static final org.bouncycastle.asn1.u policyConstraints = new org.bouncycastle.asn1.u("2.5.29.36");
    public static final org.bouncycastle.asn1.u extendedKeyUsage = new org.bouncycastle.asn1.u("2.5.29.37");
    public static final org.bouncycastle.asn1.u freshestCRL = new org.bouncycastle.asn1.u("2.5.29.46");
    public static final org.bouncycastle.asn1.u inhibitAnyPolicy = new org.bouncycastle.asn1.u("2.5.29.54");
    public static final org.bouncycastle.asn1.u authorityInfoAccess = new org.bouncycastle.asn1.u("1.3.6.1.5.5.7.1.1");
    public static final org.bouncycastle.asn1.u subjectInfoAccess = new org.bouncycastle.asn1.u("1.3.6.1.5.5.7.1.11");
    public static final org.bouncycastle.asn1.u logoType = new org.bouncycastle.asn1.u("1.3.6.1.5.5.7.1.12");
    public static final org.bouncycastle.asn1.u biometricInfo = new org.bouncycastle.asn1.u("1.3.6.1.5.5.7.1.2");
    public static final org.bouncycastle.asn1.u qCStatements = new org.bouncycastle.asn1.u("1.3.6.1.5.5.7.1.3");
    public static final org.bouncycastle.asn1.u auditIdentity = new org.bouncycastle.asn1.u("1.3.6.1.5.5.7.1.4");
    public static final org.bouncycastle.asn1.u noRevAvail = new org.bouncycastle.asn1.u("2.5.29.56");
    public static final org.bouncycastle.asn1.u targetInformation = new org.bouncycastle.asn1.u("2.5.29.55");

    public i0(org.bouncycastle.asn1.d dVar, org.bouncycastle.asn1.v vVar) {
        this.f47447a = dVar.isTrue();
        this.f47448b = vVar;
    }

    public static org.bouncycastle.asn1.y convertValueToObject(i0 i0Var) throws IllegalArgumentException {
        try {
            return org.bouncycastle.asn1.y.fromByteArray(i0Var.getValue().getOctets());
        } catch (IOException e10) {
            throw new IllegalArgumentException("can't convert extension: " + e10);
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof i0)) {
            return false;
        }
        i0 i0Var = (i0) obj;
        return i0Var.getValue().equals((org.bouncycastle.asn1.y) getValue()) && i0Var.isCritical() == isCritical();
    }

    public org.bouncycastle.asn1.f getParsedValue() {
        return convertValueToObject(this);
    }

    public org.bouncycastle.asn1.v getValue() {
        return this.f47448b;
    }

    public int hashCode() {
        return isCritical() ? getValue().hashCode() : ~getValue().hashCode();
    }

    public boolean isCritical() {
        return this.f47447a;
    }

    public i0(boolean z10, org.bouncycastle.asn1.v vVar) {
        this.f47447a = z10;
        this.f47448b = vVar;
    }
}
