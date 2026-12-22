package org.apache.http.conn;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes7.dex */
public interface b {
    void closeExpiredConnections();

    void closeIdleConnections(long j10, TimeUnit timeUnit);

    ye.j getSchemeRegistry();

    void releaseConnection(o oVar, long j10, TimeUnit timeUnit);

    d requestConnection(org.apache.http.conn.routing.a aVar, Object obj);

    void shutdown();
}
