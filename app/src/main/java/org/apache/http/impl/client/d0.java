package org.apache.http.impl.client;

import java.net.URI;
import java.net.URISyntaxException;
import org.apache.http.ProtocolException;
import org.apache.http.ProtocolVersion;
import org.apache.http.message.BasicRequestLine;

/* JADX INFO: loaded from: classes7.dex */
public class d0 extends org.apache.http.message.a implements qe.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final org.apache.http.o f34574a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public URI f34575b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f34576c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ProtocolVersion f34577d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f34578e;

    public d0(org.apache.http.o oVar) throws ProtocolException {
        jf.a.notNull(oVar, "HTTP request");
        this.f34574a = oVar;
        setParams(oVar.getParams());
        setHeaders(oVar.getAllHeaders());
        if (oVar instanceof qe.q) {
            qe.q qVar = (qe.q) oVar;
            this.f34575b = qVar.getURI();
            this.f34576c = qVar.getMethod();
            this.f34577d = null;
        } else {
            org.apache.http.v requestLine = oVar.getRequestLine();
            try {
                this.f34575b = new URI(requestLine.getUri());
                this.f34576c = requestLine.getMethod();
                this.f34577d = oVar.getProtocolVersion();
            } catch (URISyntaxException e10) {
                throw new ProtocolException("Invalid request URI: " + requestLine.getUri(), e10);
            }
        }
        this.f34578e = 0;
    }

    @Override // qe.q
    public void abort() throws UnsupportedOperationException {
        throw new UnsupportedOperationException();
    }

    public int getExecCount() {
        return this.f34578e;
    }

    @Override // qe.q
    public String getMethod() {
        return this.f34576c;
    }

    public org.apache.http.o getOriginal() {
        return this.f34574a;
    }

    @Override // org.apache.http.message.a, org.apache.http.n
    public ProtocolVersion getProtocolVersion() {
        if (this.f34577d == null) {
            this.f34577d = ff.f.getVersion(getParams());
        }
        return this.f34577d;
    }

    @Override // qe.q, org.apache.http.o
    public org.apache.http.v getRequestLine() {
        ProtocolVersion protocolVersion = getProtocolVersion();
        URI uri = this.f34575b;
        String aSCIIString = uri != null ? uri.toASCIIString() : null;
        if (aSCIIString == null || aSCIIString.isEmpty()) {
            aSCIIString = "/";
        }
        return new BasicRequestLine(getMethod(), aSCIIString, protocolVersion);
    }

    @Override // qe.q
    public URI getURI() {
        return this.f34575b;
    }

    public void incrementExecCount() {
        this.f34578e++;
    }

    @Override // qe.q
    public boolean isAborted() {
        return false;
    }

    public boolean isRepeatable() {
        return true;
    }

    public void resetHeaders() {
        this.headergroup.clear();
        setHeaders(this.f34574a.getAllHeaders());
    }

    public void setMethod(String str) {
        jf.a.notNull(str, "Method name");
        this.f34576c = str;
    }

    public void setProtocolVersion(ProtocolVersion protocolVersion) {
        this.f34577d = protocolVersion;
    }

    public void setURI(URI uri) {
        this.f34575b = uri;
    }
}
