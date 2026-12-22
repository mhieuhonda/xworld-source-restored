package org.apache.http.impl.conn;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes7.dex */
public class e extends gf.a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final AtomicLong f34687p = new AtomicLong();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final org.apache.commons.logging.a f34688m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final long f34689n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final TimeUnit f34690o;

    public e(gf.b bVar, int i10, int i11, long j10, TimeUnit timeUnit) {
        super(bVar, i10, i11);
        this.f34688m = org.apache.commons.logging.h.getLog(e.class);
        this.f34689n = j10;
        this.f34690o = timeUnit;
    }

    @Override // gf.a
    public void enumAvailable(gf.f fVar) {
        super.enumAvailable(fVar);
    }

    @Override // gf.a
    public void enumLeased(gf.f fVar) {
        super.enumLeased(fVar);
    }

    @Override // gf.a
    public f createEntry(org.apache.http.conn.routing.a aVar, org.apache.http.conn.p pVar) {
        return new f(this.f34688m, Long.toString(f34687p.getAndIncrement()), aVar, pVar, this.f34689n, this.f34690o);
    }

    @Override // gf.a
    public boolean validate(f fVar) {
        return !((org.apache.http.conn.p) fVar.getConnection()).isStale();
    }
}
