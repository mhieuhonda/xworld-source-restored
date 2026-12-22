package org.apache.http.conn;

import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLSession;
import org.apache.http.HttpException;
import org.apache.http.HttpHost;

/* JADX INFO: loaded from: classes7.dex */
public interface o extends n, p, f {
    @Override // org.apache.http.conn.f
    /* synthetic */ void abortConnection() throws IOException;

    @Override // org.apache.http.conn.p
    /* synthetic */ void bind(Socket socket) throws IOException;

    @Override // org.apache.http.conn.n, org.apache.http.m, org.apache.http.i, java.io.Closeable, java.lang.AutoCloseable
    /* synthetic */ void close() throws IOException;

    @Override // org.apache.http.conn.p, org.apache.http.h
    /* synthetic */ void flush() throws IOException;

    @Override // org.apache.http.conn.p
    /* synthetic */ String getId();

    @Override // org.apache.http.conn.n, org.apache.http.m
    /* synthetic */ InetAddress getLocalAddress();

    @Override // org.apache.http.conn.n, org.apache.http.m
    /* synthetic */ int getLocalPort();

    @Override // org.apache.http.conn.n, org.apache.http.m, org.apache.http.i
    /* synthetic */ org.apache.http.j getMetrics();

    @Override // org.apache.http.conn.n, org.apache.http.m
    /* synthetic */ InetAddress getRemoteAddress();

    @Override // org.apache.http.conn.n, org.apache.http.m
    /* synthetic */ int getRemotePort();

    @Override // org.apache.http.conn.n
    org.apache.http.conn.routing.a getRoute();

    @Override // org.apache.http.conn.n, org.apache.http.conn.p
    SSLSession getSSLSession();

    @Override // org.apache.http.conn.p
    /* synthetic */ Socket getSocket();

    @Override // org.apache.http.conn.n, org.apache.http.m, org.apache.http.i
    /* synthetic */ int getSocketTimeout();

    Object getState();

    boolean isMarkedReusable();

    @Override // org.apache.http.conn.n, org.apache.http.m, org.apache.http.i
    /* synthetic */ boolean isOpen();

    @Override // org.apache.http.conn.p, org.apache.http.h
    /* synthetic */ boolean isResponseAvailable(int i10) throws IOException;

    @Override // org.apache.http.conn.n
    boolean isSecure();

    @Override // org.apache.http.conn.n, org.apache.http.m, org.apache.http.i
    /* synthetic */ boolean isStale();

    void layerProtocol(org.apache.http.protocol.f fVar, ff.d dVar) throws IOException;

    void markReusable();

    void open(org.apache.http.conn.routing.a aVar, org.apache.http.protocol.f fVar, ff.d dVar) throws IOException;

    @Override // org.apache.http.conn.p, org.apache.http.h
    /* synthetic */ void receiveResponseEntity(org.apache.http.q qVar) throws HttpException, IOException;

    @Override // org.apache.http.conn.p, org.apache.http.h
    /* synthetic */ org.apache.http.q receiveResponseHeader() throws HttpException, IOException;

    @Override // org.apache.http.conn.f
    /* synthetic */ void releaseConnection() throws IOException;

    @Override // org.apache.http.conn.p, org.apache.http.h
    /* synthetic */ void sendRequestEntity(org.apache.http.l lVar) throws HttpException, IOException;

    @Override // org.apache.http.conn.p, org.apache.http.h
    /* synthetic */ void sendRequestHeader(org.apache.http.o oVar) throws HttpException, IOException;

    void setIdleDuration(long j10, TimeUnit timeUnit);

    @Override // org.apache.http.conn.n, org.apache.http.m, org.apache.http.i
    /* synthetic */ void setSocketTimeout(int i10);

    void setState(Object obj);

    @Override // org.apache.http.conn.n, org.apache.http.m, org.apache.http.i
    /* synthetic */ void shutdown() throws IOException;

    void tunnelProxy(HttpHost httpHost, boolean z10, ff.d dVar) throws IOException;

    void tunnelTarget(boolean z10, ff.d dVar) throws IOException;

    void unmarkReusable();
}
