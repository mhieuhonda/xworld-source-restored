package org.apache.http.message;

import java.util.Locale;
import org.apache.http.HttpVersion;
import org.apache.http.ProtocolVersion;
import org.apache.http.u;
import org.apache.http.w;

/* JADX INFO: loaded from: classes7.dex */
public class h extends a implements org.apache.http.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public w f34932a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ProtocolVersion f34933b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f34934c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f34935d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public org.apache.http.k f34936e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final u f34937f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Locale f34938g;

    public h(w wVar, u uVar, Locale locale) {
        this.f34932a = (w) jf.a.notNull(wVar, "Status line");
        this.f34933b = wVar.getProtocolVersion();
        this.f34934c = wVar.getStatusCode();
        this.f34935d = wVar.getReasonPhrase();
        this.f34937f = uVar;
        this.f34938g = locale;
    }

    @Override // org.apache.http.q
    public org.apache.http.k getEntity() {
        return this.f34936e;
    }

    @Override // org.apache.http.q
    public Locale getLocale() {
        return this.f34938g;
    }

    @Override // org.apache.http.message.a, org.apache.http.n
    public ProtocolVersion getProtocolVersion() {
        return this.f34933b;
    }

    public String getReason(int i10) {
        u uVar = this.f34937f;
        if (uVar == null) {
            return null;
        }
        Locale locale = this.f34938g;
        if (locale == null) {
            locale = Locale.getDefault();
        }
        return uVar.getReason(i10, locale);
    }

    @Override // org.apache.http.q
    public w getStatusLine() {
        if (this.f34932a == null) {
            ProtocolVersion protocolVersion = this.f34933b;
            if (protocolVersion == null) {
                protocolVersion = HttpVersion.HTTP_1_1;
            }
            int i10 = this.f34934c;
            String reason = this.f34935d;
            if (reason == null) {
                reason = getReason(i10);
            }
            this.f34932a = new BasicStatusLine(protocolVersion, i10, reason);
        }
        return this.f34932a;
    }

    @Override // org.apache.http.q
    public void setEntity(org.apache.http.k kVar) {
        this.f34936e = kVar;
    }

    @Override // org.apache.http.q
    public void setLocale(Locale locale) {
        this.f34938g = (Locale) jf.a.notNull(locale, "Locale");
        this.f34932a = null;
    }

    @Override // org.apache.http.q
    public void setReasonPhrase(String str) {
        this.f34932a = null;
        if (jf.h.isBlank(str)) {
            str = null;
        }
        this.f34935d = str;
    }

    @Override // org.apache.http.q
    public void setStatusCode(int i10) {
        jf.a.notNegative(i10, "Status code");
        this.f34932a = null;
        this.f34934c = i10;
        this.f34935d = null;
    }

    @Override // org.apache.http.q
    public void setStatusLine(w wVar) {
        this.f34932a = (w) jf.a.notNull(wVar, "Status line");
        this.f34933b = wVar.getProtocolVersion();
        this.f34934c = wVar.getStatusCode();
        this.f34935d = wVar.getReasonPhrase();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getStatusLine());
        sb2.append(r.SP);
        sb2.append(this.headergroup);
        if (this.f34936e != null) {
            sb2.append(r.SP);
            sb2.append(this.f34936e);
        }
        return sb2.toString();
    }

    @Override // org.apache.http.q
    public void setStatusLine(ProtocolVersion protocolVersion, int i10) {
        jf.a.notNegative(i10, "Status code");
        this.f34932a = null;
        this.f34933b = protocolVersion;
        this.f34934c = i10;
        this.f34935d = null;
    }

    public h(w wVar) {
        this.f34932a = (w) jf.a.notNull(wVar, "Status line");
        this.f34933b = wVar.getProtocolVersion();
        this.f34934c = wVar.getStatusCode();
        this.f34935d = wVar.getReasonPhrase();
        this.f34937f = null;
        this.f34938g = null;
    }

    @Override // org.apache.http.q
    public void setStatusLine(ProtocolVersion protocolVersion, int i10, String str) {
        jf.a.notNegative(i10, "Status code");
        this.f34932a = null;
        this.f34933b = protocolVersion;
        this.f34934c = i10;
        this.f34935d = str;
    }

    public h(ProtocolVersion protocolVersion, int i10, String str) {
        jf.a.notNegative(i10, "Status code");
        this.f34932a = null;
        this.f34933b = protocolVersion;
        this.f34934c = i10;
        this.f34935d = str;
        this.f34937f = null;
        this.f34938g = null;
    }
}
