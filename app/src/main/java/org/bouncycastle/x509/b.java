package org.bouncycastle.x509;

import j$.util.DesugarCollections;
import java.security.InvalidAlgorithmParameterException;
import java.security.cert.CertSelector;
import java.security.cert.CertStore;
import java.security.cert.PKIXParameters;
import java.security.cert.TrustAnchor;
import java.security.cert.X509CertSelector;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.bouncycastle.util.p;
import org.bouncycastle.util.q;

/* JADX INFO: loaded from: classes7.dex */
public class b extends PKIXParameters {
    public static final int CHAIN_VALIDITY_MODEL = 1;
    public static final int PKIX_VALIDITY_MODEL = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List f36328a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p f36329b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f36330c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List f36331d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Set f36332e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Set f36333f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Set f36334g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Set f36335h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f36336i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f36337j;

    public b(Set set) throws InvalidAlgorithmParameterException {
        super((Set<TrustAnchor>) set);
        this.f36336i = 0;
        this.f36337j = false;
        this.f36328a = new ArrayList();
        this.f36331d = new ArrayList();
        this.f36332e = new HashSet();
        this.f36333f = new HashSet();
        this.f36334g = new HashSet();
        this.f36335h = new HashSet();
    }

    public static b getInstance(PKIXParameters pKIXParameters) {
        try {
            b bVar = new b(pKIXParameters.getTrustAnchors());
            bVar.setParams(pKIXParameters);
            return bVar;
        } catch (Exception e10) {
            throw new RuntimeException(e10.getMessage());
        }
    }

    public void addAddionalStore(q qVar) {
        addAdditionalStore(qVar);
    }

    public void addAdditionalStore(q qVar) {
        if (qVar != null) {
            this.f36331d.add(qVar);
        }
    }

    public void addStore(q qVar) {
        if (qVar != null) {
            this.f36328a.add(qVar);
        }
    }

    @Override // java.security.cert.PKIXParameters, java.security.cert.CertPathParameters
    public Object clone() {
        try {
            b bVar = new b(getTrustAnchors());
            bVar.setParams(this);
            return bVar;
        } catch (Exception e10) {
            throw new RuntimeException(e10.getMessage());
        }
    }

    public List getAdditionalStores() {
        return DesugarCollections.unmodifiableList(this.f36331d);
    }

    public Set getAttrCertCheckers() {
        return DesugarCollections.unmodifiableSet(this.f36335h);
    }

    public Set getNecessaryACAttributes() {
        return DesugarCollections.unmodifiableSet(this.f36333f);
    }

    public Set getProhibitedACAttributes() {
        return DesugarCollections.unmodifiableSet(this.f36334g);
    }

    public List getStores() {
        return DesugarCollections.unmodifiableList(new ArrayList(this.f36328a));
    }

    public p getTargetConstraints() {
        p pVar = this.f36329b;
        if (pVar != null) {
            return (p) pVar.clone();
        }
        return null;
    }

    public Set getTrustedACIssuers() {
        return DesugarCollections.unmodifiableSet(this.f36332e);
    }

    public int getValidityModel() {
        return this.f36336i;
    }

    public boolean isAdditionalLocationsEnabled() {
        return this.f36330c;
    }

    public boolean isUseDeltasEnabled() {
        return this.f36337j;
    }

    public void setAdditionalLocationsEnabled(boolean z10) {
        this.f36330c = z10;
    }

    public void setAttrCertCheckers(Set set) {
        if (set == null) {
            this.f36335h.clear();
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (!(it.next() instanceof c)) {
                throw new ClassCastException("All elements of set must be of type " + c.class.getName() + v8.a.JWT_DELIMITER);
            }
        }
        this.f36335h.clear();
        this.f36335h.addAll(set);
    }

    @Override // java.security.cert.PKIXParameters
    public void setCertStores(List list) {
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                addCertStore((CertStore) it.next());
            }
        }
    }

    public void setNecessaryACAttributes(Set set) {
        if (set == null) {
            this.f36333f.clear();
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (!(it.next() instanceof String)) {
                throw new ClassCastException("All elements of set must be of type String.");
            }
        }
        this.f36333f.clear();
        this.f36333f.addAll(set);
    }

    public void setParams(PKIXParameters pKIXParameters) {
        setDate(pKIXParameters.getDate());
        setCertPathCheckers(pKIXParameters.getCertPathCheckers());
        setCertStores(pKIXParameters.getCertStores());
        setAnyPolicyInhibited(pKIXParameters.isAnyPolicyInhibited());
        setExplicitPolicyRequired(pKIXParameters.isExplicitPolicyRequired());
        setPolicyMappingInhibited(pKIXParameters.isPolicyMappingInhibited());
        setRevocationEnabled(pKIXParameters.isRevocationEnabled());
        setInitialPolicies(pKIXParameters.getInitialPolicies());
        setPolicyQualifiersRejected(pKIXParameters.getPolicyQualifiersRejected());
        setSigProvider(pKIXParameters.getSigProvider());
        setTargetCertConstraints(pKIXParameters.getTargetCertConstraints());
        try {
            setTrustAnchors(pKIXParameters.getTrustAnchors());
            if (pKIXParameters instanceof b) {
                b bVar = (b) pKIXParameters;
                this.f36336i = bVar.f36336i;
                this.f36337j = bVar.f36337j;
                this.f36330c = bVar.f36330c;
                p pVar = bVar.f36329b;
                this.f36329b = pVar == null ? null : (p) pVar.clone();
                this.f36328a = new ArrayList(bVar.f36328a);
                this.f36331d = new ArrayList(bVar.f36331d);
                this.f36332e = new HashSet(bVar.f36332e);
                this.f36334g = new HashSet(bVar.f36334g);
                this.f36333f = new HashSet(bVar.f36333f);
                this.f36335h = new HashSet(bVar.f36335h);
            }
        } catch (Exception e10) {
            throw new RuntimeException(e10.getMessage());
        }
    }

    public void setProhibitedACAttributes(Set set) {
        if (set == null) {
            this.f36334g.clear();
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (!(it.next() instanceof String)) {
                throw new ClassCastException("All elements of set must be of type String.");
            }
        }
        this.f36334g.clear();
        this.f36334g.addAll(set);
    }

    public void setStores(List list) {
        if (list == null) {
            this.f36328a = new ArrayList();
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (!(it.next() instanceof q)) {
                throw new ClassCastException("All elements of list must be of type org.bouncycastle.util.Store.");
            }
        }
        this.f36328a = new ArrayList(list);
    }

    @Override // java.security.cert.PKIXParameters
    public void setTargetCertConstraints(CertSelector certSelector) {
        super.setTargetCertConstraints(certSelector);
        this.f36329b = certSelector != null ? e.getInstance((X509CertSelector) certSelector) : null;
    }

    public void setTargetConstraints(p pVar) {
        this.f36329b = pVar != null ? (p) pVar.clone() : null;
    }

    public void setTrustedACIssuers(Set set) {
        if (set == null) {
            this.f36332e.clear();
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (!(it.next() instanceof TrustAnchor)) {
                throw new ClassCastException("All elements of set must be of type " + TrustAnchor.class.getName() + v8.a.JWT_DELIMITER);
            }
        }
        this.f36332e.clear();
        this.f36332e.addAll(set);
    }

    public void setUseDeltasEnabled(boolean z10) {
        this.f36337j = z10;
    }

    public void setValidityModel(int i10) {
        this.f36336i = i10;
    }
}
