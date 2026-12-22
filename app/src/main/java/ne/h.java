package ne;

import java.io.IOException;
import org.apache.http.HttpHost;
import qe.q;

/* JADX INFO: loaded from: classes7.dex */
public interface h {
    <T> T execute(HttpHost httpHost, org.apache.http.o oVar, m mVar) throws IOException;

    <T> T execute(HttpHost httpHost, org.apache.http.o oVar, m mVar, org.apache.http.protocol.f fVar) throws IOException;

    <T> T execute(q qVar, m mVar) throws IOException;

    <T> T execute(q qVar, m mVar, org.apache.http.protocol.f fVar) throws IOException;

    org.apache.http.q execute(HttpHost httpHost, org.apache.http.o oVar) throws IOException;

    org.apache.http.q execute(HttpHost httpHost, org.apache.http.o oVar, org.apache.http.protocol.f fVar) throws IOException;

    org.apache.http.q execute(q qVar) throws IOException;

    org.apache.http.q execute(q qVar, org.apache.http.protocol.f fVar) throws IOException;

    @Deprecated
    org.apache.http.conn.b getConnectionManager();

    @Deprecated
    ff.d getParams();
}
