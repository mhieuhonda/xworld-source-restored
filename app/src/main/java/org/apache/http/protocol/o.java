package org.apache.http.protocol;

import java.io.IOException;
import org.apache.http.HttpException;
import org.apache.http.HttpVersion;
import org.apache.http.ProtocolVersion;

/* JADX INFO: loaded from: classes7.dex */
public class o implements org.apache.http.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f34955a;

    @Deprecated
    public o() {
        this(false);
    }

    @Override // org.apache.http.p
    public void process(org.apache.http.o oVar, f fVar) throws HttpException, IOException {
        jf.a.notNull(oVar, "HTTP request");
        if (oVar.containsHeader("Expect") || !(oVar instanceof org.apache.http.l)) {
            return;
        }
        ProtocolVersion protocolVersion = oVar.getRequestLine().getProtocolVersion();
        org.apache.http.k entity = ((org.apache.http.l) oVar).getEntity();
        if (entity == null || entity.getContentLength() == 0 || protocolVersion.lessEquals(HttpVersion.HTTP_1_0) || !oVar.getParams().getBooleanParameter("http.protocol.expect-continue", this.f34955a)) {
            return;
        }
        oVar.addHeader("Expect", e.EXPECT_CONTINUE);
    }

    public o(boolean z10) {
        this.f34955a = z10;
    }
}
