package cf;

import org.apache.http.HttpException;
import org.apache.http.HttpVersion;
import org.apache.http.ProtocolException;
import org.apache.http.n;
import org.apache.http.protocol.e;

/* JADX INFO: loaded from: classes7.dex */
public class d implements org.apache.http.entity.d {
    public static final d INSTANCE = new d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f16728a;

    public d(int i10) {
        this.f16728a = i10;
    }

    @Override // org.apache.http.entity.d
    public long determineLength(n nVar) throws HttpException {
        jf.a.notNull(nVar, "HTTP message");
        org.apache.http.d firstHeader = nVar.getFirstHeader("Transfer-Encoding");
        if (firstHeader != null) {
            String value = firstHeader.getValue();
            if (e.CHUNK_CODING.equalsIgnoreCase(value)) {
                if (!nVar.getProtocolVersion().lessEquals(HttpVersion.HTTP_1_0)) {
                    return -2L;
                }
                throw new ProtocolException("Chunked transfer encoding not allowed for " + nVar.getProtocolVersion());
            }
            if (e.IDENTITY_CODING.equalsIgnoreCase(value)) {
                return -1L;
            }
            throw new ProtocolException("Unsupported transfer encoding: " + value);
        }
        org.apache.http.d firstHeader2 = nVar.getFirstHeader("Content-Length");
        if (firstHeader2 == null) {
            return this.f16728a;
        }
        String value2 = firstHeader2.getValue();
        try {
            long j10 = Long.parseLong(value2);
            if (j10 >= 0) {
                return j10;
            }
            throw new ProtocolException("Negative content length: " + value2);
        } catch (NumberFormatException unused) {
            throw new ProtocolException("Invalid content length: " + value2);
        }
    }

    public d() {
        this(-1);
    }
}
