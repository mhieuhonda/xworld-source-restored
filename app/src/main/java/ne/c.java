package ne;

import java.util.Map;
import java.util.Queue;
import org.apache.http.HttpHost;
import org.apache.http.auth.MalformedChallengeException;
import org.apache.http.q;

/* JADX INFO: loaded from: classes7.dex */
public interface c {
    void authFailed(HttpHost httpHost, me.b bVar, org.apache.http.protocol.f fVar);

    void authSucceeded(HttpHost httpHost, me.b bVar, org.apache.http.protocol.f fVar);

    Map<String, org.apache.http.d> getChallenges(HttpHost httpHost, q qVar, org.apache.http.protocol.f fVar) throws MalformedChallengeException;

    boolean isAuthenticationRequested(HttpHost httpHost, q qVar, org.apache.http.protocol.f fVar);

    Queue<me.a> select(Map<String, org.apache.http.d> map, HttpHost httpHost, q qVar, org.apache.http.protocol.f fVar) throws MalformedChallengeException;
}
