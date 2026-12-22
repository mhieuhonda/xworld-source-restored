package org.apache.http.impl.conn;

import java.io.IOException;
import java.util.Date;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes7.dex */
public class f extends gf.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final org.apache.commons.logging.a f34693i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public volatile boolean f34694j;

    public f(org.apache.commons.logging.a aVar, String str, org.apache.http.conn.routing.a aVar2, org.apache.http.conn.p pVar, long j10, TimeUnit timeUnit) {
        super(str, aVar2, pVar, j10, timeUnit);
        this.f34693i = aVar;
    }

    @Override // gf.e
    public void close() {
        try {
            closeConnection();
        } catch (IOException e10) {
            this.f34693i.debug("I/O error closing connection", e10);
        }
    }

    public void closeConnection() throws IOException {
        ((org.apache.http.h) getConnection()).close();
    }

    @Override // gf.e
    public boolean isClosed() {
        return !((org.apache.http.h) getConnection()).isOpen();
    }

    @Override // gf.e
    public boolean isExpired(long j10) {
        boolean zIsExpired = super.isExpired(j10);
        if (zIsExpired && this.f34693i.isDebugEnabled()) {
            this.f34693i.debug("Connection " + this + " expired @ " + new Date(getExpiry()));
        }
        return zIsExpired;
    }

    public boolean isRouteComplete() {
        return this.f34694j;
    }

    public void markRouteComplete() {
        this.f34694j = true;
    }

    public void shutdownConnection() throws IOException {
        ((org.apache.http.h) getConnection()).shutdown();
    }
}
