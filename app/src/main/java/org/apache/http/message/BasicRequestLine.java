package org.apache.http.message;

import java.io.Serializable;
import org.apache.http.ProtocolVersion;
import org.apache.http.util.CharArrayBuffer;
import org.apache.http.v;

/* JADX INFO: loaded from: classes7.dex */
public class BasicRequestLine implements v, Cloneable, Serializable {
    private static final long serialVersionUID = 2810581718468737193L;
    private final String method;
    private final ProtocolVersion protoversion;
    private final String uri;

    public BasicRequestLine(String str, String str2, ProtocolVersion protocolVersion) {
        this.method = (String) jf.a.notNull(str, "Method");
        this.uri = (String) jf.a.notNull(str2, "URI");
        this.protoversion = (ProtocolVersion) jf.a.notNull(protocolVersion, "Version");
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    @Override // org.apache.http.v
    public String getMethod() {
        return this.method;
    }

    @Override // org.apache.http.v
    public ProtocolVersion getProtocolVersion() {
        return this.protoversion;
    }

    @Override // org.apache.http.v
    public String getUri() {
        return this.uri;
    }

    public String toString() {
        return i.INSTANCE.formatRequestLine((CharArrayBuffer) null, this).toString();
    }
}
