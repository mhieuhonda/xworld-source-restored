package se;

import com.google.common.net.HttpHeaders;
import java.io.IOException;
import java.util.List;
import org.apache.http.HttpException;
import org.apache.http.o;
import org.apache.http.p;

/* JADX INFO: loaded from: classes7.dex */
public class b implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f45620a;

    public b(List<String> list) {
        if (list == null || list.isEmpty()) {
            this.f45620a = "gzip,deflate";
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (i10 > 0) {
                sb2.append(",");
            }
            sb2.append(list.get(i10));
        }
        this.f45620a = sb2.toString();
    }

    @Override // org.apache.http.p
    public void process(o oVar, org.apache.http.protocol.f fVar) throws HttpException, IOException {
        oe.a requestConfig = a.adapt(fVar).getRequestConfig();
        if (oVar.containsHeader(HttpHeaders.ACCEPT_ENCODING) || !requestConfig.isContentCompressionEnabled()) {
            return;
        }
        oVar.addHeader(HttpHeaders.ACCEPT_ENCODING, this.f45620a);
    }

    public b() {
        this(null);
    }
}
