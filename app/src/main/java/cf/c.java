package cf;

import org.apache.http.HttpException;
import org.apache.http.ParseException;
import org.apache.http.ProtocolException;
import org.apache.http.e;
import org.apache.http.n;

/* JADX INFO: loaded from: classes7.dex */
public class c implements org.apache.http.entity.d {
    public static final c INSTANCE = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f16727a;

    public c(int i10) {
        this.f16727a = i10;
    }

    @Override // org.apache.http.entity.d
    public long determineLength(n nVar) throws HttpException {
        long j10;
        jf.a.notNull(nVar, "HTTP message");
        org.apache.http.d firstHeader = nVar.getFirstHeader("Transfer-Encoding");
        if (firstHeader != null) {
            try {
                e[] elements = firstHeader.getElements();
                int length = elements.length;
                return (!org.apache.http.protocol.e.IDENTITY_CODING.equalsIgnoreCase(firstHeader.getValue()) && length > 0 && org.apache.http.protocol.e.CHUNK_CODING.equalsIgnoreCase(elements[length + (-1)].getName())) ? -2L : -1L;
            } catch (ParseException e10) {
                throw new ProtocolException("Invalid Transfer-Encoding header value: " + firstHeader, e10);
            }
        }
        if (nVar.getFirstHeader("Content-Length") == null) {
            return this.f16727a;
        }
        org.apache.http.d[] headers = nVar.getHeaders("Content-Length");
        int length2 = headers.length - 1;
        while (true) {
            if (length2 < 0) {
                j10 = -1;
                break;
            }
            try {
                j10 = Long.parseLong(headers[length2].getValue());
                break;
            } catch (NumberFormatException unused) {
                length2--;
            }
        }
        if (j10 >= 0) {
            return j10;
        }
        return -1L;
    }

    public c() {
        this(-1);
    }
}
