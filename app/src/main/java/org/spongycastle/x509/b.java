package org.spongycastle.x509;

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
import org.spongycastle.util.k;
import org.spongycastle.util.l;

/* JADX INFO: loaded from: classes7.dex */
public class b extends PKIXParameters {
    public static final int CHAIN_VALIDITY_MODEL = 1;
    public static final int PKIX_VALIDITY_MODEL = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List f37234a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public k f37235b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f37236c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List f37237d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Set f37238e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Set f37239f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Set f37240g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Set f37241h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f37242i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f37243j;

    public b(Set set) throws InvalidAlgorithmParameterException {
        super((Set<TrustAnchor>) set);
        this.f37242i = 0;
        this.f37243j = false;
        this.f37234a = new ArrayList();
        this.f37237d = new ArrayList();
        this.f37238e = new HashSet();
        this.f37239f = new HashSet();
        this.f37240g = new HashSet();
        this.f37241h = new HashSet();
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

    public void addAddionalStore(l lVar) {
        addAdditionalStore(lVar);
    }

    public void addAdditionalStore(l lVar) {
        if (lVar != null) {
            this.f37237d.add(lVar);
        }
    }

    public void addStore(l lVar) {
        if (lVar != null) {
            this.f37234a.add(lVar);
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
        return DesugarCollections.unmodifiableList(this.f37237d);
    }

    public Set getAttrCertCheckers() {
        return DesugarCollections.unmodifiableSet(this.f37241h);
    }

    public Set getNecessaryACAttributes() {
        return DesugarCollections.unmodifiableSet(this.f37239f);
    }

    public Set getProhibitedACAttributes() {
        return DesugarCollections.unmodifiableSet(this.f37240g);
    }

    public List getStores() {
        return DesugarCollections.unmodifiableList(new ArrayList(this.f37234a));
    }

    public k getTargetConstraints() {
        k kVar = this.f37235b;
        if (kVar != null) {
            return (k) kVar.clone();
        }
        return null;
    }

    public Set getTrustedACIssuers() {
        return DesugarCollections.unmodifiableSet(this.f37238e);
    }

    public int getValidityModel() {
        return this.f37242i;
    }

    public boolean isAdditionalLocationsEnabled() {
        return this.f37236c;
    }

    public boolean isUseDeltasEnabled() {
        return this.f37243j;
    }

    public void setAdditionalLocationsEnabled(boolean z10) {
        this.f37236c = z10;
    }

    public void setAttrCertCheckers(Set set) {
        if (set == null) {
            this.f37241h.clear();
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (!(it.next() instanceof c)) {
                throw new ClassCastException("All elements of set must be of type " + c.class.getName() + v8.a.JWT_DELIMITER);
            }
        }
        this.f37241h.clear();
        this.f37241h.addAll(set);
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
            this.f37239f.clear();
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (!(it.next() instanceof String)) {
                throw new ClassCastException("All elements of set must be of type String.");
            }
        }
        this.f37239f.clear();
        this.f37239f.addAll(set);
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
                this.f37242i = bVar.f37242i;
                this.f37243j = bVar.f37243j;
                this.f37236c = bVar.f37236c;
                k kVar = bVar.f37235b;
                this.f37235b = kVar == null ? null : (k) kVar.clone();
                this.f37234a = new ArrayList(bVar.f37234a);
                this.f37237d = new ArrayList(bVar.f37237d);
                this.f37238e = new HashSet(bVar.f37238e);
                this.f37240g = new HashSet(bVar.f37240g);
                this.f37239f = new HashSet(bVar.f37239f);
                this.f37241h = new HashSet(bVar.f37241h);
            }
        } catch (Exception e10) {
            throw new RuntimeException(e10.getMessage());
        }
    }

    public void setProhibitedACAttributes(Set set) {
        if (set == null) {
            this.f37240g.clear();
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (!(it.next() instanceof String)) {
                throw new ClassCastException("All elements of set must be of type String.");
            }
        }
        this.f37240g.clear();
        this.f37240g.addAll(set);
    }

    public void setStores(List list) {
        if (list == null) {
            this.f37234a = new ArrayList();
            return;
        }
        Iterator it = list.iterator();
        if (it.hasNext()) {
            it.next();
            throw new ClassCastException("All elements of list must be of type org.spongycastle.util.Store.");
        }
        this.f37234a = new ArrayList(list);
    }

    @Override // java.security.cert.PKIXParameters
    public void setTargetCertConstraints(CertSelector certSelector) {
        super.setTargetCertConstraints(certSelector);
        if (certSelector != null) {
            this.f37235b = e.getInstance((X509CertSelector) certSelector);
        } else {
            this.f37235b = null;
        }
    }

    public void setTargetConstraints(k kVar) {
        if (kVar != null) {
            this.f37235b = (k) kVar.clone();
        } else {
            this.f37235b = null;
        }
    }

    public void setTrustedACIssuers(Set set) {
        if (set == null) {
            this.f37238e.clear();
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (!(it.next() instanceof TrustAnchor)) {
                throw new ClassCastException("All elements of set must be of type " + TrustAnchor.class.getName() + v8.a.JWT_DELIMITER);
            }
        }
        this.f37238e.clear();
        this.f37238e.addAll(set);
    }

    public void setUseDeltasEnabled(boolean z10) {
        this.f37243j = z10;
    }

    public void setValidityModel(int i10) {
        this.f37242i = i10;
    }
}
