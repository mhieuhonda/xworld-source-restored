package org.apache.http.impl.conn;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: classes7.dex */
public class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final org.apache.commons.logging.a f34723a = org.apache.commons.logging.h.getLog(getClass());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f34724b = new HashMap();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f34725a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f34726b;

        public a(long j10, long j11, TimeUnit timeUnit) {
            this.f34725a = j10;
            if (j11 > 0) {
                this.f34726b = j10 + timeUnit.toMillis(j11);
            } else {
                this.f34726b = LongCompanionObject.MAX_VALUE;
            }
        }
    }

    public void add(org.apache.http.i iVar, long j10, TimeUnit timeUnit) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.f34723a.isDebugEnabled()) {
            this.f34723a.debug("Adding connection at: " + jCurrentTimeMillis);
        }
        this.f34724b.put(iVar, new a(jCurrentTimeMillis, j10, timeUnit));
    }

    public void closeExpiredConnections() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.f34723a.isDebugEnabled()) {
            this.f34723a.debug("Checking for expired connections, now: " + jCurrentTimeMillis);
        }
        for (Map.Entry entry : this.f34724b.entrySet()) {
            org.apache.http.i iVar = (org.apache.http.i) entry.getKey();
            a aVar = (a) entry.getValue();
            if (aVar.f34726b <= jCurrentTimeMillis) {
                if (this.f34723a.isDebugEnabled()) {
                    this.f34723a.debug("Closing connection, expired @: " + aVar.f34726b);
                }
                try {
                    iVar.close();
                } catch (IOException e10) {
                    this.f34723a.debug("I/O error closing connection", e10);
                }
            }
        }
    }

    public void closeIdleConnections(long j10) {
        long jCurrentTimeMillis = System.currentTimeMillis() - j10;
        if (this.f34723a.isDebugEnabled()) {
            this.f34723a.debug("Checking for connections, idle timeout: " + jCurrentTimeMillis);
        }
        for (Map.Entry entry : this.f34724b.entrySet()) {
            org.apache.http.i iVar = (org.apache.http.i) entry.getKey();
            long j11 = ((a) entry.getValue()).f34725a;
            if (j11 <= jCurrentTimeMillis) {
                if (this.f34723a.isDebugEnabled()) {
                    this.f34723a.debug("Closing idle connection, connection time: " + j11);
                }
                try {
                    iVar.close();
                } catch (IOException e10) {
                    this.f34723a.debug("I/O error closing connection", e10);
                }
            }
        }
    }

    public boolean remove(org.apache.http.i iVar) {
        a aVar = (a) this.f34724b.remove(iVar);
        if (aVar != null) {
            return System.currentTimeMillis() <= aVar.f34726b;
        }
        this.f34723a.warn("Removing a connection that never existed!");
        return true;
    }

    public void removeAll() {
        this.f34724b.clear();
    }
}
