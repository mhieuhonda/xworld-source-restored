package org.bouncycastle.jce.provider;

import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.PublicKey;
import java.security.cert.CertPath;
import java.security.cert.CertPathBuilderException;
import java.security.cert.CertPathBuilderSpi;
import java.security.cert.CertPathValidatorException;
import java.security.cert.Certificate;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateNotYetValidException;
import java.security.cert.PKIXCertPathChecker;
import java.security.cert.X509CRL;
import java.security.cert.X509CertSelector;
import java.security.cert.X509Certificate;
import java.security.cert.X509Extension;
import java.util.ArrayList;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import org.bouncycastle.asn1.w1;
import org.bouncycastle.jce.exception.ExtCertPathValidatorException;
import vg.f;
import vg.g;
import vg.h;

/* JADX INFO: loaded from: classes7.dex */
public abstract class d0 {
    public static final String ANY_POLICY = "2.5.29.32.0";
    protected static final int CRL_SIGN = 6;
    protected static final int KEY_CERT_SIGN = 5;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Class f35501a = org.bouncycastle.jcajce.provider.symmetric.util.a.loadClass(d0.class, "java.security.cert.PKIXRevocationChecker");
    public static final String CERTIFICATE_POLICIES = wf.n.certificatePolicies.getId();
    public static final String POLICY_MAPPINGS = wf.n.policyMappings.getId();
    public static final String INHIBIT_ANY_POLICY = wf.n.inhibitAnyPolicy.getId();
    public static final String ISSUING_DISTRIBUTION_POINT = wf.n.issuingDistributionPoint.getId();
    public static final String FRESHEST_CRL = wf.n.freshestCRL.getId();
    public static final String DELTA_CRL_INDICATOR = wf.n.deltaCRLIndicator.getId();
    public static final String POLICY_CONSTRAINTS = wf.n.policyConstraints.getId();
    public static final String BASIC_CONSTRAINTS = wf.n.basicConstraints.getId();
    public static final String CRL_DISTRIBUTION_POINTS = wf.n.cRLDistributionPoints.getId();
    public static final String SUBJECT_ALTERNATIVE_NAME = wf.n.subjectAlternativeName.getId();
    public static final String NAME_CONSTRAINTS = wf.n.nameConstraints.getId();
    public static final String AUTHORITY_KEY_IDENTIFIER = wf.n.authorityKeyIdentifier.getId();
    public static final String KEY_USAGE = wf.n.keyUsage.getId();
    public static final String CRL_NUMBER = wf.n.cRLNumber.getId();
    protected static final String[] crlReasons = {"unspecified", "keyCompromise", "cACompromise", "affiliationChanged", "superseded", "cessationOfOperation", "certificateHold", "unknown", "removeFromCRL", "privilegeWithdrawn", "aACompromise"};

