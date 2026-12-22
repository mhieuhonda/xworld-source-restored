package qe;

import java.net.URI;
import org.apache.http.ProtocolVersion;
import org.apache.http.message.BasicRequestLine;
import org.apache.http.v;

/* JADX INFO: loaded from: classes7.dex */
public abstract class n extends b implements q, d {
    private oe.a config;
    private URI uri;
    private ProtocolVersion version;

    @Override // qe.d
    public oe.a getConfig() {
        return this.config;
    }

    public abstract String getMethod();

    @Override // qe.b, org.apache.http.message.a, org.apache.http.n
    public ProtocolVersion getProtocolVersion() {
        ProtocolVersion protocolVersion = this.version;
        return protocolVersion != null ? protocolVersion : ff.f.getVersion(getParams());
    }

    @Override // qe.b, org.apache.http.o
    public v getRequestLine() {
        String method = getMethod();
        ProtocolVersion protocolVersion = getProtocolVersion();
        URI uri = getURI();
        String aSCIIString = uri != null ? uri.toASCIIString() : null;
        if (aSCIIString == null || aSCIIString.isEmpty()) {
            aSCIIString = "/";
        }
        return new BasicRequestLine(method, aSCIIString, protocolVersion);
    }

    @Override // qe.q
    public URI getURI() {
        return this.uri;
    }

    public void releaseConnection() {
        reset();
    }

    public void setConfig(oe.a aVar) {
        this.config = aVar;
    }

    public void setProtocolVersion(ProtocolVersion protocolVersion) {
        this.version = protocolVersion;
    }

    public void setURI(URI uri) {
        this.uri = uri;
    }

    public String toString() {
        return getMethod() + " " + getURI() + " " + getProtocolVersion();
    }

    public void started() {
    }
}
