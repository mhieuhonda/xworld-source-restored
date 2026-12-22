package vg;

import java.security.PublicKey;
import java.security.cert.CertPath;
import java.security.cert.X509Certificate;
import java.util.Date;

/* JADX INFO: loaded from: classes7.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f47161a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Date f47162b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CertPath f47163c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f47164d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final X509Certificate f47165e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final PublicKey f47166f;

    public d(h hVar, Date date, CertPath certPath, int i10, X509Certificate x509Certificate, PublicKey publicKey) {
        this.f47161a = hVar;
        this.f47162b = date;
        this.f47163c = certPath;
        this.f47164d = i10;
        this.f47165e = x509Certificate;
        this.f47166f = publicKey;
    }

    public CertPath getCertPath() {
        return this.f47163c;
    }

    public int getIndex() {
        return this.f47164d;
    }

    public h getParamsPKIX() {
        return this.f47161a;
    }

    public X509Certificate getSigningCert() {
        return this.f47165e;
    }

    public Date getValidDate() {
        return new Date(this.f47162b.getTime());
    }

    public PublicKey getWorkingPublicKey() {
        return this.f47166f;
    }
}
