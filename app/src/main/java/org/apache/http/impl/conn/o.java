package org.apache.http.impl.conn;

import org.apache.http.HttpException;
import org.apache.http.HttpHost;

/* JADX INFO: loaded from: classes7.dex */
public class o extends p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HttpHost f34719b;

    public o(HttpHost httpHost, org.apache.http.conn.r rVar) {
        super(rVar);
        this.f34719b = (HttpHost) jf.a.notNull(httpHost, "Proxy host");
    }

    @Override // org.apache.http.impl.conn.p
    public HttpHost determineProxy(HttpHost httpHost, org.apache.http.o oVar, org.apache.http.protocol.f fVar) throws HttpException {
        return this.f34719b;
    }

    public o(HttpHost httpHost) {
        this(httpHost, null);
    }
}
