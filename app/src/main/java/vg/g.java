package vg;

import j$.util.DesugarCollections;
import java.security.InvalidParameterException;
import java.security.cert.CertPathParameters;
import java.security.cert.PKIXBuilderParameters;
import java.security.cert.X509Certificate;
import java.util.HashSet;
import java.util.Set;
import vg.h;

/* JADX INFO: loaded from: classes7.dex */
public class g implements CertPathParameters {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f47170a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set f47171b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f47172c;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final h f47173a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f47174b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Set f47175c;

        public b(PKIXBuilderParameters pKIXBuilderParameters) {
            this.f47174b = 5;
            this.f47175c = new HashSet();
            this.f47173a = new h.b(pKIXBuilderParameters).build();
            this.f47174b = pKIXBuilderParameters.getMaxPathLength();
        }

        public b addExcludedCerts(Set<X509Certificate> set) {
            this.f47175c.addAll(set);
            return this;
        }

        public g build() {
            return new g(this);
        }

        public b setMaxPathLength(int i10) {
            if (i10 < -1) {
                throw new InvalidParameterException("The maximum path length parameter can not be less than -1.");
            }
            this.f47174b = i10;
            return this;
        }

        public b(h hVar) {
            this.f47174b = 5;
            this.f47175c = new HashSet();
            this.f47173a = hVar;
        }
    }

    public g(b bVar) {
        this.f47170a = bVar.f47173a;
        this.f47171b = DesugarCollections.unmodifiableSet(bVar.f47175c);
        this.f47172c = bVar.f47174b;
    }

    public h getBaseParameters() {
        return this.f47170a;
    }

    public Set getExcludedCerts() {
        return this.f47171b;
    }

    public int getMaxPathLength() {
        return this.f47172c;
    }

    @Override // java.security.cert.CertPathParameters
    public Object clone() {
        return this;
    }
}