    public static void a(vg.d dVar, wf.l lVar, vg.h hVar, Date date, Date date2, X509Certificate x509Certificate, X509Certificate x509Certificate2, PublicKey publicKey, c cVar, e0 e0Var, List list, org.bouncycastle.jcajce.util.b bVar) throws AnnotatedException {
        Set<String> criticalExtensionOIDs;
        if (date2.getTime() > date.getTime()) {
            throw new AnnotatedException("Validation time is in future.");
        }
        Iterator it = b.getCompleteCRLs(dVar, lVar, x509Certificate, hVar, date2).iterator();
        boolean z10 = false;
        AnnotatedException e10 = null;
        while (it.hasNext() && cVar.getCertStatus() == 11 && !e0Var.e()) {
            try {
                X509CRL x509crl = (X509CRL) it.next();
                e0 e0VarProcessCRLD = processCRLD(x509crl, lVar);
                if (e0VarProcessCRLD.c(e0Var)) {
                    try {
                        X509CRL x509crlProcessCRLH = hVar.isUseDeltasEnabled() ? processCRLH(b.getDeltaCRLs(date2, x509crl, hVar.getCertStores(), hVar.getCRLStores(), bVar), processCRLG(x509crl, processCRLF(x509crl, x509Certificate, x509Certificate2, publicKey, hVar, list, bVar))) : null;
                        if (hVar.getValidityModel() != 1 && x509Certificate.getNotAfter().getTime() < x509crl.getThisUpdate().getTime()) {
                            throw new AnnotatedException("No valid CRL for current time found.");
                        }
                        processCRLB1(lVar, x509Certificate, x509crl);
                        processCRLB2(lVar, x509Certificate, x509crl);
                        processCRLC(x509crlProcessCRLH, x509crl, hVar);
                        processCRLI(date2, x509crlProcessCRLH, x509Certificate, cVar, hVar);
                        processCRLJ(date2, x509crl, x509Certificate, cVar);
                        if (cVar.getCertStatus() == 8) {
                            cVar.setCertStatus(11);
                        }
                        e0Var.a(e0VarProcessCRLD);
                        Set<String> criticalExtensionOIDs2 = x509crl.getCriticalExtensionOIDs();
                        if (criticalExtensionOIDs2 != null) {
                            HashSet hashSet = new HashSet(criticalExtensionOIDs2);
                            hashSet.remove(wf.n.issuingDistributionPoint.getId());
                            hashSet.remove(wf.n.deltaCRLIndicator.getId());
                            if (!hashSet.isEmpty()) {
                                throw new AnnotatedException("CRL contains unsupported critical extensions.");
                            }
                        }
                        if (x509crlProcessCRLH != null && (criticalExtensionOIDs = x509crlProcessCRLH.getCriticalExtensionOIDs()) != null) {
                            HashSet hashSet2 = new HashSet(criticalExtensionOIDs);
                            hashSet2.remove(wf.n.issuingDistributionPoint.getId());
                            hashSet2.remove(wf.n.deltaCRLIndicator.getId());
                            if (!hashSet2.isEmpty()) {
                                throw new AnnotatedException("Delta CRL contains unsupported critical extension.");
                            }
                        }
                        z10 = true;
                    } catch (AnnotatedException e11) {
                        e10 = e11;
                    }
                } else {
                    continue;
                }
            } catch (AnnotatedException e12) {
                e10 = e12;
            }
        }
        if (!z10) {
            throw e10;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void checkCRLs(vg.d r19, vg.h r20, java.util.Date r21, java.util.Date r22, java.security.cert.X509Certificate r23, java.security.cert.X509Certificate r24, java.security.PublicKey r25, java.util.List r26, org.bouncycastle.jcajce.util.b r27) throws org.bouncycastle.jce.provider.AnnotatedException, org.bouncycastle.jce.provider.RecoverableCertPathValidatorException {
        /*
            Method dump skipped, instruction units count: 383
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jce.provider.d0.checkCRLs(vg.d, vg.h, java.util.Date, java.util.Date, java.security.cert.X509Certificate, java.security.cert.X509Certificate, java.security.PublicKey, java.util.List, org.bouncycastle.jcajce.util.b):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0076, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00aa, code lost:
    
        r5 = r18[r7].iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00b4, code lost:
    
        if (r5.hasNext() == false) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00b6, code lost:
    
        r6 = (org.bouncycastle.jce.provider.q) r5.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00c6, code lost:
    
        if ("2.5.29.32.0".equals(r6.getValidPolicy()) == false) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00d0, code lost:
    
        r5 = ((org.bouncycastle.asn1.b0) org.bouncycastle.jce.provider.b.getExtensionValue(r4, org.bouncycastle.jce.provider.d0.CERTIFICATE_POLICIES)).getObjects();
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00d8, code lost:
    
        if (r5.hasMoreElements() == false) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00da, code lost:
    
        r8 = wf.z.getInstance(r5.nextElement());
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00ee, code lost:
    
        if ("2.5.29.32.0".equals(r8.getPolicyIdentifier().getId()) == false) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00f0, code lost:
    
        r5 = org.bouncycastle.jce.provider.b.getQualifierSet(r8.getPolicyQualifiers());
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00f8, code lost:
    
        r10 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00fa, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0102, code lost:
    
        throw new org.bouncycastle.jce.exception.ExtCertPathValidatorException("Policy qualifier info set could not be decoded.", r0, r16, r17);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0103, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x010b, code lost:
    
        throw new java.security.cert.CertPathValidatorException("Policy information could not be decoded.", r0, r16, r17);
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x010c, code lost:
    
        r5 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0112, code lost:
    
        if (r4.getCriticalExtensionOIDs() == null) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0114, code lost:
    
        r12 = r4.getCriticalExtensionOIDs().contains(org.bouncycastle.jce.provider.d0.CERTIFICATE_POLICIES);
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0120, code lost:
    
        r12 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0121, code lost:
    
        r5 = (org.bouncycastle.jce.provider.q) r6.getParent();
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x012f, code lost:
    
        if ("2.5.29.32.0".equals(r5.getValidPolicy()) == false) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0131, code lost:
    
        r5 = new org.bouncycastle.jce.provider.q(new java.util.ArrayList(), r7, (java.util.Set) r13.get(r11), r5, r10, r11, r12);
        r5.addChild(r5);
        r18[r7].add(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x014c, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0154, code lost:
    
        throw new org.bouncycastle.jce.exception.ExtCertPathValidatorException("Certificate policies extension could not be decoded.", r0, r16, r17);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static org.bouncycastle.jce.provider.q prepareCertB(java.security.cert.CertPath r16, int r17, java.util.List[] r18, org.bouncycastle.jce.provider.q r19, int r20) throws java.security.cert.CertPathValidatorException {
        /*
            Method dump skipped, instruction units count: 433
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jce.provider.d0.prepareCertB(java.security.cert.CertPath, int, java.util.List[], org.bouncycastle.jce.provider.q, int):org.bouncycastle.jce.provider.q");
    }

    public static void prepareNextCertA(CertPath certPath, int i10) throws CertPathValidatorException {
        try {
            org.bouncycastle.asn1.b0 b0Var = org.bouncycastle.asn1.b0.getInstance(b.getExtensionValue((X509Certificate) certPath.getCertificates().get(i10), POLICY_MAPPINGS));
            if (b0Var != null) {
                for (int i11 = 0; i11 < b0Var.size(); i11++) {
                    try {
                        org.bouncycastle.asn1.b0 b0Var2 = org.bouncycastle.asn1.b0.getInstance(b0Var.getObjectAt(i11));
                        org.bouncycastle.asn1.u uVar = org.bouncycastle.asn1.u.getInstance(b0Var2.getObjectAt(0));
                        org.bouncycastle.asn1.u uVar2 = org.bouncycastle.asn1.u.getInstance(b0Var2.getObjectAt(1));
                        if ("2.5.29.32.0".equals(uVar.getId())) {
                            throw new CertPathValidatorException("IssuerDomainPolicy is anyPolicy", null, certPath, i10);
                        }
                        if ("2.5.29.32.0".equals(uVar2.getId())) {
                            throw new CertPathValidatorException("SubjectDomainPolicy is anyPolicy", null, certPath, i10);
                        }
                    } catch (Exception e10) {
                        throw new ExtCertPathValidatorException("Policy mappings extension contents could not be decoded.", e10, certPath, i10);
                    }
                }
            }
        } catch (AnnotatedException e11) {
            throw new ExtCertPathValidatorException("Policy mappings extension could not be decoded.", e11, certPath, i10);
        }
    }

    public static void prepareNextCertG(CertPath certPath, int i10, p pVar) throws CertPathValidatorException {
        try {
            org.bouncycastle.asn1.b0 b0Var = org.bouncycastle.asn1.b0.getInstance(b.getExtensionValue((X509Certificate) certPath.getCertificates().get(i10), NAME_CONSTRAINTS));
            wf.w wVar = b0Var != null ? wf.w.getInstance(b0Var) : null;
            if (wVar != null) {
                wf.r[] permittedSubtrees = wVar.getPermittedSubtrees();
                if (permittedSubtrees != null) {
                    try {
                        pVar.intersectPermittedSubtree(permittedSubtrees);
                    } catch (Exception e10) {
                        throw new ExtCertPathValidatorException("Permitted subtrees cannot be build from name constraints extension.", e10, certPath, i10);
                    }
                }
                wf.r[] excludedSubtrees = wVar.getExcludedSubtrees();
                if (excludedSubtrees != null) {
                    for (int i11 = 0; i11 != excludedSubtrees.length; i11++) {
                        try {
                            pVar.addExcludedSubtree(excludedSubtrees[i11]);
                        } catch (Exception e11) {
                            throw new ExtCertPathValidatorException("Excluded subtrees cannot be build from name constraints extension.", e11, certPath, i10);
                        }
                    }
                }
            }
        } catch (Exception e12) {
            throw new ExtCertPathValidatorException("Name constraints extension could not be decoded.", e12, certPath, i10);
        }
    }

    public static int prepareNextCertH1(CertPath certPath, int i10, int i11) {
        return (b.isSelfIssued((X509Certificate) certPath.getCertificates().get(i10)) || i11 == 0) ? i11 : i11 - 1;
    }

    public static int prepareNextCertH2(CertPath certPath, int i10, int i11) {
        return (b.isSelfIssued((X509Certificate) certPath.getCertificates().get(i10)) || i11 == 0) ? i11 : i11 - 1;
    }

    public static int prepareNextCertH3(CertPath certPath, int i10, int i11) {
        return (b.isSelfIssued((X509Certificate) certPath.getCertificates().get(i10)) || i11 == 0) ? i11 : i11 - 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002e, code lost:
    
        r3 = org.bouncycastle.asn1.p.getInstance(r1, false).intValueExact();
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0037, code lost:
    
        if (r3 >= r5) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0039, code lost:
    
        return r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int prepareNextCertI1(java.security.cert.CertPath r3, int r4, int r5) throws java.security.cert.CertPathValidatorException {
        /*
            java.util.List r0 = r3.getCertificates()
            java.lang.Object r0 = r0.get(r4)
            java.security.cert.X509Certificate r0 = (java.security.cert.X509Certificate) r0
            java.lang.String r1 = org.bouncycastle.jce.provider.d0.POLICY_CONSTRAINTS     // Catch: java.lang.Exception -> L44
            org.bouncycastle.asn1.y r0 = org.bouncycastle.jce.provider.b.getExtensionValue(r0, r1)     // Catch: java.lang.Exception -> L44
            org.bouncycastle.asn1.b0 r0 = org.bouncycastle.asn1.b0.getInstance(r0)     // Catch: java.lang.Exception -> L44
            if (r0 == 0) goto L43
            java.util.Enumeration r0 = r0.getObjects()
        L1a:
            boolean r1 = r0.hasMoreElements()
            if (r1 == 0) goto L43
            java.lang.Object r1 = r0.nextElement()     // Catch: java.lang.IllegalArgumentException -> L3a
            org.bouncycastle.asn1.j0 r1 = org.bouncycastle.asn1.j0.getInstance(r1)     // Catch: java.lang.IllegalArgumentException -> L3a
            int r2 = r1.getTagNo()     // Catch: java.lang.IllegalArgumentException -> L3a
            if (r2 != 0) goto L1a
            r0 = 0
            org.bouncycastle.asn1.p r0 = org.bouncycastle.asn1.p.getInstance(r1, r0)     // Catch: java.lang.IllegalArgumentException -> L3a
            int r3 = r0.intValueExact()     // Catch: java.lang.IllegalArgumentException -> L3a
            if (r3 >= r5) goto L43
            return r3
        L3a:
            r5 = move-exception
            org.bouncycastle.jce.exception.ExtCertPathValidatorException r0 = new org.bouncycastle.jce.exception.ExtCertPathValidatorException
            java.lang.String r1 = "Policy constraints extension contents cannot be decoded."
            r0.<init>(r1, r5, r3, r4)
            throw r0
        L43:
            return r5
        L44:
            r5 = move-exception
            org.bouncycastle.jce.exception.ExtCertPathValidatorException r0 = new org.bouncycastle.jce.exception.ExtCertPathValidatorException
            java.lang.String r1 = "Policy constraints extension cannot be decoded."
            r0.<init>(r1, r5, r3, r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jce.provider.d0.prepareNextCertI1(java.security.cert.CertPath, int, int):int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002f, code lost:
    
        r4 = org.bouncycastle.asn1.p.getInstance(r1, false).intValueExact();
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0038, code lost:
    
        if (r4 >= r6) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x003a, code lost:
    
        return r4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int prepareNextCertI2(java.security.cert.CertPath r4, int r5, int r6) throws java.security.cert.CertPathValidatorException {
        /*
            java.util.List r0 = r4.getCertificates()
            java.lang.Object r0 = r0.get(r5)
            java.security.cert.X509Certificate r0 = (java.security.cert.X509Certificate) r0
            java.lang.String r1 = org.bouncycastle.jce.provider.d0.POLICY_CONSTRAINTS     // Catch: java.lang.Exception -> L45
            org.bouncycastle.asn1.y r0 = org.bouncycastle.jce.provider.b.getExtensionValue(r0, r1)     // Catch: java.lang.Exception -> L45
            org.bouncycastle.asn1.b0 r0 = org.bouncycastle.asn1.b0.getInstance(r0)     // Catch: java.lang.Exception -> L45
            if (r0 == 0) goto L44
            java.util.Enumeration r0 = r0.getObjects()
        L1a:
            boolean r1 = r0.hasMoreElements()
            if (r1 == 0) goto L44
            java.lang.Object r1 = r0.nextElement()     // Catch: java.lang.IllegalArgumentException -> L3b
            org.bouncycastle.asn1.j0 r1 = org.bouncycastle.asn1.j0.getInstance(r1)     // Catch: java.lang.IllegalArgumentException -> L3b
            int r2 = r1.getTagNo()     // Catch: java.lang.IllegalArgumentException -> L3b
            r3 = 1
            if (r2 != r3) goto L1a
            r0 = 0
            org.bouncycastle.asn1.p r0 = org.bouncycastle.asn1.p.getInstance(r1, r0)     // Catch: java.lang.IllegalArgumentException -> L3b
            int r4 = r0.intValueExact()     // Catch: java.lang.IllegalArgumentException -> L3b
            if (r4 >= r6) goto L44
            return r4
        L3b:
            r6 = move-exception
            org.bouncycastle.jce.exception.ExtCertPathValidatorException r0 = new org.bouncycastle.jce.exception.ExtCertPathValidatorException
            java.lang.String r1 = "Policy constraints extension contents cannot be decoded."
            r0.<init>(r1, r6, r4, r5)
            throw r0
        L44:
            return r6
        L45:
            r6 = move-exception
            org.bouncycastle.jce.exception.ExtCertPathValidatorException r0 = new org.bouncycastle.jce.exception.ExtCertPathValidatorException
            java.lang.String r1 = "Policy constraints extension cannot be decoded."
            r0.<init>(r1, r6, r4, r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jce.provider.d0.prepareNextCertI2(java.security.cert.CertPath, int, int):int");
    }

    public static int prepareNextCertJ(CertPath certPath, int i10, int i11) throws CertPathValidatorException {
        int iIntValueExact;
        try {
            org.bouncycastle.asn1.p pVar = org.bouncycastle.asn1.p.getInstance(b.getExtensionValue((X509Certificate) certPath.getCertificates().get(i10), INHIBIT_ANY_POLICY));
            return (pVar == null || (iIntValueExact = pVar.intValueExact()) >= i11) ? i11 : iIntValueExact;
        } catch (Exception e10) {
            throw new ExtCertPathValidatorException("Inhibit any-policy extension cannot be decoded.", e10, certPath, i10);
        }
    }

    public static void prepareNextCertK(CertPath certPath, int i10) throws CertPathValidatorException {
        try {
            wf.e eVar = wf.e.getInstance(b.getExtensionValue((X509Certificate) certPath.getCertificates().get(i10), BASIC_CONSTRAINTS));
            if (eVar == null) {
                throw new CertPathValidatorException("Intermediate certificate lacks BasicConstraints", null, certPath, i10);
            }
            if (!eVar.isCA()) {
                throw new CertPathValidatorException("Not a CA certificate", null, certPath, i10);
            }
        } catch (Exception e10) {
            throw new ExtCertPathValidatorException("Basic constraints extension cannot be decoded.", e10, certPath, i10);
        }
    }

    public static int prepareNextCertL(CertPath certPath, int i10, int i11) throws CertPathValidatorException {
        if (b.isSelfIssued((X509Certificate) certPath.getCertificates().get(i10))) {
            return i11;
        }
        if (i11 > 0) {
            return i11 - 1;
        }
        throw new ExtCertPathValidatorException("Max path length not greater than zero", null, certPath, i10);
    }

    public static int prepareNextCertM(CertPath certPath, int i10, int i11) throws CertPathValidatorException {
        org.bouncycastle.asn1.p pathLenConstraintInteger;
        try {
            wf.e eVar = wf.e.getInstance(b.getExtensionValue((X509Certificate) certPath.getCertificates().get(i10), BASIC_CONSTRAINTS));
            return (eVar == null || !eVar.isCA() || (pathLenConstraintInteger = eVar.getPathLenConstraintInteger()) == null) ? i11 : Math.min(i11, pathLenConstraintInteger.intPositiveValueExact());
        } catch (Exception e10) {
            throw new ExtCertPathValidatorException("Basic constraints extension cannot be decoded.", e10, certPath, i10);
        }
    }

    public static void prepareNextCertN(CertPath certPath, int i10) throws CertPathValidatorException {
        boolean[] keyUsage = ((X509Certificate) certPath.getCertificates().get(i10)).getKeyUsage();
        if (keyUsage != null) {
            if (keyUsage.length <= 5 || !keyUsage[5]) {
                throw new ExtCertPathValidatorException("Issuer certificate keyusage extension is critical and does not permit key signing.", null, certPath, i10);
            }
        }
    }

    public static void prepareNextCertO(CertPath certPath, int i10, Set set, List list) throws CertPathValidatorException {
        X509Certificate x509Certificate = (X509Certificate) certPath.getCertificates().get(i10);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            try {
                ((PKIXCertPathChecker) it.next()).check(x509Certificate, set);
            } catch (CertPathValidatorException e10) {
                throw new CertPathValidatorException(e10.getMessage(), e10.getCause(), certPath, i10);
            }
        }
        if (set.isEmpty()) {
            return;
        }
        throw new ExtCertPathValidatorException("Certificate has unsupported critical extension: " + set, null, certPath, i10);
    }

    public static void processCRLB1(wf.l lVar, Object obj, X509CRL x509crl) throws AnnotatedException {
        org.bouncycastle.asn1.y extensionValue = b.getExtensionValue(x509crl, ISSUING_DISTRIBUTION_POINT);
        boolean z10 = true;
        boolean z11 = extensionValue != null && wf.s.getInstance(extensionValue).isIndirectCRL();
        try {
            byte[] encoded = r.d(x509crl).getEncoded();
            if (lVar.getCRLIssuer() != null) {
                wf.p[] names = lVar.getCRLIssuer().getNames();
                boolean z12 = false;
                for (int i10 = 0; i10 < names.length; i10++) {
                    if (names[i10].getTagNo() == 4) {
                        try {
                            if (org.bouncycastle.util.a.areEqual(names[i10].getName().toASN1Primitive().getEncoded(), encoded)) {
                                z12 = true;
                            }
                        } catch (IOException e10) {
                            throw new AnnotatedException("CRL issuer information from distribution point cannot be decoded.", e10);
                        }
                    }
                }
                if (z12 && !z11) {
                    throw new AnnotatedException("Distribution point contains cRLIssuer field but CRL is not indirect.");
                }
                if (!z12) {
                    throw new AnnotatedException("CRL issuer of CRL does not match CRL issuer of distribution point.");
                }
                z10 = z12;
            } else if (!r.d(x509crl).equals(r.c(obj))) {
                z10 = false;
            }
            if (!z10) {
                throw new AnnotatedException("Cannot find matching CRL issuer for certificate.");
            }
        } catch (IOException e11) {
            throw new AnnotatedException("Exception encoding CRL issuer: " + e11.getMessage(), e11);
        }
    }

    public static void processCRLB2(wf.l lVar, Object obj, X509CRL x509crl) throws AnnotatedException {
        int i10;
        wf.p[] names;
        try {
            wf.s sVar = wf.s.getInstance(b.getExtensionValue(x509crl, ISSUING_DISTRIBUTION_POINT));
            if (sVar != null) {
                if (sVar.getDistributionPoint() != null) {
                    wf.m distributionPoint = wf.s.getInstance(sVar).getDistributionPoint();
                    ArrayList arrayList = new ArrayList();
                    if (distributionPoint.getType() == 0) {
                        for (wf.p pVar : wf.q.getInstance(distributionPoint.getName()).getNames()) {
                            arrayList.add(pVar);
                        }
                    }
                    if (distributionPoint.getType() == 1) {
                        org.bouncycastle.asn1.g gVar = new org.bouncycastle.asn1.g();
                        try {
                            Enumeration objects = org.bouncycastle.asn1.b0.getInstance(r.d(x509crl)).getObjects();
                            while (objects.hasMoreElements()) {
                                gVar.add((org.bouncycastle.asn1.f) objects.nextElement());
                            }
                            gVar.add(distributionPoint.getName());
                            arrayList.add(new wf.p(vf.c.getInstance(new w1(gVar))));
                        } catch (Exception e10) {
                            throw new AnnotatedException("Could not read CRL issuer.", e10);
                        }
                    }
                    if (lVar.getDistributionPoint() == null) {
                        if (lVar.getCRLIssuer() == null) {
                            throw new AnnotatedException("Either the cRLIssuer or the distributionPoint field must be contained in DistributionPoint.");
                        }
                        wf.p[] names2 = lVar.getCRLIssuer().getNames();
                        while (i10 < names2.length) {
                            i10 = arrayList.contains(names2[i10]) ? 0 : i10 + 1;
                        }
                        throw new AnnotatedException("No match for certificate CRL issuing distribution point name to cRLIssuer CRL distribution point.");
                    }
                    wf.m distributionPoint2 = lVar.getDistributionPoint();
                    wf.p[] names3 = distributionPoint2.getType() == 0 ? wf.q.getInstance(distributionPoint2.getName()).getNames() : null;
                    if (distributionPoint2.getType() == 1) {
                        if (lVar.getCRLIssuer() != null) {
                            names = lVar.getCRLIssuer().getNames();
                        } else {
                            names = new wf.p[1];
                            try {
                                names[0] = new wf.p(r.c(obj));
                            } catch (Exception e11) {
                                throw new AnnotatedException("Could not read certificate issuer.", e11);
                            }
                        }
                        names3 = names;
                        for (int i11 = 0; i11 < names3.length; i11++) {
                            Enumeration objects2 = org.bouncycastle.asn1.b0.getInstance(names3[i11].getName().toASN1Primitive()).getObjects();
                            org.bouncycastle.asn1.g gVar2 = new org.bouncycastle.asn1.g();
                            while (objects2.hasMoreElements()) {
                                gVar2.add((org.bouncycastle.asn1.f) objects2.nextElement());
                            }
                            gVar2.add(distributionPoint2.getName());
                            names3[i11] = new wf.p(vf.c.getInstance(new w1(gVar2)));
                        }
                    }
                    if (names3 != null) {
                        while (i10 < names3.length) {
                            i10 = arrayList.contains(names3[i10]) ? 0 : i10 + 1;
                        }
                    }
                    throw new AnnotatedException("No match for certificate CRL issuing distribution point name to cRLIssuer CRL distribution point.");
                }
                try {
                    wf.e eVar = wf.e.getInstance(b.getExtensionValue((X509Extension) obj, BASIC_CONSTRAINTS));
                    if (obj instanceof X509Certificate) {
                        if (sVar.onlyContainsUserCerts() && eVar != null && eVar.isCA()) {
                            throw new AnnotatedException("CA Cert CRL only contains user certificates.");
                        }
                        if (sVar.onlyContainsCACerts() && (eVar == null || !eVar.isCA())) {
                            throw new AnnotatedException("End CRL only contains CA certificates.");
                        }
                    }
                    if (sVar.onlyContainsAttributeCerts()) {
                        throw new AnnotatedException("onlyContainsAttributeCerts boolean is asserted.");
                    }
                } catch (Exception e12) {
                    throw new AnnotatedException("Basic constraints extension could not be decoded.", e12);
                }
            }
        } catch (Exception e13) {
            throw new AnnotatedException("Issuing distribution point extension could not be decoded.", e13);
        }
    }

    public static void processCRLC(X509CRL x509crl, X509CRL x509crl2, vg.h hVar) throws AnnotatedException {
        if (x509crl == null) {
            return;
        }
        if (x509crl.hasUnsupportedCriticalExtension()) {
            throw new AnnotatedException("delta CRL has unsupported critical extensions");
        }
        try {
            String str = ISSUING_DISTRIBUTION_POINT;
            wf.s sVar = wf.s.getInstance(b.getExtensionValue(x509crl2, str));
            if (hVar.isUseDeltasEnabled()) {
                if (!r.d(x509crl).equals(r.d(x509crl2))) {
                    throw new AnnotatedException("Complete CRL issuer does not match delta CRL issuer.");
                }
                try {
                    wf.s sVar2 = wf.s.getInstance(b.getExtensionValue(x509crl, str));
                    if (sVar != null ? !sVar.equals(sVar2) : sVar2 != null) {
                        throw new AnnotatedException("Issuing distribution point extension from delta CRL and complete CRL does not match.");
                    }
                    try {
                        String str2 = AUTHORITY_KEY_IDENTIFIER;
                        org.bouncycastle.asn1.y extensionValue = b.getExtensionValue(x509crl2, str2);
                        try {
                            org.bouncycastle.asn1.y extensionValue2 = b.getExtensionValue(x509crl, str2);
                            if (extensionValue == null) {
                                throw new AnnotatedException("CRL authority key identifier is null.");
                            }
                            if (extensionValue2 == null) {
                                throw new AnnotatedException("Delta CRL authority key identifier is null.");
                            }
                            if (!extensionValue.equals(extensionValue2)) {
                                throw new AnnotatedException("Delta CRL authority key identifier does not match complete CRL authority key identifier.");
                            }
                        } catch (AnnotatedException e10) {
                            throw new AnnotatedException("Authority key identifier extension could not be extracted from delta CRL.", e10);
                        }
                    } catch (AnnotatedException e11) {
                        throw new AnnotatedException("Authority key identifier extension could not be extracted from complete CRL.", e11);
                    }
                } catch (Exception e12) {
                    throw new AnnotatedException("Issuing distribution point extension from delta CRL could not be decoded.", e12);
                }
            }
        } catch (Exception e13) {
            throw new AnnotatedException("Issuing distribution point extension could not be decoded.", e13);
        }
    }

    public static e0 processCRLD(X509CRL x509crl, wf.l lVar) throws AnnotatedException {
        try {
            wf.s sVar = wf.s.getInstance(b.getExtensionValue(x509crl, ISSUING_DISTRIBUTION_POINT));
            if (sVar != null && sVar.getOnlySomeReasons() != null && lVar.getReasons() != null) {
                return new e0(lVar.getReasons()).d(new e0(sVar.getOnlySomeReasons()));
            }
            if ((sVar == null || sVar.getOnlySomeReasons() == null) && lVar.getReasons() == null) {
                return e0.f35502b;
            }
            return (lVar.getReasons() == null ? e0.f35502b : new e0(lVar.getReasons())).d(sVar == null ? e0.f35502b : new e0(sVar.getOnlySomeReasons()));
        } catch (Exception e10) {
            throw new AnnotatedException("Issuing distribution point extension could not be decoded.", e10);
        }
    }

    public static Set processCRLF(X509CRL x509crl, Object obj, X509Certificate x509Certificate, PublicKey publicKey, vg.h hVar, List list, org.bouncycastle.jcajce.util.b bVar) throws AnnotatedException {
        int i10;
        X509CertSelector x509CertSelector = new X509CertSelector();
        try {
            x509CertSelector.setSubject(r.d(x509crl).getEncoded());
            vg.f fVarBuild = new f.b(x509CertSelector).build();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            try {
                b.findCertificates(linkedHashSet, fVarBuild, hVar.getCertificateStores());
                b.findCertificates(linkedHashSet, fVarBuild, hVar.getCertStores());
                linkedHashSet.add(x509Certificate);
                Iterator it = linkedHashSet.iterator();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    X509Certificate x509Certificate2 = (X509Certificate) it.next();
                    if (x509Certificate2.equals(x509Certificate)) {
                        arrayList.add(x509Certificate2);
                        arrayList2.add(publicKey);
                    } else {
                        try {
                            CertPathBuilderSpi lVar = f35501a != null ? new l(true) : new k(true);
                            X509CertSelector x509CertSelector2 = new X509CertSelector();
                            x509CertSelector2.setCertificate(x509Certificate2);
                            h.b targetConstraints = new h.b(hVar).setTargetConstraints(new f.b(x509CertSelector2).build());
                            if (list.contains(x509Certificate2)) {
                                targetConstraints.setRevocationEnabled(false);
                            } else {
                                targetConstraints.setRevocationEnabled(true);
                            }
                            List<? extends Certificate> certificates = lVar.engineBuild(new g.b(targetConstraints.build()).build()).getCertPath().getCertificates();
                            arrayList.add(x509Certificate2);
                            arrayList2.add(b.getNextWorkingKey(certificates, 0, bVar));
                        } catch (CertPathBuilderException e10) {
                            throw new AnnotatedException("CertPath for CRL signer failed to validate.", e10);
                        } catch (CertPathValidatorException e11) {
                            throw new AnnotatedException("Public key of issuer certificate of CRL could not be retrieved.", e11);
                        } catch (Exception e12) {
                            throw new AnnotatedException(e12.getMessage());
                        }
                    }
                }
                HashSet hashSet = new HashSet();
                AnnotatedException annotatedException = null;
                for (i10 = 0; i10 < arrayList.size(); i10++) {
                    boolean[] keyUsage = ((X509Certificate) arrayList.get(i10)).getKeyUsage();
                    if (keyUsage == null || (keyUsage.length > 6 && keyUsage[6])) {
                        hashSet.add(arrayList2.get(i10));
                    } else {
                        annotatedException = new AnnotatedException("Issuer certificate key usage extension does not permit CRL signing.");
                    }
                }
                if (hashSet.isEmpty() && annotatedException == null) {
                    throw new AnnotatedException("Cannot find a valid issuer certificate.");
                }
                if (!hashSet.isEmpty() || annotatedException == null) {
                    return hashSet;
                }
                throw annotatedException;
            } catch (AnnotatedException e13) {
                throw new AnnotatedException("Issuer certificate for CRL cannot be searched.", e13);
            }
        } catch (IOException e14) {
            throw new AnnotatedException("Subject criteria for certificate selector to find issuer certificate for CRL could not be set.", e14);
        }
    }

    public static PublicKey processCRLG(X509CRL x509crl, Set set) throws AnnotatedException {
        Iterator it = set.iterator();
        Exception e10 = null;
        while (it.hasNext()) {
            PublicKey publicKey = (PublicKey) it.next();
            try {
                x509crl.verify(publicKey);
                return publicKey;
            } catch (Exception e11) {
                e10 = e11;
            }
        }
        throw new AnnotatedException("Cannot verify CRL.", e10);
    }

    public static X509CRL processCRLH(Set set, PublicKey publicKey) throws AnnotatedException {
        Iterator it = set.iterator();
        Exception e10 = null;
        while (it.hasNext()) {
            X509CRL x509crl = (X509CRL) it.next();
            try {
                x509crl.verify(publicKey);
                return x509crl;
            } catch (Exception e11) {
                e10 = e11;
            }
        }
        if (e10 == null) {
            return null;
        }
        throw new AnnotatedException("Cannot verify delta CRL.", e10);
    }

    public static void processCRLI(Date date, X509CRL x509crl, Object obj, c cVar, vg.h hVar) throws AnnotatedException {
        if (!hVar.isUseDeltasEnabled() || x509crl == null) {
            return;
        }
        b.getCertStatus(date, x509crl, obj, cVar);
    }

    public static void processCRLJ(Date date, X509CRL x509crl, Object obj, c cVar) throws AnnotatedException {
        if (cVar.getCertStatus() == 11) {
            b.getCertStatus(date, x509crl, obj, cVar);
        }
    }

    public static void processCertA(CertPath certPath, vg.h hVar, Date date, vg.c cVar, int i10, PublicKey publicKey, boolean z10, vf.c cVar2, X509Certificate x509Certificate) throws CertPathValidatorException {
        X509Certificate x509Certificate2 = (X509Certificate) certPath.getCertificates().get(i10);
        if (!z10) {
            try {
                b.verifyX509Certificate(x509Certificate2, publicKey, hVar.getSigProvider());
            } catch (GeneralSecurityException e10) {
                throw new ExtCertPathValidatorException("Could not validate certificate signature.", e10, certPath, i10);
            }
        }
        try {
            Date validCertDateFromValidityModel = b.getValidCertDateFromValidityModel(date, hVar.getValidityModel(), certPath, i10);
            try {
                x509Certificate2.checkValidity(validCertDateFromValidityModel);
                if (cVar != null) {
                    cVar.initialize(new vg.d(hVar, validCertDateFromValidityModel, certPath, i10, x509Certificate, publicKey));
                    cVar.check(x509Certificate2);
                }
                vf.c cVarE = r.e(x509Certificate2);
                if (cVarE.equals(cVar2)) {
                    return;
                }
                throw new ExtCertPathValidatorException("IssuerName(" + cVarE + ") does not match SubjectName(" + cVar2 + ") of signing certificate.", null, certPath, i10);
            } catch (CertificateExpiredException e11) {
                throw new ExtCertPathValidatorException("Could not validate certificate: " + e11.getMessage(), e11, certPath, i10);
            } catch (CertificateNotYetValidException e12) {
                throw new ExtCertPathValidatorException("Could not validate certificate: " + e12.getMessage(), e12, certPath, i10);
            }
        } catch (AnnotatedException e13) {
            throw new ExtCertPathValidatorException("Could not validate time of certificate.", e13, certPath, i10);
        }
    }

    public static void processCertBC(CertPath certPath, int i10, p pVar, boolean z10) throws CertPathValidatorException {
        List<? extends Certificate> certificates = certPath.getCertificates();
        X509Certificate x509Certificate = (X509Certificate) certificates.get(i10);
        int size = certificates.size();
        int i11 = size - i10;
        if (!b.isSelfIssued(x509Certificate) || (i11 >= size && !z10)) {
            try {
                org.bouncycastle.asn1.b0 b0Var = org.bouncycastle.asn1.b0.getInstance(r.f(x509Certificate));
                try {
                    pVar.checkPermittedDN(b0Var);
                    pVar.checkExcludedDN(b0Var);
                    try {
                        wf.q qVar = wf.q.getInstance(b.getExtensionValue(x509Certificate, SUBJECT_ALTERNATIVE_NAME));
                        vf.b[] rDNs = vf.c.getInstance(b0Var).getRDNs(org.bouncycastle.asn1.x500.style.c.EmailAddress);
                        for (int i12 = 0; i12 != rDNs.length; i12++) {
                            wf.p pVar2 = new wf.p(1, ((org.bouncycastle.asn1.g0) rDNs[i12].getFirst().getValue()).getString());
                            try {
                                pVar.checkPermitted(pVar2);
                                pVar.checkExcluded(pVar2);
                            } catch (PKIXNameConstraintValidatorException e10) {
                                throw new CertPathValidatorException("Subtree check for certificate subject alternative email failed.", e10, certPath, i10);
                            }
                        }
                        if (qVar != null) {
                            try {
                                wf.p[] names = qVar.getNames();
                                for (int i13 = 0; i13 < names.length; i13++) {
                                    try {
                                        pVar.checkPermitted(names[i13]);
                                        pVar.checkExcluded(names[i13]);
                                    } catch (PKIXNameConstraintValidatorException e11) {
                                        throw new CertPathValidatorException("Subtree check for certificate subject alternative name failed.", e11, certPath, i10);
                                    }
                                }
                            } catch (Exception e12) {
                                throw new CertPathValidatorException("Subject alternative name contents could not be decoded.", e12, certPath, i10);
                            }
                        }
                    } catch (Exception e13) {
                        throw new CertPathValidatorException("Subject alternative name extension could not be decoded.", e13, certPath, i10);
                    }
                } catch (PKIXNameConstraintValidatorException e14) {
                    throw new CertPathValidatorException("Subtree check for certificate subject failed.", e14, certPath, i10);
                }
            } catch (Exception e15) {
                throw new CertPathValidatorException("Exception extracting subject name when checking subtrees.", e15, certPath, i10);
            }
        }
    }

    public static q processCertD(CertPath certPath, int i10, Set set, q qVar, List[] listArr, int i11, boolean z10) throws CertPathValidatorException {
        String id2;
        int i12;
        List<? extends Certificate> certificates = certPath.getCertificates();
        X509Certificate x509Certificate = (X509Certificate) certificates.get(i10);
        int size = certificates.size();
        int i13 = size - i10;
        try {
            org.bouncycastle.asn1.b0 b0Var = org.bouncycastle.asn1.b0.getInstance(b.getExtensionValue(x509Certificate, CERTIFICATE_POLICIES));
            if (b0Var == null || qVar == null) {
                return null;
            }
            Enumeration objects = b0Var.getObjects();
            HashSet hashSet = new HashSet();
            while (objects.hasMoreElements()) {
                wf.z zVar = wf.z.getInstance(objects.nextElement());
                org.bouncycastle.asn1.u policyIdentifier = zVar.getPolicyIdentifier();
                hashSet.add(policyIdentifier.getId());
                if (!"2.5.29.32.0".equals(policyIdentifier.getId())) {
                    try {
                        Set qualifierSet = b.getQualifierSet(zVar.getPolicyQualifiers());
                        if (!b.processCertD1i(i13, listArr, policyIdentifier, qualifierSet)) {
                            b.processCertD1ii(i13, listArr, policyIdentifier, qualifierSet);
                        }
                    } catch (CertPathValidatorException e10) {
                        throw new ExtCertPathValidatorException("Policy qualifier info set could not be build.", e10, certPath, i10);
                    }
                }
            }
            if (set.isEmpty() || set.contains("2.5.29.32.0")) {
                set.clear();
                set.addAll(hashSet);
            } else {
                HashSet hashSet2 = new HashSet();
                for (Object obj : set) {
                    if (hashSet.contains(obj)) {
                        hashSet2.add(obj);
                    }
                }
                set.clear();
                set.addAll(hashSet2);
            }
            if (i11 > 0 || ((i13 < size || z10) && b.isSelfIssued(x509Certificate))) {
                Enumeration objects2 = b0Var.getObjects();
                while (true) {
                    if (!objects2.hasMoreElements()) {
                        break;
                    }
                    wf.z zVar2 = wf.z.getInstance(objects2.nextElement());
                    if ("2.5.29.32.0".equals(zVar2.getPolicyIdentifier().getId())) {
                        Set qualifierSet2 = b.getQualifierSet(zVar2.getPolicyQualifiers());
                        List list = listArr[i13 - 1];
                        for (int i14 = 0; i14 < list.size(); i14++) {
                            q qVar2 = (q) list.get(i14);
                            for (Object obj2 : qVar2.getExpectedPolicies()) {
                                if (obj2 instanceof String) {
                                    id2 = (String) obj2;
                                } else if (obj2 instanceof org.bouncycastle.asn1.u) {
                                    id2 = ((org.bouncycastle.asn1.u) obj2).getId();
                                }
                                String str = id2;
                                Iterator children = qVar2.getChildren();
                                boolean z11 = false;
                                while (children.hasNext()) {
                                    if (str.equals(((q) children.next()).getValidPolicy())) {
                                        z11 = true;
                                    }
                                }
                                if (!z11) {
                                    HashSet hashSet3 = new HashSet();
                                    hashSet3.add(str);
                                    q qVar3 = new q(new ArrayList(), i13, hashSet3, qVar2, qualifierSet2, str, false);
                                    qVar2.addChild(qVar3);
                                    listArr[i13].add(qVar3);
                                }
                            }
                        }
                    }
                }
            }
            q qVarRemovePolicyNode = qVar;
            for (int i15 = i13 - 1; i15 >= 0; i15--) {
                List list2 = listArr[i15];
                for (0; i12 < list2.size(); i12 + 1) {
                    q qVar4 = (q) list2.get(i12);
                    i12 = (qVar4.hasChildren() || (qVarRemovePolicyNode = b.removePolicyNode(qVarRemovePolicyNode, listArr, qVar4)) != null) ? i12 + 1 : 0;
                }
            }
            Set<String> criticalExtensionOIDs = x509Certificate.getCriticalExtensionOIDs();
            if (criticalExtensionOIDs != null) {
                boolean zContains = criticalExtensionOIDs.contains(CERTIFICATE_POLICIES);
                List list3 = listArr[i13];
                for (int i16 = 0; i16 < list3.size(); i16++) {
                    ((q) list3.get(i16)).setCritical(zContains);
                }
            }
            return qVarRemovePolicyNode;
        } catch (AnnotatedException e11) {
            throw new ExtCertPathValidatorException("Could not read certificate policies extension from certificate.", e11, certPath, i10);
        }
    }

    public static q processCertE(CertPath certPath, int i10, q qVar) throws CertPathValidatorException {
        try {
            if (org.bouncycastle.asn1.b0.getInstance(b.getExtensionValue((X509Certificate) certPath.getCertificates().get(i10), CERTIFICATE_POLICIES)) == null) {
                return null;
            }
            return qVar;
        } catch (AnnotatedException e10) {
            throw new ExtCertPathValidatorException("Could not read certificate policies extension from certificate.", e10, certPath, i10);
        }
    }

    public static void processCertF(CertPath certPath, int i10, q qVar, int i11) throws CertPathValidatorException {
        if (i11 <= 0 && qVar == null) {
            throw new ExtCertPathValidatorException("No valid policy tree found when one expected.", null, certPath, i10);
        }
    }

    public static int wrapupCertA(int i10, X509Certificate x509Certificate) {
        return (b.isSelfIssued(x509Certificate) || i10 == 0) ? i10 : i10 - 1;
    }

    public static int wrapupCertB(CertPath certPath, int i10, int i11) throws CertPathValidatorException {
        try {
            org.bouncycastle.asn1.b0 b0Var = org.bouncycastle.asn1.b0.getInstance(b.getExtensionValue((X509Certificate) certPath.getCertificates().get(i10), POLICY_CONSTRAINTS));
            if (b0Var != null) {
                Enumeration objects = b0Var.getObjects();
                while (objects.hasMoreElements()) {
                    org.bouncycastle.asn1.j0 j0Var = (org.bouncycastle.asn1.j0) objects.nextElement();
                    if (j0Var.getTagNo() == 0) {
                        try {
                            if (org.bouncycastle.asn1.p.getInstance(j0Var, false).intValueExact() == 0) {
                                return 0;
                            }
                        } catch (Exception e10) {
                            throw new ExtCertPathValidatorException("Policy constraints requireExplicitPolicy field could not be decoded.", e10, certPath, i10);
                        }
                    }
                }
            }
            return i11;
        } catch (AnnotatedException e11) {
            throw new ExtCertPathValidatorException("Policy constraints could not be decoded.", e11, certPath, i10);
        }
    }

    public static void wrapupCertF(CertPath certPath, int i10, List list, Set set) throws CertPathValidatorException {
        X509Certificate x509Certificate = (X509Certificate) certPath.getCertificates().get(i10);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            try {
                ((PKIXCertPathChecker) it.next()).check(x509Certificate, set);
            } catch (CertPathValidatorException e10) {
                throw new ExtCertPathValidatorException(e10.getMessage(), e10, certPath, i10);
            } catch (Exception e11) {
                throw new CertPathValidatorException("Additional certificate path checker failed.", e11, certPath, i10);
            }
        }
        if (set.isEmpty()) {
            return;
        }
        throw new ExtCertPathValidatorException("Certificate has unsupported critical extension: " + set, null, certPath, i10);
    }

    public static q wrapupCertG(CertPath certPath, vg.h hVar, Set set, int i10, List[] listArr, q qVar, Set set2) throws CertPathValidatorException {
        int size = certPath.getCertificates().size();
        if (qVar == null) {
            if (hVar.isExplicitPolicyRequired()) {
                throw new ExtCertPathValidatorException("Explicit policy requested but none available.", null, certPath, i10);
            }
            return null;
        }
        if (b.isAnyPolicy(set)) {
            if (!hVar.isExplicitPolicyRequired()) {
                return qVar;
            }
            if (set2.isEmpty()) {
                throw new ExtCertPathValidatorException("Explicit policy requested but none available.", null, certPath, i10);
            }
            HashSet hashSet = new HashSet();
            for (List list : listArr) {
                for (int i11 = 0; i11 < list.size(); i11++) {
                    q qVar2 = (q) list.get(i11);
                    if ("2.5.29.32.0".equals(qVar2.getValidPolicy())) {
                        Iterator children = qVar2.getChildren();
                        while (children.hasNext()) {
                            hashSet.add(children.next());
                        }
                    }
                }
            }
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                set2.contains(((q) it.next()).getValidPolicy());
            }
            for (int i12 = size - 1; i12 >= 0; i12--) {
                List list2 = listArr[i12];
                for (int i13 = 0; i13 < list2.size(); i13++) {
                    q qVar3 = (q) list2.get(i13);
                    if (!qVar3.hasChildren()) {
                        qVar = b.removePolicyNode(qVar, listArr, qVar3);
                    }
                }
            }
            return qVar;
        }
        HashSet<q> hashSet2 = new HashSet();
        for (List list3 : listArr) {
            for (int i14 = 0; i14 < list3.size(); i14++) {
                q qVar4 = (q) list3.get(i14);
                if ("2.5.29.32.0".equals(qVar4.getValidPolicy())) {
                    Iterator children2 = qVar4.getChildren();
                    while (children2.hasNext()) {
                        q qVar5 = (q) children2.next();
                        if (!"2.5.29.32.0".equals(qVar5.getValidPolicy())) {
                            hashSet2.add(qVar5);
                        }
                    }
                }
            }
        }
        for (q qVar6 : hashSet2) {
            if (!set.contains(qVar6.getValidPolicy())) {
                qVar = b.removePolicyNode(qVar, listArr, qVar6);
            }
        }
        if (qVar != null) {
            for (int i15 = size - 1; i15 >= 0; i15--) {
                List list4 = listArr[i15];
                for (int i16 = 0; i16 < list4.size(); i16++) {
                    q qVar7 = (q) list4.get(i16);
                    if (!qVar7.hasChildren()) {
                        qVar = b.removePolicyNode(qVar, listArr, qVar7);
                    }
                }
            }
        }
        return qVar;
    }
}
