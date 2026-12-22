package org.apache.http.impl.client;

import com.google.common.net.HttpHeaders;
import java.util.Collection;
import java.util.Map;
import java.util.Queue;
import org.apache.http.HttpHost;
import org.apache.http.auth.MalformedChallengeException;

/* JADX INFO: loaded from: classes7.dex */
public class b0 extends d {
    public static final b0 INSTANCE = new b0();

    public b0() {
        super(407, HttpHeaders.PROXY_AUTHENTICATE);
    }

    @Override // org.apache.http.impl.client.d
    public Collection a(oe.a aVar) {
        return aVar.getProxyPreferredAuthSchemes();
    }

    @Override // org.apache.http.impl.client.d, ne.c
    public /* bridge */ /* synthetic */ void authFailed(HttpHost httpHost, me.b bVar, org.apache.http.protocol.f fVar) {
        super.authFailed(httpHost, bVar, fVar);
    }

    @Override // org.apache.http.impl.client.d, ne.c
    public /* bridge */ /* synthetic */ void authSucceeded(HttpHost httpHost, me.b bVar, org.apache.http.protocol.f fVar) {
        super.authSucceeded(httpHost, bVar, fVar);
    }

    @Override // org.apache.http.impl.client.d, ne.c
    public /* bridge */ /* synthetic */ Map getChallenges(HttpHost httpHost, org.apache.http.q qVar, org.apache.http.protocol.f fVar) throws MalformedChallengeException {
        return super.getChallenges(httpHost, qVar, fVar);
    }

    @Override // org.apache.http.impl.client.d, ne.c
    public /* bridge */ /* synthetic */ boolean isAuthenticationRequested(HttpHost httpHost, org.apache.http.q qVar, org.apache.http.protocol.f fVar) {
        return super.isAuthenticationRequested(httpHost, qVar, fVar);
    }

    @Override // org.apache.http.impl.client.d, ne.c
    public /* bridge */ /* synthetic */ Queue select(Map map, HttpHost httpHost, org.apache.http.q qVar, org.apache.http.protocol.f fVar) throws MalformedChallengeException {
        return super.select(map, httpHost, qVar, fVar);
    }
}
