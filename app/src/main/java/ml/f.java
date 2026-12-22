package ml;

import bl.n;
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
import ml.d;

/* JADX INFO: loaded from: classes7.dex */
public class f implements CertPathParameters {
    public static final int CHAIN_VALIDITY_MODEL = 1;
    public static final int PKIX_VALIDITY_MODEL = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PKIXParameters f33228a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f33229b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Date f33230c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f33231d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map f33232e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f33233f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Map f33234g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f33235h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f33236i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f33237j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Set f33238k;

    public List<ml.a> getCRLStores() {
        return this.f33233f;
    }

    public List getCertPathCheckers() {
        return this.f33228a.getCertPathCheckers();
    }

    public List<CertStore> getCertStores() {
        return this.f33228a.getCertStores();
    }

    public List<c> getCertificateStores() {
        return this.f33231d;
    }

    public Date getDate() {
        return new Date(this.f33230c.getTime());
    }

    public Set getInitialPolicies() {
        return this.f33228a.getInitialPolicies();
    }

    public Map<n, ml.a> getNamedCRLStoreMap() {
        return this.f33234g;
    }

    public Map<n, c> getNamedCertificateStoreMap() {
        return this.f33232e;
    }

    public String getSigProvider() {
        return this.f33228a.getSigProvider();
    }

    public d getTargetConstraints() {
        return this.f33229b;
    }

    public Set getTrustAnchors() {
        return this.f33238k;
    }

    public int getValidityModel() {
        return this.f33237j;
    }

    public boolean isAnyPolicyInhibited() {
        return this.f33228a.isAnyPolicyInhibited();
    }

    public boolean isExplicitPolicyRequired() {
        return this.f33228a.isExplicitPolicyRequired();
    }

    public boolean isPolicyMappingInhibited() {
        return this.f33228a.isPolicyMappingInhibited();
    }

    public boolean isRevocationEnabled() {
        return this.f33235h;
    }

    public boolean isUseDeltasEnabled() {
        return this.f33236i;
    }

    public f(b bVar) {
        this.f33228a = bVar.f33239a;
        this.f33230c = bVar.f33240b;
        this.f33231d = DesugarCollections.unmodifiableList(bVar.f33242d);
        this.f33232e = DesugarCollections.unmodifiableMap(new HashMap(bVar.f33243e));
        this.f33233f = DesugarCollections.unmodifiableList(bVar.f33244f);
        this.f33234g = DesugarCollections.unmodifiableMap(new HashMap(bVar.f33245g));
        this.f33229b = bVar.f33241c;
        this.f33235h = bVar.f33246h;
        this.f33236i = bVar.f33248j;
        this.f33237j = bVar.f33247i;
        this.f33238k = DesugarCollections.unmodifiableSet(bVar.f33249k);
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final PKIXParameters f33239a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Date f33240b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public d f33241c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public List f33242d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Map f33243e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public List f33244f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Map f33245g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f33246h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f33247i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f33248j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public Set f33249k;

        public b(PKIXParameters pKIXParameters) {
            this.f33242d = new ArrayList();
            this.f33243e = new HashMap();
            this.f33244f = new ArrayList();
            this.f33245g = new HashMap();
            this.f33247i = 0;
            this.f33248j = false;
            this.f33239a = (PKIXParameters) pKIXParameters.clone();
            CertSelector targetCertConstraints = pKIXParameters.getTargetCertConstraints();
            if (targetCertConstraints != null) {
                this.f33241c = new d.b(targetCertConstraints).build();
            }
            Date date = pKIXParameters.getDate();
            this.f33240b = date == null ? new Date() : date;
            this.f33246h = pKIXParameters.isRevocationEnabled();
            this.f33249k = pKIXParameters.getTrustAnchors();
        }

        public b addCRLStore(ml.a aVar) {
            this.f33244f.add(aVar);
            return this;
        }

        public b addCertificateStore(c cVar) {
            this.f33242d.add(cVar);
            return this;
        }

        public b addNamedCRLStore(n nVar, ml.a aVar) {
            this.f33245g.put(nVar, aVar);
            return this;
        }

        public b addNamedCertificateStore(n nVar, c cVar) {
            this.f33243e.put(nVar, cVar);
            return this;
        }

        public f build() {
            return new f(this);
        }

        public void setRevocationEnabled(boolean z10) {
            this.f33246h = z10;
        }

        public b setTargetConstraints(d dVar) {
            this.f33241c = dVar;
            return this;
        }

        public b setTrustAnchor(TrustAnchor trustAnchor) {
            this.f33249k = Collections.singleton(trustAnchor);
            return this;
        }

        public b setTrustAnchors(Set<TrustAnchor> set) {
            this.f33249k = set;
            return this;
        }

        public b setUseDeltasEnabled(boolean z10) {
            this.f33248j = z10;
            return this;
        }

        public b setValidityModel(int i10) {
            this.f33247i = i10;
            return this;
        }

        public b(f fVar) {
            this.f33242d = new ArrayList();
            this.f33243e = new HashMap();
            this.f33244f = new ArrayList();
            this.f33245g = new HashMap();
            this.f33247i = 0;
            this.f33248j = false;
            this.f33239a = fVar.f33228a;
            this.f33240b = fVar.f33230c;
            this.f33241c = fVar.f33229b;
            this.f33242d = new ArrayList(fVar.f33231d);
            this.f33243e = new HashMap(fVar.f33232e);
            this.f33244f = new ArrayList(fVar.f33233f);
            this.f33245g = new HashMap(fVar.f33234g);
            this.f33248j = fVar.f33236i;
            this.f33247i = fVar.f33237j;
            this.f33246h = fVar.isRevocationEnabled();
            this.f33249k = fVar.getTrustAnchors();
        }
    }

    @Override // java.security.cert.CertPathParameters
    public Object clone() {
        return this;
    }
}
