package se;

import com.google.api.client.http.HttpMethods;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;
import org.apache.http.HttpException;
import org.apache.http.o;
import org.apache.http.p;

/* JADX INFO: loaded from: classes7.dex */
public class g implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Collection f45626a;

    public g(Collection<? extends org.apache.http.d> collection) {
        this.f45626a = collection;
    }

    @Override // org.apache.http.p
    public void process(o oVar, org.apache.http.protocol.f fVar) throws HttpException, IOException {
        jf.a.notNull(oVar, "HTTP request");
        if (oVar.getRequestLine().getMethod().equalsIgnoreCase(HttpMethods.CONNECT)) {
            return;
        }
        Collection collection = (Collection) oVar.getParams().getParameter("http.default-headers");
        if (collection == null) {
            collection = this.f45626a;
        }
        if (collection != null) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                oVar.addHeader((org.apache.http.d) it.next());
            }
        }
    }

    public g() {
        this(null);
    }
}
