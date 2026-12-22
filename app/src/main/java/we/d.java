package we;

import java.net.InetAddress;
import org.apache.http.HttpHost;

/* JADX INFO: loaded from: classes7.dex */
public abstract class d {
    public static final HttpHost NO_HOST;
    public static final org.apache.http.conn.routing.a NO_ROUTE;

    static {
        HttpHost httpHost = new HttpHost("127.0.0.255", 0, "no-host");
        NO_HOST = httpHost;
        NO_ROUTE = new org.apache.http.conn.routing.a(httpHost);
    }

    public static HttpHost getDefaultProxy(ff.d dVar) {
        jf.a.notNull(dVar, "Parameters");
        HttpHost httpHost = (HttpHost) dVar.getParameter("http.route.default-proxy");
        if (httpHost == null || !NO_HOST.equals(httpHost)) {
            return httpHost;
        }
        return null;
    }

    public static org.apache.http.conn.routing.a getForcedRoute(ff.d dVar) {
        jf.a.notNull(dVar, "Parameters");
        org.apache.http.conn.routing.a aVar = (org.apache.http.conn.routing.a) dVar.getParameter("http.route.forced-route");
        if (aVar == null || !NO_ROUTE.equals(aVar)) {
            return aVar;
        }
        return null;
    }

    public static InetAddress getLocalAddress(ff.d dVar) {
        jf.a.notNull(dVar, "Parameters");
        return (InetAddress) dVar.getParameter("http.route.local-address");
    }

    public static void setDefaultProxy(ff.d dVar, HttpHost httpHost) {
        jf.a.notNull(dVar, "Parameters");
        dVar.setParameter("http.route.default-proxy", httpHost);
    }

    public static void setForcedRoute(ff.d dVar, org.apache.http.conn.routing.a aVar) {
        jf.a.notNull(dVar, "Parameters");
        dVar.setParameter("http.route.forced-route", aVar);
    }

    public static void setLocalAddress(ff.d dVar, InetAddress inetAddress) {
        jf.a.notNull(dVar, "Parameters");
        dVar.setParameter("http.route.local-address", inetAddress);
    }
}
