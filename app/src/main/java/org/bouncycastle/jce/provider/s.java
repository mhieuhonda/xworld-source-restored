package org.bouncycastle.jce.provider;

import java.security.cert.CertPathValidatorException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.Date;

/* JADX INFO: loaded from: classes7.dex */
public class s implements vg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final org.bouncycastle.jcajce.util.b f35527a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public vg.d f35528b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Date f35529c = null;

    public s(org.bouncycastle.jcajce.util.b bVar) {
        this.f35527a = bVar;
    }

    @Override // vg.c
    public void check(Certificate certificate) throws CertPathValidatorException {
        try {
            vg.d dVar = this.f35528b;
            d0.checkCRLs(dVar, dVar.getParamsPKIX(), this.f35529c, this.f35528b.getValidDate(), (X509Certificate) certificate, this.f35528b.getSigningCert(), this.f35528b.getWorkingPublicKey(), this.f35528b.getCertPath().getCertificates(), this.f35527a);
        } catch (AnnotatedException e10) {
            throw new CertPathValidatorException(e10.getMessage(), e10.getCause() != null ? e10.getCause() : e10, this.f35528b.getCertPath(), this.f35528b.getIndex());
        }
    }

    public void init(boolean z10) throws CertPathValidatorException {
        if (z10) {
            throw new CertPathValidatorException("forward checking not supported");
        }
        this.f35528b = null;
        this.f35529c = new Date();
    }

    @Override // vg.c
    public void initialize(vg.d dVar) {
        this.f35528b = dVar;
        this.f35529c = new Date();
    }

    @Override // vg.c
    public void setParameter(String str, Object obj) {
    }
}
