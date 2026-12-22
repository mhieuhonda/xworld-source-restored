package ff;

/* JADX INFO: loaded from: classes7.dex */
public abstract class b {
    public static int getConnectionTimeout(d dVar) {
        jf.a.notNull(dVar, "HTTP parameters");
        return dVar.getIntParameter("http.connection.timeout", 0);
    }

    public static int getLinger(d dVar) {
        jf.a.notNull(dVar, "HTTP parameters");
        return dVar.getIntParameter("http.socket.linger", -1);
    }

    public static boolean getSoKeepalive(d dVar) {
        jf.a.notNull(dVar, "HTTP parameters");
        return dVar.getBooleanParameter("http.socket.keepalive", false);
    }

    public static boolean getSoReuseaddr(d dVar) {
        jf.a.notNull(dVar, "HTTP parameters");
        return dVar.getBooleanParameter("http.socket.reuseaddr", false);
    }

    public static int getSoTimeout(d dVar) {
        jf.a.notNull(dVar, "HTTP parameters");
        return dVar.getIntParameter("http.socket.timeout", 0);
    }

    public static int getSocketBufferSize(d dVar) {
        jf.a.notNull(dVar, "HTTP parameters");
        return dVar.getIntParameter("http.socket.buffer-size", -1);
    }

    public static boolean getTcpNoDelay(d dVar) {
        jf.a.notNull(dVar, "HTTP parameters");
        return dVar.getBooleanParameter("http.tcp.nodelay", true);
    }

    public static boolean isStaleCheckingEnabled(d dVar) {
        jf.a.notNull(dVar, "HTTP parameters");
        return dVar.getBooleanParameter("http.connection.stalecheck", true);
    }

    public static void setConnectionTimeout(d dVar, int i10) {
        jf.a.notNull(dVar, "HTTP parameters");
        dVar.setIntParameter("http.connection.timeout", i10);
    }

    public static void setLinger(d dVar, int i10) {
        jf.a.notNull(dVar, "HTTP parameters");
        dVar.setIntParameter("http.socket.linger", i10);
    }

    public static void setSoKeepalive(d dVar, boolean z10) {
        jf.a.notNull(dVar, "HTTP parameters");
        dVar.setBooleanParameter("http.socket.keepalive", z10);
    }

    public static void setSoReuseaddr(d dVar, boolean z10) {
        jf.a.notNull(dVar, "HTTP parameters");
        dVar.setBooleanParameter("http.socket.reuseaddr", z10);
    }

    public static void setSoTimeout(d dVar, int i10) {
        jf.a.notNull(dVar, "HTTP parameters");
        dVar.setIntParameter("http.socket.timeout", i10);
    }

    public static void setSocketBufferSize(d dVar, int i10) {
        jf.a.notNull(dVar, "HTTP parameters");
        dVar.setIntParameter("http.socket.buffer-size", i10);
    }

    public static void setStaleCheckingEnabled(d dVar, boolean z10) {
        jf.a.notNull(dVar, "HTTP parameters");
        dVar.setBooleanParameter("http.connection.stalecheck", z10);
    }

    public static void setTcpNoDelay(d dVar, boolean z10) {
        jf.a.notNull(dVar, "HTTP parameters");
        dVar.setBooleanParameter("http.tcp.nodelay", z10);
    }
}
