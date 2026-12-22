package vg;

import j$.util.DesugarCollections;
import java.security.cert.CertPathParameters;
import java.security.cert.CertSelector;
import java.security.cert.CertStore;
import java.security.cert.PKIXParameters;
import java.security.cert.TrustAnchor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import vg.f;
import wf.p;

/* JADX INFO: loaded from: classes7.dex */
public class h implements CertPathParameters {
    public static final int CHAIN_VALIDITY_MODEL = 1;
    public static final int PKIX_VALIDITY_MODEL = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PKIXParameters f47176a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f47177b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Date f47178c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Date f47179d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f47180e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Map f47181f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f47182g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Map f47183h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f47184i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f47185j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f47186k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Set f47187l;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final PKIXParameters f47188a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Date f47189b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Date f47190c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public f f47191d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public List f47192e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Map f47193f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public List f47194g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public Map f47195h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f47196i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f47197j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f47198k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public Set f47199l;

        public b(PKIXParameters pKIXParameters) {
            this.f47192e = new ArrayList();
            this.f47193f = new HashMap();
            this.f47194g = new ArrayList();
            this.f47195h = new HashMap();
            this.f47197j = 0;
            this.f47198k = false;
            this.f47188a = (PKIXParameters) pKIXParameters.clone();
            CertSelector targetCertConstraints = pKIXParameters.getTargetCertConstraints();
            if (targetCertConstraints != null) {
                this.f47191d = new f.b(targetCertConstraints).build();
            }
            Date date = pKIXParameters.getDate();
            this.f47189b = date;
            this.f47190c = date == null ? new Date() : date;
            this.f47196i = pKIXParameters.isRevocationEnabled();
            this.f47199l = pKIXParameters.getTrustAnchors();
        }

        public b addCRLStore(vg.a aVar) {
            this.f47194g.add(aVar);
            return this;
        }

        public b addCertificateStore(e eVar) {
            this.f47192e.add(eVar);
            return this;
        }

        public b addNamedCRLStore(p pVar, vg.a aVar) {
            this.f47195h.put(pVar, aVar);
            return this;
        }

        public b addNamedCertificateStore(p pVar, e eVar) {
            this.f47193f.put(pVar, eVar);
            return this;
        }

        public h build() {
            return new h(this);
        }

        public void setRevocationEnabled(boolean z10) {
            this.f47196i = z10;
        }

        public b setTargetConstraints(f fVar) {
            this.f47191d = fVar;
            return this;
        }

        public b setTrustAnchor(TrustAnchor trustAnchor) {
            this.f47199l = Collections.singleton(trustAnchor);
            return this;
        }

        public b setTrustAnchors(Set<TrustAnchor> set) {
            this.f47199l = set;
            return this;
        }

        public b setUseDeltasEnabled(boolean z10) {
            this.f47198k = z10;
            return this;
        }

        public b setValidityModel(int i10) {
            this.f47197j = i10;
            return this;
        }

        public b(h hVar) {
            this.f47192e = new ArrayList();
            this.f47193f = new HashMap();
            this.f47194g = new ArrayList();
            this.f47195h = new HashMap();
            this.f47197j = 0;
            this.f47198k = false;
            this.f47188a = hVar.f47176a;
            this.f47189b = hVar.f47178c;
            this.f47190c = hVar.f47179d;
            this.f47191d = hVar.f47177b;
            this.f47192e = new ArrayList(hVar.f47180e);
            this.f47193f = new HashMap(hVar.f47181f);
            this.f47194g = new ArrayList(hVar.f47182g);
            this.f47195h = new HashMap(hVar.f47183h);
            this.f47198k = hVar.f47185j;
            this.f47197j = hVar.f47186k;
            this.f47196i = hVar.isRevocationEnabled();
            this.f47199l = hVar.getTrustAnchors();
        }
    }

    public h(b bVar) {
        this.f47176a = bVar.f47188a;
        this.f47178c = bVar.f47189b;
        this.f47179d = bVar.f47190c;
        this.f47180e = DesugarCollections.unmodifiableList(bVar.f47192e);
        this.f47181f = DesugarCollections.unmodifiableMap(new HashMap(bVar.f47193f));
        this.f47182g = DesugarCollections.unmodifiableList(bVar.f47194g);
        this.f47183h = DesugarCollections.unmodifiableMap(new HashMap(bVar.f47195h));
        this.f47177b = bVar.f47191d;
        this.f47184i = bVar.f47196i;
        this.f47185j = bVar.f47198k;
        this.f47186k = bVar.f47197j;
        this.f47187l = DesugarCollections.unmodifiableSet(bVar.f47199l);
    }

    public List<vg.a> getCRLStores() {
        return this.f47182g;
    }

    public List getCertPathCheckers() {
        return this.f47176a.getCertPathCheckers();
    }

    public List<CertStore> getCertStores() {
        return this.f47176a.getCertStores();
    }

    public List<e> getCertificateStores() {
        return this.f47180e;
    }

    public Date getDate() {
        return new Date(this.f47179d.getTime());
    }

    public Set getInitialPolicies() {
        return this.f47176a.getInitialPolicies();
    }

    public Map<p, vg.a> getNamedCRLStoreMap() {
        return this.f47183h;
    }

    public Map<p, e> getNamedCertificateStoreMap() {
        return this.f47181f;
    }

    public boolean getPolicyQualifiersRejected() {
        return this.f47176a.getPolicyQualifiersRejected();
    }

    public String getSigProvider() {
        return this.f47176a.getSigProvider();
    }

    public f getTargetConstraints() {
        return this.f47177b;
    }

    public Set getTrustAnchors() {
        return this.f47187l;
    }

    public Date getValidityDate() {
        if (this.f47178c == null) {
            return null;
        }
        return new Date(this.f47178c.getTime());
    }

    public int getValidityModel() {
        return this.f47186k;
    }

    public boolean isAnyPolicyInhibited() {
        return this.f47176a.isAnyPolicyInhibited();
    }

    public boolean isExplicitPolicyRequired() {
        return this.f47176a.isExplicitPolicyRequired();
    }

    public boolean isPolicyMappingInhibited() {
        return this.f47176a.isPolicyMappingInhibited();
    }

    public boolean isRevocationEnabled() {
        return this.f47184i;
    }

    public boolean isUseDeltasEnabled() {
        return this.f47185j;
    }

    @Override // java.security.cert.CertPathParameters
    public Object clone() {
        return this;
    }
}
