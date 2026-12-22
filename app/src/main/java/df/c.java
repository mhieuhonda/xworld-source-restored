package df;

import java.io.IOException;
import java.util.Locale;
import org.apache.http.ProtocolVersion;
import org.apache.http.k;
import org.apache.http.q;
import org.apache.http.w;

/* JADX INFO: loaded from: classes7.dex */
public class c implements qe.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f24176a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f24177b;

    public c(q qVar, b bVar) {
        this.f24176a = qVar;
        this.f24177b = bVar;
        h.enchance(qVar, bVar);
    }

    @Override // qe.c, org.apache.http.q, org.apache.http.n
    public void addHeader(org.apache.http.d dVar) {
        this.f24176a.addHeader(dVar);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        b bVar = this.f24177b;
        if (bVar != null) {
            bVar.close();
        }
    }

    @Override // qe.c, org.apache.http.q, org.apache.http.n
    public boolean containsHeader(String str) {
        return this.f24176a.containsHeader(str);
    }

    @Override // qe.c, org.apache.http.q, org.apache.http.n
    public org.apache.http.d[] getAllHeaders() {
        return this.f24176a.getAllHeaders();
    }

    @Override // qe.c, org.apache.http.q
    public k getEntity() {
        return this.f24176a.getEntity();
    }

    @Override // qe.c, org.apache.http.q, org.apache.http.n
    public org.apache.http.d getFirstHeader(String str) {
        return this.f24176a.getFirstHeader(str);
    }

    @Override // qe.c, org.apache.http.q, org.apache.http.n
    public org.apache.http.d[] getHeaders(String str) {
        return this.f24176a.getHeaders(str);
    }

    @Override // qe.c, org.apache.http.q, org.apache.http.n
    public org.apache.http.d getLastHeader(String str) {
        return this.f24176a.getLastHeader(str);
    }

    @Override // qe.c, org.apache.http.q
    public Locale getLocale() {
        return this.f24176a.getLocale();
    }

    @Override // qe.c, org.apache.http.q, org.apache.http.n
    public ff.d getParams() {
        return this.f24176a.getParams();
    }

    @Override // qe.c, org.apache.http.q, org.apache.http.n
    public ProtocolVersion getProtocolVersion() {
        return this.f24176a.getProtocolVersion();
    }

    @Override // qe.c, org.apache.http.q
    public w getStatusLine() {
        return this.f24176a.getStatusLine();
    }

    @Override // qe.c, org.apache.http.q, org.apache.http.n
    public org.apache.http.g headerIterator() {
        return this.f24176a.headerIterator();
    }

    @Override // qe.c, org.apache.http.q, org.apache.http.n
    public void removeHeader(org.apache.http.d dVar) {
        this.f24176a.removeHeader(dVar);
    }

    @Override // qe.c, org.apache.http.q, org.apache.http.n
    public void removeHeaders(String str) {
        this.f24176a.removeHeaders(str);
    }

    @Override // qe.c, org.apache.http.q
    public void setEntity(k kVar) {
        this.f24176a.setEntity(kVar);
    }

    @Override // qe.c, org.apache.http.q, org.apache.http.n
    public void setHeader(org.apache.http.d dVar) {
        this.f24176a.setHeader(dVar);
    }

    @Override // qe.c, org.apache.http.q, org.apache.http.n
    public void setHeaders(org.apache.http.d[] dVarArr) {
        this.f24176a.setHeaders(dVarArr);
    }

    @Override // qe.c, org.apache.http.q
    public void setLocale(Locale locale) {
        this.f24176a.setLocale(locale);
    }

    @Override // qe.c, org.apache.http.q, org.apache.http.n
    public void setParams(ff.d dVar) {
        this.f24176a.setParams(dVar);
    }

    @Override // qe.c, org.apache.http.q
    public void setReasonPhrase(String str) throws IllegalStateException {
        this.f24176a.setReasonPhrase(str);
    }

    @Override // qe.c, org.apache.http.q
    public void setStatusCode(int i10) throws IllegalStateException {
        this.f24176a.setStatusCode(i10);
    }

    @Override // qe.c, org.apache.http.q
    public void setStatusLine(w wVar) {
        this.f24176a.setStatusLine(wVar);
    }

    public String toString() {
        return "HttpResponseProxy{" + this.f24176a + kotlinx.serialization.json.internal.b.END_OBJ;
    }

    @Override // qe.c, org.apache.http.q, org.apache.http.n
    public void addHeader(String str, String str2) {
        this.f24176a.addHeader(str, str2);
    }

    @Override // qe.c, org.apache.http.q, org.apache.http.n
    public org.apache.http.g headerIterator(String str) {
        return this.f24176a.headerIterator(str);
    }

    @Override // qe.c, org.apache.http.q, org.apache.http.n
    public void setHeader(String str, String str2) {
        this.f24176a.setHeader(str, str2);
    }

    @Override // qe.c, org.apache.http.q
    public void setStatusLine(ProtocolVersion protocolVersion, int i10) {
        this.f24176a.setStatusLine(protocolVersion, i10);
    }

    @Override // qe.c, org.apache.http.q
    public void setStatusLine(ProtocolVersion protocolVersion, int i10, String str) {
        this.f24176a.setStatusLine(protocolVersion, i10, str);
    }
}
