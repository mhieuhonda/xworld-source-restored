package se;

import com.google.common.net.HttpHeaders;
import java.io.IOException;
import org.apache.http.HttpException;
import org.apache.http.conn.n;
import org.apache.http.o;

/* JADX INFO: loaded from: classes7.dex */
public class i extends e {
    @Override // se.e, org.apache.http.p
    public void process(o oVar, org.apache.http.protocol.f fVar) throws HttpException, IOException {
        jf.a.notNull(oVar, "HTTP request");
        jf.a.notNull(fVar, "HTTP context");
        if (oVar.containsHeader(HttpHeaders.PROXY_AUTHORIZATION)) {
            return;
        }
        n nVar = (n) fVar.getAttribute(org.apache.http.protocol.g.HTTP_CONNECTION);
        if (nVar == null) {
            this.f45623a.debug("HTTP connection not set in the context");
            return;
        }
        if (nVar.getRoute().isTunnelled()) {
            return;
        }
        me.g gVar = (me.g) fVar.getAttribute(a.PROXY_AUTH_STATE);
        if (gVar == null) {
            this.f45623a.debug("Proxy auth state not set in the context");
            return;
        }
        if (this.f45623a.isDebugEnabled()) {
            this.f45623a.debug("Proxy auth state: " + gVar.getState());
        }
        c(gVar, oVar, fVar);
    }
}
