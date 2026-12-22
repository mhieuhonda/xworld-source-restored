package org.apache.http.impl.conn;

import java.io.IOException;
import java.util.Date;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes7.dex */
public class r extends gf.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final org.apache.commons.logging.a f34721i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final org.apache.http.conn.routing.b f34722j;

    public r(org.apache.commons.logging.a aVar, String str, org.apache.http.conn.routing.a aVar2, org.apache.http.conn.q qVar, long j10, TimeUnit timeUnit) {
        super(str, aVar2, qVar, j10, timeUnit);
        this.f34721i = aVar;
        this.f34722j = new org.apache.http.conn.routing.b(aVar2);
    }

    public org.apache.http.conn.routing.a a() {
        return this.f34722j.toRoute();
    }

    public org.apache.http.conn.routing.a b() {
        return (org.apache.http.conn.routing.a) getRoute();
    }

    public org.apache.http.conn.routing.b c() {
        return this.f34722j;
    }

    @Override // gf.e
    public void close() {
        try {
            ((org.apache.http.conn.q) getConnection()).close();
        } catch (IOException e10) {
            this.f34721i.debug("I/O error closing connection", e10);
        }
    }

    @Override // gf.e
    public boolean isClosed() {
        return !((org.apache.http.conn.q) getConnection()).isOpen();
    }

    @Override // gf.e
    public boolean isExpired(long j10) {
        boolean zIsExpired = super.isExpired(j10);
        if (zIsExpired && this.f34721i.isDebugEnabled()) {
            this.f34721i.debug("Connection " + this + " expired @ " + new Date(getExpiry()));
        }
        return zIsExpired;
    }
}
