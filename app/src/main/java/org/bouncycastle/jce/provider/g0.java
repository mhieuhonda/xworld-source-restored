package org.bouncycastle.jce.provider;

import java.security.cert.CertPathValidatorException;
import java.security.cert.Certificate;
import java.security.cert.PKIXCertPathChecker;

/* JADX INFO: loaded from: classes7.dex */
public class g0 implements vg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PKIXCertPathChecker f35504a;

    public g0(PKIXCertPathChecker pKIXCertPathChecker) {
        this.f35504a = pKIXCertPathChecker;
    }

    @Override // vg.c
    public void check(Certificate certificate) throws CertPathValidatorException {
        this.f35504a.check(certificate);
    }

    @Override // vg.c
    public void initialize(vg.d dVar) throws CertPathValidatorException {
        this.f35504a.init(false);
    }

    @Override // vg.c
    public void setParameter(String str, Object obj) {
    }
}
