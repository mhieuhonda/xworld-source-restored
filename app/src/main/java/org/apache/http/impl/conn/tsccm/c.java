package org.apache.http.impl.conn.tsccm;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes7.dex */
public class c extends WeakReference {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final org.apache.http.conn.routing.a f34734a;

    public c(b bVar, ReferenceQueue<Object> referenceQueue) {
        super(bVar, referenceQueue);
        jf.a.notNull(bVar, "Pool entry");
        this.f34734a = bVar.getPlannedRoute();
    }

    public final org.apache.http.conn.routing.a getRoute() {
        return this.f34734a;
    }
}
