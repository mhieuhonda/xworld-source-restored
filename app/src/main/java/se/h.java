package se;

import java.io.IOException;
import org.apache.http.HttpException;
import org.apache.http.HttpVersion;
import org.apache.http.ProtocolVersion;
import org.apache.http.o;
import org.apache.http.p;

/* JADX INFO: loaded from: classes7.dex */
public class h implements p {
    @Override // org.apache.http.p
    public void process(o oVar, org.apache.http.protocol.f fVar) throws HttpException, IOException {
        jf.a.notNull(oVar, "HTTP request");
        if (oVar.containsHeader("Expect") || !(oVar instanceof org.apache.http.l)) {
            return;
        }
        ProtocolVersion protocolVersion = oVar.getRequestLine().getProtocolVersion();
        org.apache.http.k entity = ((org.apache.http.l) oVar).getEntity();
        if (entity == null || entity.getContentLength() == 0 || protocolVersion.lessEquals(HttpVersion.HTTP_1_0) || !a.adapt(fVar).getRequestConfig().isExpectContinueEnabled()) {
            return;
        }
        oVar.addHeader("Expect", org.apache.http.protocol.e.EXPECT_CONTINUE);
    }
}
