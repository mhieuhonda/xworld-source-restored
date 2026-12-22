package xe;

import org.apache.http.HttpException;
import org.apache.http.HttpHost;
import org.apache.http.o;
import org.apache.http.protocol.f;

/* JADX INFO: loaded from: classes7.dex */
public interface c {
    org.apache.http.conn.routing.a determineRoute(HttpHost httpHost, o oVar, f fVar) throws HttpException;
}
