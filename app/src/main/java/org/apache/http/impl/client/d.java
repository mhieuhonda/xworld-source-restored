package org.apache.http.impl.client;

import j$.util.DesugarCollections;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Queue;
import org.apache.http.HttpHost;
import org.apache.http.auth.MalformedChallengeException;
import org.apache.http.util.CharArrayBuffer;

/* JADX INFO: loaded from: classes7.dex */
public abstract class d implements ne.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final List f34570d = DesugarCollections.unmodifiableList(Arrays.asList("Negotiate", "Kerberos", "NTLM", "CredSSP", "Digest", "Basic"));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final org.apache.commons.logging.a f34571a = org.apache.commons.logging.h.getLog(getClass());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f34572b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f34573c;

    public d(int i10, String str) {
        this.f34572b = i10;
        this.f34573c = str;
    }

    public abstract Collection a(oe.a aVar);

    @Override // ne.c
    public void authFailed(HttpHost httpHost, me.b bVar, org.apache.http.protocol.f fVar) {
        jf.a.notNull(httpHost, "Host");
        jf.a.notNull(fVar, "HTTP context");
        ne.a authCache = se.a.adapt(fVar).getAuthCache();
        if (authCache != null) {
            if (this.f34571a.isDebugEnabled()) {
                this.f34571a.debug("Clearing cached auth scheme for " + httpHost);
            }
            authCache.remove(httpHost);
        }
    }

    @Override // ne.c
    public void authSucceeded(HttpHost httpHost, me.b bVar, org.apache.http.protocol.f fVar) {
        jf.a.notNull(httpHost, "Host");
        jf.a.notNull(bVar, "Auth scheme");
        jf.a.notNull(fVar, "HTTP context");
        se.a aVarAdapt = se.a.adapt(fVar);
        if (isCachable(bVar)) {
            ne.a authCache = aVarAdapt.getAuthCache();
            if (authCache == null) {
                authCache = new e();
                aVarAdapt.setAuthCache(authCache);
            }
            if (this.f34571a.isDebugEnabled()) {
                this.f34571a.debug("Caching '" + bVar.getSchemeName() + "' auth scheme for " + httpHost);
            }
            authCache.put(httpHost, bVar);
        }
    }

    @Override // ne.c
    public Map<String, org.apache.http.d> getChallenges(HttpHost httpHost, org.apache.http.q qVar, org.apache.http.protocol.f fVar) throws MalformedChallengeException {
        CharArrayBuffer charArrayBuffer;
        int valuePos;
        jf.a.notNull(qVar, "HTTP response");
        org.apache.http.d[] headers = qVar.getHeaders(this.f34573c);
        HashMap map = new HashMap(headers.length);
        for (org.apache.http.d dVar : headers) {
            if (dVar instanceof org.apache.http.c) {
                org.apache.http.c cVar = (org.apache.http.c) dVar;
                charArrayBuffer = cVar.getBuffer();
                valuePos = cVar.getValuePos();
            } else {
                String value = dVar.getValue();
                if (value == null) {
                    throw new MalformedChallengeException("Header value is null");
                }
                charArrayBuffer = new CharArrayBuffer(value.length());
                charArrayBuffer.append(value);
                valuePos = 0;
            }
            while (valuePos < charArrayBuffer.length() && org.apache.http.protocol.e.isWhitespace(charArrayBuffer.charAt(valuePos))) {
                valuePos++;
            }
            int i10 = valuePos;
            while (i10 < charArrayBuffer.length() && !org.apache.http.protocol.e.isWhitespace(charArrayBuffer.charAt(i10))) {
                i10++;
            }
            map.put(charArrayBuffer.substring(valuePos, i10).toLowerCase(Locale.ROOT), dVar);
        }
        return map;
    }

    @Override // ne.c
    public boolean isAuthenticationRequested(HttpHost httpHost, org.apache.http.q qVar, org.apache.http.protocol.f fVar) {
        jf.a.notNull(qVar, "HTTP response");
        return qVar.getStatusLine().getStatusCode() == this.f34572b;
    }

    public boolean isCachable(me.b bVar) {
        if (bVar == null || !bVar.isComplete()) {
            return false;
        }
        return bVar.getSchemeName().equalsIgnoreCase("Basic");
    }

    @Override // ne.c
    public Queue<me.a> select(Map<String, org.apache.http.d> map, HttpHost httpHost, org.apache.http.q qVar, org.apache.http.protocol.f fVar) throws MalformedChallengeException {
        jf.a.notNull(map, "Map of auth challenges");
        jf.a.notNull(httpHost, "Host");
        jf.a.notNull(qVar, "HTTP response");
        jf.a.notNull(fVar, "HTTP context");
        se.a aVarAdapt = se.a.adapt(fVar);
        LinkedList linkedList = new LinkedList();
        ve.b authSchemeRegistry = aVarAdapt.getAuthSchemeRegistry();
        if (authSchemeRegistry == null) {
            this.f34571a.debug("Auth scheme registry not set in the context");
            return linkedList;
        }
        ne.g credentialsProvider = aVarAdapt.getCredentialsProvider();
        if (credentialsProvider == null) {
            this.f34571a.debug("Credentials provider not set in the context");
            return linkedList;
        }
        Collection<String> collectionA = a(aVarAdapt.getRequestConfig());
        if (collectionA == null) {
            collectionA = f34570d;
        }
        if (this.f34571a.isDebugEnabled()) {
            this.f34571a.debug("Authentication schemes in the order of preference: " + collectionA);
        }
        for (String str : collectionA) {
            org.apache.http.d dVar = map.get(str.toLowerCase(Locale.ROOT));
            if (dVar != null) {
                me.d dVar2 = (me.d) authSchemeRegistry.lookup(str);
                if (dVar2 != null) {
                    me.b bVarCreate = dVar2.create(fVar);
                    bVarCreate.processChallenge(dVar);
                    me.i credentials = credentialsProvider.getCredentials(new me.f(httpHost, bVarCreate.getRealm(), bVarCreate.getSchemeName()));
                    if (credentials != null) {
                        linkedList.add(new me.a(bVarCreate, credentials));
                    }
                } else if (this.f34571a.isWarnEnabled()) {
                    this.f34571a.warn("Authentication scheme " + str + " not supported");
                }
            } else if (this.f34571a.isDebugEnabled()) {
                this.f34571a.debug("Challenge for " + str + " authentication scheme not available");
            }
        }
        return linkedList;
    }
}
