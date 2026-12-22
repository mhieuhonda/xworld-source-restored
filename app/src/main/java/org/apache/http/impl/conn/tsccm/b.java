package org.apache.http.impl.conn.tsccm;

import java.lang.ref.ReferenceQueue;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.LongCompanionObject;
import org.apache.http.conn.q;

/* JADX INFO: loaded from: classes7.dex */
public class b extends org.apache.http.impl.conn.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f34730a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f34731b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f34732c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f34733d;

    public b(org.apache.http.conn.c cVar, org.apache.http.conn.routing.a aVar, ReferenceQueue<Object> referenceQueue) {
        super(cVar, aVar);
        jf.a.notNull(aVar, "HTTP route");
        this.f34730a = System.currentTimeMillis();
        this.f34732c = LongCompanionObject.MAX_VALUE;
        this.f34733d = LongCompanionObject.MAX_VALUE;
    }

    public final q getConnection() {
        return this.connection;
    }

    public long getCreated() {
        return this.f34730a;
    }

    public long getExpiry() {
        return this.f34733d;
    }

    public final org.apache.http.conn.routing.a getPlannedRoute() {
        return this.route;
    }

    public long getUpdated() {
        return this.f34731b;
    }

    public long getValidUntil() {
        return this.f34732c;
    }

    public final c getWeakRef() {
        return null;
    }

    public boolean isExpired(long j10) {
        return j10 >= this.f34733d;
    }

    @Override // org.apache.http.impl.conn.b
    public void shutdownEntry() {
        super.shutdownEntry();
    }

    public void updateExpiry(long j10, TimeUnit timeUnit) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f34731b = jCurrentTimeMillis;
        this.f34733d = Math.min(this.f34732c, j10 > 0 ? jCurrentTimeMillis + timeUnit.toMillis(j10) : LongCompanionObject.MAX_VALUE);
    }

    public b(org.apache.http.conn.c cVar, org.apache.http.conn.routing.a aVar) {
        this(cVar, aVar, -1L, TimeUnit.MILLISECONDS);
    }

    public b(org.apache.http.conn.c cVar, org.apache.http.conn.routing.a aVar, long j10, TimeUnit timeUnit) {
        super(cVar, aVar);
        jf.a.notNull(aVar, "HTTP route");
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f34730a = jCurrentTimeMillis;
        if (j10 > 0) {
            this.f34732c = jCurrentTimeMillis + timeUnit.toMillis(j10);
        } else {
            this.f34732c = LongCompanionObject.MAX_VALUE;
        }
        this.f34733d = this.f34732c;
    }
}
