package we;

/* JADX INFO: loaded from: classes7.dex */
public final class a {
    public static final int DEFAULT_MAX_TOTAL_CONNECTIONS = 20;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f47398a = new C0705a();

    /* JADX INFO: renamed from: we.a$a, reason: collision with other inner class name */
    public static class C0705a implements b {
        @Override // we.b
        public int getMaxForRoute(org.apache.http.conn.routing.a aVar) {
            return 2;
        }
    }

    public static b getMaxConnectionsPerRoute(ff.d dVar) {
        jf.a.notNull(dVar, "HTTP parameters");
        b bVar = (b) dVar.getParameter("http.conn-manager.max-per-route");
        return bVar == null ? f47398a : bVar;
    }

    public static int getMaxTotalConnections(ff.d dVar) {
        jf.a.notNull(dVar, "HTTP parameters");
        return dVar.getIntParameter("http.conn-manager.max-total", 20);
    }

    @Deprecated
    public static long getTimeout(ff.d dVar) {
        jf.a.notNull(dVar, "HTTP parameters");
        return dVar.getLongParameter("http.conn-manager.timeout", 0L);
    }

    public static void setMaxConnectionsPerRoute(ff.d dVar, b bVar) {
        jf.a.notNull(dVar, "HTTP parameters");
        dVar.setParameter("http.conn-manager.max-per-route", bVar);
    }

    public static void setMaxTotalConnections(ff.d dVar, int i10) {
        jf.a.notNull(dVar, "HTTP parameters");
        dVar.setIntParameter("http.conn-manager.max-total", i10);
    }

    @Deprecated
    public static void setTimeout(ff.d dVar, long j10) {
        jf.a.notNull(dVar, "HTTP parameters");
        dVar.setLongParameter("http.conn-manager.timeout", j10);
    }
}
