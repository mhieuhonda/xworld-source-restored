package org.bouncycastle.x509;

import j$.util.DesugarCollections;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidParameterException;
import java.security.cert.PKIXBuilderParameters;
import java.security.cert.PKIXParameters;
import java.security.cert.X509CertSelector;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import org.bouncycastle.util.p;

/* JADX INFO: loaded from: classes7.dex */
public class a extends b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f36326k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Set f36327l;

    public a(Set set, p pVar) throws InvalidAlgorithmParameterException {
        super(set);
        this.f36326k = 5;
        this.f36327l = Collections.EMPTY_SET;
        setTargetConstraints(pVar);
    }

    public static b getInstance(PKIXParameters pKIXParameters) {
        try {
            a aVar = new a(pKIXParameters.getTrustAnchors(), e.getInstance((X509CertSelector) pKIXParameters.getTargetCertConstraints()));
            aVar.setParams(pKIXParameters);
            return aVar;
        } catch (Exception e10) {
            throw new RuntimeException(e10.getMessage());
        }
    }

    @Override // org.bouncycastle.x509.b, java.security.cert.PKIXParameters, java.security.cert.CertPathParameters
    public Object clone() {
        try {
            a aVar = new a(getTrustAnchors(), getTargetConstraints());
            aVar.setParams(this);
            return aVar;
        } catch (Exception e10) {
            throw new RuntimeException(e10.getMessage());
        }
    }

    public Set getExcludedCerts() {
        return DesugarCollections.unmodifiableSet(this.f36327l);
    }

    public int getMaxPathLength() {
        return this.f36326k;
    }

    public void setExcludedCerts(Set set) {
        if (set == null) {
            Set set2 = Collections.EMPTY_SET;
        } else {
            this.f36327l = new HashSet(set);
        }
    }

    public void setMaxPathLength(int i10) {
        if (i10 < -1) {
            throw new InvalidParameterException("The maximum path length parameter can not be less than -1.");
        }
        this.f36326k = i10;
    }

    @Override // org.bouncycastle.x509.b
    public void setParams(PKIXParameters pKIXParameters) {
        super.setParams(pKIXParameters);
        if (pKIXParameters instanceof a) {
            a aVar = (a) pKIXParameters;
            this.f36326k = aVar.f36326k;
            this.f36327l = new HashSet(aVar.f36327l);
        }
        if (pKIXParameters instanceof PKIXBuilderParameters) {
            this.f36326k = ((PKIXBuilderParameters) pKIXParameters).getMaxPathLength();
        }
    }
}
