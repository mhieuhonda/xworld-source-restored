package ff;

import java.nio.charset.Charset;
import java.nio.charset.CodingErrorAction;

/* JADX INFO: loaded from: classes7.dex */
public abstract class c {
    public static ve.a getConnectionConfig(d dVar) {
        ve.c messageConstraints = getMessageConstraints(dVar);
        String str = (String) dVar.getParameter("http.protocol.element-charset");
        return ve.a.custom().setCharset(str != null ? Charset.forName(str) : null).setMalformedInputAction((CodingErrorAction) dVar.getParameter("http.malformed.input.action")).setMalformedInputAction((CodingErrorAction) dVar.getParameter("http.unmappable.input.action")).setMessageConstraints(messageConstraints).build();
    }

    public static ve.c getMessageConstraints(d dVar) {
        return ve.c.custom().setMaxHeaderCount(dVar.getIntParameter("http.connection.max-header-count", -1)).setMaxLineLength(dVar.getIntParameter("http.connection.max-line-length", -1)).build();
    }

    public static ve.f getSocketConfig(d dVar) {
        return ve.f.custom().setSoTimeout(dVar.getIntParameter("http.socket.timeout", 0)).setSoReuseAddress(dVar.getBooleanParameter("http.socket.reuseaddr", false)).setSoKeepAlive(dVar.getBooleanParameter("http.socket.keepalive", false)).setSoLinger(dVar.getIntParameter("http.socket.linger", -1)).setTcpNoDelay(dVar.getBooleanParameter("http.tcp.nodelay", true)).build();
    }
}
