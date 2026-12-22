package org.bouncycastle.jce.provider;

import java.security.cert.CertPathValidatorException;
import java.security.cert.Certificate;
import java.security.cert.PKIXRevocationChecker;
import java.security.cert.X509Certificate;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public class c0 extends PKIXRevocationChecker implements vg.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Map f35494e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final org.bouncycastle.jcajce.util.b f35495a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f35496b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final x f35497c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public vg.d f35498d;

    static {
        HashMap map = new HashMap();
        f35494e = map;
        map.put(new org.bouncycastle.asn1.u("1.2.840.113549.1.1.5"), "SHA1WITHRSA");
        map.put(qf.c.sha224WithRSAEncryption, "SHA224WITHRSA");
        map.put(qf.c.sha256WithRSAEncryption, "SHA256WITHRSA");
        map.put(qf.c.sha384WithRSAEncryption, "SHA384WITHRSA");
        map.put(qf.c.sha512WithRSAEncryption, "SHA512WITHRSA");
        map.put(mf.a.gostR3411_94_with_gostR3410_94, "GOST3411WITHGOST3410");
        map.put(mf.a.gostR3411_94_with_gostR3410_2001, "GOST3411WITHECGOST3410");
        map.put(ug.a.id_tc26_signwithdigest_gost_3410_12_256, "GOST3411-2012-256WITHECGOST3410-2012-256");
        map.put(ug.a.id_tc26_signwithdigest_gost_3410_12_512, "GOST3411-2012-512WITHECGOST3410-2012-512");
        map.put(ig.a.ecdsa_plain_SHA1, "SHA1WITHPLAIN-ECDSA");
        map.put(ig.a.ecdsa_plain_SHA224, "SHA224WITHPLAIN-ECDSA");
        map.put(ig.a.ecdsa_plain_SHA256, "SHA256WITHPLAIN-ECDSA");
        map.put(ig.a.ecdsa_plain_SHA384, "SHA384WITHPLAIN-ECDSA");
        map.put(ig.a.ecdsa_plain_SHA512, "SHA512WITHPLAIN-ECDSA");
        map.put(ig.a.ecdsa_plain_RIPEMD160, "RIPEMD160WITHPLAIN-ECDSA");
        map.put(kg.a.id_TA_ECDSA_SHA_1, "SHA1WITHCVC-ECDSA");
        map.put(kg.a.id_TA_ECDSA_SHA_224, "SHA224WITHCVC-ECDSA");
        map.put(kg.a.id_TA_ECDSA_SHA_256, "SHA256WITHCVC-ECDSA");
        map.put(kg.a.id_TA_ECDSA_SHA_384, "SHA384WITHCVC-ECDSA");
        map.put(kg.a.id_TA_ECDSA_SHA_512, "SHA512WITHCVC-ECDSA");
        map.put(ng.a.id_alg_xmss, "XMSS");
        map.put(ng.a.id_alg_xmssmt, "XMSSMT");
        map.put(new org.bouncycastle.asn1.u("1.2.840.113549.1.1.4"), "MD5WITHRSA");
        map.put(new org.bouncycastle.asn1.u("1.2.840.113549.1.1.2"), "MD2WITHRSA");
        map.put(new org.bouncycastle.asn1.u("1.2.840.10040.4.3"), "SHA1WITHDSA");
        map.put(org.bouncycastle.asn1.x9.m.ecdsa_with_SHA1, "SHA1WITHECDSA");
        map.put(org.bouncycastle.asn1.x9.m.ecdsa_with_SHA224, "SHA224WITHECDSA");
        map.put(org.bouncycastle.asn1.x9.m.ecdsa_with_SHA256, "SHA256WITHECDSA");
        map.put(org.bouncycastle.asn1.x9.m.ecdsa_with_SHA384, "SHA384WITHECDSA");
        map.put(org.bouncycastle.asn1.x9.m.ecdsa_with_SHA512, "SHA512WITHECDSA");
        map.put(tg.b.sha1WithRSA, "SHA1WITHRSA");
        map.put(tg.b.dsaWithSHA1, "SHA1WITHDSA");
        map.put(of.b.dsa_with_sha224, "SHA224WITHDSA");
        map.put(of.b.dsa_with_sha256, "SHA256WITHDSA");
    }

    public c0(org.bouncycastle.jcajce.util.b bVar) {
        this.f35495a = bVar;
        this.f35496b = new s(bVar);
        this.f35497c = new x(this, bVar);
    }

    public final boolean a(PKIXRevocationChecker.Option option) {
        return getOptions().contains(option);
    }

    @Override // java.security.cert.PKIXCertPathChecker
    public void check(Certificate certificate, Collection<String> collection) throws CertPathValidatorException {
        X509Certificate x509Certificate = (X509Certificate) certificate;
        if (!a(PKIXRevocationChecker.Option.ONLY_END_ENTITY) || x509Certificate.getBasicConstraints() == -1) {
            if (a(PKIXRevocationChecker.Option.PREFER_CRLS)) {
                try {
                    this.f35496b.check(certificate);
                    return;
                } catch (RecoverableCertPathValidatorException e10) {
                    if (a(PKIXRevocationChecker.Option.NO_FALLBACK)) {
                        throw e10;
                    }
                    this.f35497c.check(certificate);
                    return;
                }
            }
            try {
                this.f35497c.check(certificate);
            } catch (RecoverableCertPathValidatorException e11) {
                if (a(PKIXRevocationChecker.Option.NO_FALLBACK)) {
                    throw e11;
                }
                this.f35496b.check(certificate);
            }
        }
    }

    @Override // java.security.cert.PKIXRevocationChecker
    public List<CertPathValidatorException> getSoftFailExceptions() {
        return this.f35497c.getSoftFailExceptions();
    }

    @Override // java.security.cert.PKIXCertPathChecker
    public Set<String> getSupportedExtensions() {
        return null;
    }

    @Override // java.security.cert.PKIXCertPathChecker, java.security.cert.CertPathChecker
    public void init(boolean z10) throws CertPathValidatorException {
        this.f35498d = null;
        this.f35496b.init(z10);
        this.f35497c.init(z10);
    }

    @Override // vg.c
    public void initialize(vg.d dVar) {
        this.f35498d = dVar;
        this.f35496b.initialize(dVar);
        this.f35497c.initialize(dVar);
    }

    @Override // java.security.cert.PKIXCertPathChecker, java.security.cert.CertPathChecker
    public boolean isForwardCheckingSupported() {
        return false;
    }

    @Override // vg.c
    public void setParameter(String str, Object obj) {
    }
}
