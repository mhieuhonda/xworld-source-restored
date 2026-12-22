package org.apache.http.conn;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes7.dex */
public interface g extends ue.a {
    @Override // ue.a
    /* synthetic */ boolean cancel();

    org.apache.http.h get(long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, ConnectionPoolTimeoutException;
}
