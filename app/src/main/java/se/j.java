package se;

import com.google.api.client.http.HttpMethods;
import java.io.IOException;
import org.apache.http.HttpException;
import org.apache.http.o;

/* JADX INFO: loaded from: classes7.dex */
public class j extends e {
    @Override // se.e, org.apache.http.p
    public void process(o oVar, org.apache.http.protocol.f fVar) throws HttpException, IOException {
        jf.a.notNull(oVar, "HTTP request");
        jf.a.notNull(fVar, "HTTP context");
        if (oVar.getRequestLine().getMethod().equalsIgnoreCase(HttpMethods.CONNECT) || oVar.containsHeader("Authorization")) {
            return;
        }
        me.g gVar = (me.g) fVar.getAttribute(a.TARGET_AUTH_STATE);
        if (gVar == null) {
            this.f45623a.debug("Target auth state not set in the context");
            return;
        }
        if (this.f45623a.isDebugEnabled()) {
            this.f45623a.debug("Target auth state: " + gVar.getState());
        }
        c(gVar, oVar, fVar);
    }
}
