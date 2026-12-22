package org.apache.http.conn;

import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import org.apache.http.HttpException;
import org.apache.http.HttpHost;

/* JADX INFO: loaded from: classes7.dex */
public interface q extends org.apache.http.h, org.apache.http.m {
    @Override // org.apache.http.h, org.apache.http.i, java.io.Closeable, java.lang.AutoCloseable
    /* synthetic */ void close() throws IOException;

    @Override // org.apache.http.h
    /* synthetic */ void flush() throws IOException;

    @Override // org.apache.http.m
    /* synthetic */ InetAddress getLocalAddress();

    @Override // org.apache.http.m
    /* synthetic */ int getLocalPort();

    @Override // org.apache.http.h, org.apache.http.i
    /* synthetic */ org.apache.http.j getMetrics();

    @Override // org.apache.http.m
    /* synthetic */ InetAddress getRemoteAddress();

    @Override // org.apache.http.m
    /* synthetic */ int getRemotePort();

    Socket getSocket();

    @Override // org.apache.http.h, org.apache.http.i
    /* synthetic */ int getSocketTimeout();

    HttpHost getTargetHost();

    @Override // org.apache.http.h, org.apache.http.i
    /* synthetic */ boolean isOpen();

    @Override // org.apache.http.h
    /* synthetic */ boolean isResponseAvailable(int i10) throws IOException;

    boolean isSecure();

    @Override // org.apache.http.h, org.apache.http.i
    /* synthetic */ boolean isStale();

    void openCompleted(boolean z10, ff.d dVar) throws IOException;

    void opening(Socket socket, HttpHost httpHost) throws IOException;

    @Override // org.apache.http.h
    /* synthetic */ void receiveResponseEntity(org.apache.http.q qVar) throws HttpException, IOException;

    @Override // org.apache.http.h
    /* synthetic */ org.apache.http.q receiveResponseHeader() throws HttpException, IOException;

    @Override // org.apache.http.h
    /* synthetic */ void sendRequestEntity(org.apache.http.l lVar) throws HttpException, IOException;

    @Override // org.apache.http.h
    /* synthetic */ void sendRequestHeader(org.apache.http.o oVar) throws HttpException, IOException;

    @Override // org.apache.http.h, org.apache.http.i
    /* synthetic */ void setSocketTimeout(int i10);

    @Override // org.apache.http.h, org.apache.http.i
    /* synthetic */ void shutdown() throws IOException;

    void update(Socket socket, HttpHost httpHost, boolean z10, ff.d dVar) throws IOException;
}
