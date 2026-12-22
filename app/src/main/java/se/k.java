package se;

import com.google.common.net.HttpHeaders;
import java.io.IOException;
import java.util.Locale;
import org.apache.http.HttpException;
import org.apache.http.q;
import org.apache.http.s;

/* JADX INFO: loaded from: classes7.dex */
public class k implements s {
    public static final String UNCOMPRESSED = "http.client.response.uncompressed";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ve.b f45627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f45628b;

    public k(ve.b bVar, boolean z10) {
        this.f45627a = bVar == null ? ve.e.create().register("gzip", pe.d.getInstance()).register("x-gzip", pe.d.getInstance()).register("deflate", pe.c.getInstance()).build() : bVar;
        this.f45628b = z10;
    }

    @Override // org.apache.http.s
    public void process(q qVar, org.apache.http.protocol.f fVar) throws HttpException, IOException {
        org.apache.http.d contentEncoding;
        org.apache.http.k entity = qVar.getEntity();
        if (!a.adapt(fVar).getRequestConfig().isContentCompressionEnabled() || entity == null || entity.getContentLength() == 0 || (contentEncoding = entity.getContentEncoding()) == null) {
            return;
        }
        for (org.apache.http.e eVar : contentEncoding.getElements()) {
            String lowerCase = eVar.getName().toLowerCase(Locale.ROOT);
            pe.e eVar2 = (pe.e) this.f45627a.lookup(lowerCase);
            if (eVar2 != null) {
                qVar.setEntity(new pe.a(qVar.getEntity(), eVar2));
                qVar.removeHeaders("Content-Length");
                qVar.removeHeaders("Content-Encoding");
                qVar.removeHeaders(HttpHeaders.CONTENT_MD5);
            } else if (!org.apache.http.protocol.e.IDENTITY_CODING.equals(lowerCase) && !this.f45628b) {
                throw new HttpException("Unsupported Content-Encoding: " + eVar.getName());
            }
        }
    }

    public k(boolean z10) {
        this(null, z10);
    }

    public k(ve.b bVar) {
        this(bVar, true);
    }

    public k() {
        this((ve.b) null);
    }
}
