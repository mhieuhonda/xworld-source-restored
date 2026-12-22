package org.apache.http.protocol;

import org.apache.http.HttpHost;

/* JADX INFO: loaded from: classes7.dex */
public class g implements f {
    public static final String HTTP_CONNECTION = "http.connection";
    public static final String HTTP_REQUEST = "http.request";
    public static final String HTTP_REQ_SENT = "http.request_sent";
    public static final String HTTP_RESPONSE = "http.response";
    public static final String HTTP_TARGET_HOST = "http.target_host";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f34948a;

    public g(f fVar) {
        this.f34948a = fVar;
    }

    public static g adapt(f fVar) {
        jf.a.notNull(fVar, "HTTP context");
        return fVar instanceof g ? (g) fVar : new g(fVar);
    }

    public static g create() {
        return new g(new a());
    }

    @Override // org.apache.http.protocol.f
    public Object getAttribute(String str) {
        return this.f34948a.getAttribute(str);
    }

    public <T extends org.apache.http.i> T getConnection(Class<T> cls) {
        return (T) getAttribute(HTTP_CONNECTION, cls);
    }

    public org.apache.http.o getRequest() {
        return (org.apache.http.o) getAttribute(HTTP_REQUEST, org.apache.http.o.class);
    }

    public org.apache.http.q getResponse() {
        return (org.apache.http.q) getAttribute(HTTP_RESPONSE, org.apache.http.q.class);
    }

    public HttpHost getTargetHost() {
        return (HttpHost) getAttribute(HTTP_TARGET_HOST, HttpHost.class);
    }

    public boolean isRequestSent() {
        Boolean bool = (Boolean) getAttribute(HTTP_REQ_SENT, Boolean.class);
        return bool != null && bool.booleanValue();
    }

    @Override // org.apache.http.protocol.f
    public Object removeAttribute(String str) {
        return this.f34948a.removeAttribute(str);
    }

    @Override // org.apache.http.protocol.f
    public void setAttribute(String str, Object obj) {
        this.f34948a.setAttribute(str, obj);
    }

    public void setTargetHost(HttpHost httpHost) {
        setAttribute(HTTP_TARGET_HOST, httpHost);
    }

    public <T> T getAttribute(String str, Class<T> cls) {
        jf.a.notNull(cls, "Attribute class");
        Object attribute = getAttribute(str);
        if (attribute == null) {
            return null;
        }
        return cls.cast(attribute);
    }

    public org.apache.http.i getConnection() {
        return (org.apache.http.i) getAttribute(HTTP_CONNECTION, org.apache.http.i.class);
    }

    public g() {
        this.f34948a = new a();
    }
}
