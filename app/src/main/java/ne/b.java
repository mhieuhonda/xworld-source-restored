package ne;

import java.util.Map;
import org.apache.http.auth.AuthenticationException;
import org.apache.http.auth.MalformedChallengeException;
import org.apache.http.q;

/* JADX INFO: loaded from: classes7.dex */
public interface b {
    Map<String, org.apache.http.d> getChallenges(q qVar, org.apache.http.protocol.f fVar) throws MalformedChallengeException;

    boolean isAuthenticationRequested(q qVar, org.apache.http.protocol.f fVar);

    me.b selectScheme(Map<String, org.apache.http.d> map, q qVar, org.apache.http.protocol.f fVar) throws AuthenticationException;
}
