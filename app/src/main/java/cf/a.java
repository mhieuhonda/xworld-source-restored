package cf;

import ef.h;
import java.io.IOException;
import org.apache.http.HttpException;
import org.apache.http.impl.io.e;
import org.apache.http.impl.io.g;
import org.apache.http.impl.io.p;
import org.apache.http.k;
import org.apache.http.n;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final org.apache.http.entity.d f16725a;

    public a(org.apache.http.entity.d dVar) {
        this.f16725a = (org.apache.http.entity.d) jf.a.notNull(dVar, "Content length strategy");
    }

    public k deserialize(h hVar, n nVar) throws HttpException, IOException {
        jf.a.notNull(hVar, "Session input buffer");
        jf.a.notNull(nVar, "HTTP message");
        return doDeserialize(hVar, nVar);
    }

    public org.apache.http.entity.b doDeserialize(h hVar, n nVar) throws HttpException, IOException {
        org.apache.http.entity.b bVar = new org.apache.http.entity.b();
        long jDetermineLength = this.f16725a.determineLength(nVar);
        if (jDetermineLength == -2) {
            bVar.setChunked(true);
            bVar.setContentLength(-1L);
            bVar.setContent(new e(hVar));
        } else if (jDetermineLength == -1) {
            bVar.setChunked(false);
            bVar.setContentLength(-1L);
            bVar.setContent(new p(hVar));
        } else {
            bVar.setChunked(false);
            bVar.setContentLength(jDetermineLength);
            bVar.setContent(new g(hVar, jDetermineLength));
        }
        org.apache.http.d firstHeader = nVar.getFirstHeader("Content-Type");
        if (firstHeader != null) {
            bVar.setContentType(firstHeader);
        }
        org.apache.http.d firstHeader2 = nVar.getFirstHeader("Content-Encoding");
        if (firstHeader2 != null) {
            bVar.setContentEncoding(firstHeader2);
        }
        return bVar;
    }
}
