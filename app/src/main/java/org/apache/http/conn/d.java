package org.apache.http.conn;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes7.dex */
public interface d {
    void abortRequest();

    o getConnection(long j10, TimeUnit timeUnit) throws InterruptedException, ConnectionPoolTimeoutException;
}
