package re;

import ff.d;

/* JADX INFO: loaded from: classes7.dex */
public abstract class b {
    public static long getConnectionManagerTimeout(d dVar) {
        jf.a.notNull(dVar, "HTTP parameters");
        Long l10 = (Long) dVar.getParameter("http.conn-manager.timeout");
        return l10 != null ? l10.longValue() : ff.b.getConnectionTimeout(dVar);
    }

    public static String getCookiePolicy(d dVar) {
        jf.a.notNull(dVar, "HTTP parameters");
        String str = (String) dVar.getParameter("http.protocol.cookie-policy");
        return str == null ? "best-match" : str;
    }

    public static boolean isAuthenticating(d dVar) {
        jf.a.notNull(dVar, "HTTP parameters");
        return dVar.getBooleanParameter("http.protocol.handle-authentication", true);
    }

    public static boolean isRedirecting(d dVar) {
        jf.a.notNull(dVar, "HTTP parameters");
        return dVar.getBooleanParameter("http.protocol.handle-redirects", true);
    }

    public static void setAuthenticating(d dVar, boolean z10) {
        jf.a.notNull(dVar, "HTTP parameters");
        dVar.setBooleanParameter("http.protocol.handle-authentication", z10);
    }

    public static void setConnectionManagerTimeout(d dVar, long j10) {
        jf.a.notNull(dVar, "HTTP parameters");
        dVar.setLongParameter("http.conn-manager.timeout", j10);
    }

    public static void setCookiePolicy(d dVar, String str) {
        jf.a.notNull(dVar, "HTTP parameters");
        dVar.setParameter("http.protocol.cookie-policy", str);
    }

    public static void setRedirecting(d dVar, boolean z10) {
        jf.a.notNull(dVar, "HTTP parameters");
        dVar.setBooleanParameter("http.protocol.handle-redirects", z10);
    }
}
