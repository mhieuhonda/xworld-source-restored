package org.apache.http.message;

import org.apache.http.HttpVersion;
import org.apache.http.ProtocolVersion;
import org.apache.http.v;

/* JADX INFO: loaded from: classes7.dex */
public class g extends a implements org.apache.http.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f34929a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f34930b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public v f34931c;

    public g(String str, String str2) {
        this.f34929a = (String) jf.a.notNull(str, "Method name");
        this.f34930b = (String) jf.a.notNull(str2, "Request URI");
        this.f34931c = null;
    }

    @Override // org.apache.http.message.a, org.apache.http.n
    public ProtocolVersion getProtocolVersion() {
        return getRequestLine().getProtocolVersion();
    }

    @Override // org.apache.http.o
    public v getRequestLine() {
        if (this.f34931c == null) {
            this.f34931c = new BasicRequestLine(this.f34929a, this.f34930b, HttpVersion.HTTP_1_1);
        }
        return this.f34931c;
    }

    public String toString() {
        return this.f34929a + r.SP + this.f34930b + r.SP + this.headergroup;
    }

    public g(String str, String str2, ProtocolVersion protocolVersion) {
        this(new BasicRequestLine(str, str2, protocolVersion));
    }

    public g(v vVar) {
        this.f34931c = (v) jf.a.notNull(vVar, "Request line");
        this.f34929a = vVar.getMethod();
        this.f34930b = vVar.getUri();
    }
}
