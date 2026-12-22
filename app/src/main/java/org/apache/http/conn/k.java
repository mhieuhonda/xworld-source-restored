package org.apache.http.conn;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes7.dex */
public interface k {
    void closeExpiredConnections();

    void closeIdleConnections(long j10, TimeUnit timeUnit);

    void connect(org.apache.http.h hVar, org.apache.http.conn.routing.a aVar, int i10, org.apache.http.protocol.f fVar) throws IOException;

    void releaseConnection(org.apache.http.h hVar, Object obj, long j10, TimeUnit timeUnit);

    g requestConnection(org.apache.http.conn.routing.a aVar, Object obj);

    void routeComplete(org.apache.http.h hVar, org.apache.http.conn.routing.a aVar, org.apache.http.protocol.f fVar) throws IOException;

    void shutdown();

    void upgrade(org.apache.http.h hVar, org.apache.http.conn.routing.a aVar, org.apache.http.protocol.f fVar) throws IOException;
}
