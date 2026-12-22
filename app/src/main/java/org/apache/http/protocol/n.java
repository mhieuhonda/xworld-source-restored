package org.apache.http.protocol;

import com.facebook.appevents.AppEventsConstants;
import java.io.IOException;
import org.apache.http.HttpException;
import org.apache.http.HttpVersion;
import org.apache.http.ProtocolException;
import org.apache.http.ProtocolVersion;

/* JADX INFO: loaded from: classes7.dex */
public class n implements org.apache.http.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f34954a;

    public n() {
        this(false);
    }

    @Override // org.apache.http.p
    public void process(org.apache.http.o oVar, f fVar) throws HttpException, IOException {
        jf.a.notNull(oVar, "HTTP request");
        if (oVar instanceof org.apache.http.l) {
            if (this.f34954a) {
                oVar.removeHeaders("Transfer-Encoding");
                oVar.removeHeaders("Content-Length");
            } else {
                if (oVar.containsHeader("Transfer-Encoding")) {
                    throw new ProtocolException("Transfer-encoding header already present");
                }
                if (oVar.containsHeader("Content-Length")) {
                    throw new ProtocolException("Content-Length header already present");
                }
            }
            ProtocolVersion protocolVersion = oVar.getRequestLine().getProtocolVersion();
            org.apache.http.k entity = ((org.apache.http.l) oVar).getEntity();
            if (entity == null) {
                oVar.addHeader("Content-Length", AppEventsConstants.EVENT_PARAM_VALUE_NO);
                return;
            }
            if (!entity.isChunked() && entity.getContentLength() >= 0) {
                oVar.addHeader("Content-Length", Long.toString(entity.getContentLength()));
            } else {
                if (protocolVersion.lessEquals(HttpVersion.HTTP_1_0)) {
                    throw new ProtocolException("Chunked transfer encoding not allowed for " + protocolVersion);
                }
                oVar.addHeader("Transfer-Encoding", e.CHUNK_CODING);
            }
            if (entity.getContentType() != null && !oVar.containsHeader("Content-Type")) {
                oVar.addHeader(entity.getContentType());
            }
            if (entity.getContentEncoding() == null || oVar.containsHeader("Content-Encoding")) {
                return;
            }
            oVar.addHeader(entity.getContentEncoding());
        }
    }

    public n(boolean z10) {
        this.f34954a = z10;
    }
}
