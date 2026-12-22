package bl;

import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f16228a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public org.spongycastle.asn1.o f16229b;
    public static final org.spongycastle.asn1.n subjectDirectoryAttributes = new org.spongycastle.asn1.n("2.5.29.9");
    public static final org.spongycastle.asn1.n subjectKeyIdentifier = new org.spongycastle.asn1.n("2.5.29.14");
    public static final org.spongycastle.asn1.n keyUsage = new org.spongycastle.asn1.n("2.5.29.15");
    public static final org.spongycastle.asn1.n privateKeyUsagePeriod = new org.spongycastle.asn1.n("2.5.29.16");
    public static final org.spongycastle.asn1.n subjectAlternativeName = new org.spongycastle.asn1.n("2.5.29.17");
    public static final org.spongycastle.asn1.n issuerAlternativeName = new org.spongycastle.asn1.n("2.5.29.18");
    public static final org.spongycastle.asn1.n basicConstraints = new org.spongycastle.asn1.n("2.5.29.19");
    public static final org.spongycastle.asn1.n cRLNumber = new org.spongycastle.asn1.n("2.5.29.20");
    public static final org.spongycastle.asn1.n reasonCode = new org.spongycastle.asn1.n("2.5.29.21");
    public static final org.spongycastle.asn1.n instructionCode = new org.spongycastle.asn1.n("2.5.29.23");
    public static final org.spongycastle.asn1.n invalidityDate = new org.spongycastle.asn1.n("2.5.29.24");
    public static final org.spongycastle.asn1.n deltaCRLIndicator = new org.spongycastle.asn1.n("2.5.29.27");
    public static final org.spongycastle.asn1.n issuingDistributionPoint = new org.spongycastle.asn1.n("2.5.29.28");
    public static final org.spongycastle.asn1.n certificateIssuer = new org.spongycastle.asn1.n("2.5.29.29");
    public static final org.spongycastle.asn1.n nameConstraints = new org.spongycastle.asn1.n("2.5.29.30");
    public static final org.spongycastle.asn1.n cRLDistributionPoints = new org.spongycastle.asn1.n("2.5.29.31");
    public static final org.spongycastle.asn1.n certificatePolicies = new org.spongycastle.asn1.n("2.5.29.32");
    public static final org.spongycastle.asn1.n policyMappings = new org.spongycastle.asn1.n("2.5.29.33");
    public static final org.spongycastle.asn1.n authorityKeyIdentifier = new org.spongycastle.asn1.n("2.5.29.35");
    public static final org.spongycastle.asn1.n policyConstraints = new org.spongycastle.asn1.n("2.5.29.36");
    public static final org.spongycastle.asn1.n extendedKeyUsage = new org.spongycastle.asn1.n("2.5.29.37");
    public static final org.spongycastle.asn1.n freshestCRL = new org.spongycastle.asn1.n("2.5.29.46");
    public static final org.spongycastle.asn1.n inhibitAnyPolicy = new org.spongycastle.asn1.n("2.5.29.54");
    public static final org.spongycastle.asn1.n authorityInfoAccess = new org.spongycastle.asn1.n("1.3.6.1.5.5.7.1.1");
    public static final org.spongycastle.asn1.n subjectInfoAccess = new org.spongycastle.asn1.n("1.3.6.1.5.5.7.1.11");
    public static final org.spongycastle.asn1.n logoType = new org.spongycastle.asn1.n("1.3.6.1.5.5.7.1.12");
    public static final org.spongycastle.asn1.n biometricInfo = new org.spongycastle.asn1.n("1.3.6.1.5.5.7.1.2");
    public static final org.spongycastle.asn1.n qCStatements = new org.spongycastle.asn1.n("1.3.6.1.5.5.7.1.3");
    public static final org.spongycastle.asn1.n auditIdentity = new org.spongycastle.asn1.n("1.3.6.1.5.5.7.1.4");
    public static final org.spongycastle.asn1.n noRevAvail = new org.spongycastle.asn1.n("2.5.29.56");
    public static final org.spongycastle.asn1.n targetInformation = new org.spongycastle.asn1.n("2.5.29.55");

    public c0(org.spongycastle.asn1.d dVar, org.spongycastle.asn1.o oVar) {
        this.f16228a = dVar.isTrue();
        this.f16229b = oVar;
    }

    public static org.spongycastle.asn1.r convertValueToObject(c0 c0Var) throws IllegalArgumentException {
        try {
            return org.spongycastle.asn1.r.fromByteArray(c0Var.getValue().getOctets());
        } catch (IOException e10) {
            throw new IllegalArgumentException("can't convert extension: " + e10);
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        return c0Var.getValue().equals(getValue()) && c0Var.isCritical() == isCritical();
    }

    public org.spongycastle.asn1.f getParsedValue() {
        return convertValueToObject(this);
    }

    public org.spongycastle.asn1.o getValue() {
        return this.f16229b;
    }

    public int hashCode() {
        return isCritical() ? getValue().hashCode() : ~getValue().hashCode();
    }

    public boolean isCritical() {
        return this.f16228a;
    }

    public c0(boolean z10, org.spongycastle.asn1.o oVar) {
        this.f16228a = z10;
        this.f16229b = oVar;
    }
}
