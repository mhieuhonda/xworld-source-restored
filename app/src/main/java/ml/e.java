package ml;

import j$.util.DesugarCollections;
import java.security.InvalidParameterException;
import java.security.cert.CertPathParameters;
import java.security.cert.PKIXBuilderParameters;
import java.security.cert.X509Certificate;
import java.util.HashSet;
import java.util.Set;
import ml.f;

/* JADX INFO: loaded from: classes7.dex */
public class e implements CertPathParameters {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f33222a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set f33223b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f33224c;

    public f getBaseParameters() {
        return this.f33222a;
    }

    public Set getExcludedCerts() {
        return this.f33223b;
    }

    public int getMaxPathLength() {
        return this.f33224c;
    }

    public e(b bVar) {
        this.f33222a = bVar.f33225a;
        this.f33223b = DesugarCollections.unmodifiableSet(bVar.f33227c);
        this.f33224c = bVar.f33226b;
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final f f33225a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f33226b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Set f33227c;

        public b(PKIXBuilderParameters pKIXBuilderParameters) {
            this.f33226b = 5;
            this.f33227c = new HashSet();
            this.f33225a = new f.b(pKIXBuilderParameters).build();
            this.f33226b = pKIXBuilderParameters.getMaxPathLength();
        }

        public b addExcludedCerts(Set<X509Certificate> set) {
            this.f33227c.addAll(set);
            return this;
        }

        public e build() {
            return new e(this);
        }

        public b setMaxPathLength(int i10) {
            if (i10 < -1) {
                throw new InvalidParameterException("The maximum path length parameter can not be less than -1.");
            }
            this.f33226b = i10;
            return this;
        }

        public b(f fVar) {
            this.f33226b = 5;
            this.f33227c = new HashSet();
            this.f33225a = fVar;
        }
    }

    @Override // java.security.cert.CertPathParameters
    public Object clone() {
        return this;
    }
}
