package qe;

import java.net.URI;
import org.apache.http.HttpHost;
import org.apache.http.ProtocolVersion;
import org.apache.http.message.BasicRequestLine;
import org.apache.http.v;

/* JADX INFO: loaded from: classes7.dex */
public class o extends org.apache.http.message.a implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final org.apache.http.o f43470a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HttpHost f43471b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f43472c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public v f43473d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ProtocolVersion f43474e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public URI f43475f;

    public static class b extends o implements org.apache.http.l {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public org.apache.http.k f43476g;

        public b(org.apache.http.l lVar, HttpHost httpHost) {
            super(lVar, httpHost);
            this.f43476g = lVar.getEntity();
        }

        @Override // org.apache.http.l
        public boolean expectContinue() {
            org.apache.http.d firstHeader = getFirstHeader("Expect");
            return firstHeader != null && org.apache.http.protocol.e.EXPECT_CONTINUE.equalsIgnoreCase(firstHeader.getValue());
        }

        @Override // org.apache.http.l
        public org.apache.http.k getEntity() {
            return this.f43476g;
        }

        @Override // org.apache.http.l
        public void setEntity(org.apache.http.k kVar) {
            this.f43476g = kVar;
        }
    }

    public static o wrap(org.apache.http.o oVar) {
        return wrap(oVar, null);
    }

    @Override // qe.q
    public void abort() throws UnsupportedOperationException {
        throw new UnsupportedOperationException();
    }

    @Override // qe.q
    public String getMethod() {
        return this.f43472c;
    }

    public org.apache.http.o getOriginal() {
        return this.f43470a;
    }

    @Override // org.apache.http.message.a, org.apache.http.n
    @Deprecated
    public ff.d getParams() {
        if (this.params == null) {
            this.params = this.f43470a.getParams().copy();
        }
        return this.params;
    }

    @Override // org.apache.http.message.a, org.apache.http.n
    public ProtocolVersion getProtocolVersion() {
        ProtocolVersion protocolVersion = this.f43474e;
        return protocolVersion != null ? protocolVersion : this.f43470a.getProtocolVersion();
    }

    @Override // qe.q, org.apache.http.o
    public v getRequestLine() {
        if (this.f43473d == null) {
            URI uri = this.f43475f;
            String aSCIIString = uri != null ? uri.toASCIIString() : this.f43470a.getRequestLine().getUri();
            if (aSCIIString == null || aSCIIString.isEmpty()) {
                aSCIIString = "/";
            }
            this.f43473d = new BasicRequestLine(this.f43472c, aSCIIString, getProtocolVersion());
        }
        return this.f43473d;
    }

    public HttpHost getTarget() {
        return this.f43471b;
    }

    @Override // qe.q
    public URI getURI() {
        return this.f43475f;
    }

    @Override // qe.q
    public boolean isAborted() {
        return false;
    }

    public void setProtocolVersion(ProtocolVersion protocolVersion) {
        this.f43474e = protocolVersion;
        this.f43473d = null;
    }

    public void setURI(URI uri) {
        this.f43475f = uri;
        this.f43473d = null;
    }

    public String toString() {
        return getRequestLine() + " " + this.headergroup;
    }

    public o(org.apache.http.o oVar, HttpHost httpHost) {
        org.apache.http.o oVar2 = (org.apache.http.o) jf.a.notNull(oVar, "HTTP request");
        this.f43470a = oVar2;
        this.f43471b = httpHost;
        this.f43474e = oVar2.getRequestLine().getProtocolVersion();
        this.f43472c = oVar2.getRequestLine().getMethod();
        if (oVar instanceof q) {
            this.f43475f = ((q) oVar).getURI();
        } else {
            this.f43475f = null;
        }
        setHeaders(oVar.getAllHeaders());
    }

    public static o wrap(org.apache.http.o oVar, HttpHost httpHost) {
        jf.a.notNull(oVar, "HTTP request");
        return oVar instanceof org.apache.http.l ? new b((org.apache.http.l) oVar, httpHost) : new o(oVar, httpHost);
    }
}
