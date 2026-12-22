package org.apache.http.message;

import java.io.Serializable;
import org.apache.http.ProtocolVersion;
import org.apache.http.util.CharArrayBuffer;
import org.apache.http.w;

/* JADX INFO: loaded from: classes7.dex */
public class BasicStatusLine implements w, Cloneable, Serializable {
    private static final long serialVersionUID = -2443303766890459269L;
    private final ProtocolVersion protoVersion;
    private final String reasonPhrase;
    private final int statusCode;

    public BasicStatusLine(ProtocolVersion protocolVersion, int i10, String str) {
        this.protoVersion = (ProtocolVersion) jf.a.notNull(protocolVersion, "Version");
        this.statusCode = jf.a.notNegative(i10, "Status code");
        this.reasonPhrase = str;
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    @Override // org.apache.http.w
    public ProtocolVersion getProtocolVersion() {
        return this.protoVersion;
    }

    @Override // org.apache.http.w
    public String getReasonPhrase() {
        return this.reasonPhrase;
    }

    @Override // org.apache.http.w
    public int getStatusCode() {
        return this.statusCode;
    }

    public String toString() {
        return i.INSTANCE.formatStatusLine((CharArrayBuffer) null, this).toString();
    }
}
