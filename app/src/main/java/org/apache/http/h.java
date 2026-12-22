package org.apache.http;

import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public interface h extends i {
    @Override // org.apache.http.i, java.io.Closeable, java.lang.AutoCloseable
    /* synthetic */ void close() throws IOException;

    void flush() throws IOException;

    @Override // org.apache.http.i
    /* synthetic */ j getMetrics();

    @Override // org.apache.http.i
    /* synthetic */ int getSocketTimeout();

    @Override // org.apache.http.i
    /* synthetic */ boolean isOpen();

    boolean isResponseAvailable(int i10) throws IOException;

    @Override // org.apache.http.i
    /* synthetic */ boolean isStale();

    void receiveResponseEntity(q qVar) throws HttpException, IOException;

    q receiveResponseHeader() throws HttpException, IOException;

    void sendRequestEntity(l lVar) throws HttpException, IOException;

    void sendRequestHeader(o oVar) throws HttpException, IOException;

    @Override // org.apache.http.i
    /* synthetic */ void setSocketTimeout(int i10);

    @Override // org.apache.http.i
    /* synthetic */ void shutdown() throws IOException;
}
