package we;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements b {
    public static final int DEFAULT_MAX_CONNECTIONS_PER_ROUTE = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f47399a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile int f47400b;

    public c(int i10) {
        this.f47399a = new ConcurrentHashMap();
        setDefaultMaxPerRoute(i10);
    }

    public int getDefaultMax() {
        return this.f47400b;
    }

    public int getDefaultMaxPerRoute() {
        return this.f47400b;
    }

    @Override // we.b
    public int getMaxForRoute(org.apache.http.conn.routing.a aVar) {
        jf.a.notNull(aVar, "HTTP route");
        Integer num = (Integer) this.f47399a.get(aVar);
        return num != null ? num.intValue() : this.f47400b;
    }

    public void setDefaultMaxPerRoute(int i10) {
        jf.a.positive(i10, "Default max per route");
        this.f47400b = i10;
    }

    public void setMaxForRoute(org.apache.http.conn.routing.a aVar, int i10) {
        jf.a.notNull(aVar, "HTTP route");
        jf.a.positive(i10, "Max per route");
        this.f47399a.put(aVar, Integer.valueOf(i10));
    }

    public void setMaxForRoutes(Map<org.apache.http.conn.routing.a, Integer> map) {
        if (map == null) {
            return;
        }
        this.f47399a.clear();
        this.f47399a.putAll(map);
    }

    public String toString() {
        return this.f47399a.toString();
    }

    public c() {
        this(2);
    }
}
