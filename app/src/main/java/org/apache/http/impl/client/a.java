package org.apache.http.impl.client;

import j$.util.DesugarCollections;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.apache.http.auth.AuthenticationException;
import org.apache.http.auth.MalformedChallengeException;
import org.apache.http.util.CharArrayBuffer;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a implements ne.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final List f34564b = DesugarCollections.unmodifiableList(Arrays.asList("Negotiate", "NTLM", "Digest", "Basic"));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final org.apache.commons.logging.a f34565a = org.apache.commons.logging.h.getLog(getClass());

    public List<String> getAuthPreferences() {
        return f34564b;
    }

    @Override // ne.b
    public abstract /* synthetic */ Map getChallenges(org.apache.http.q qVar, org.apache.http.protocol.f fVar) throws MalformedChallengeException;

    @Override // ne.b
    public abstract /* synthetic */ boolean isAuthenticationRequested(org.apache.http.q qVar, org.apache.http.protocol.f fVar);

    public Map<String, org.apache.http.d> parseChallenges(org.apache.http.d[] dVarArr) throws MalformedChallengeException {
        CharArrayBuffer charArrayBuffer;
        int valuePos;
        HashMap map = new HashMap(dVarArr.length);
        for (org.apache.http.d dVar : dVarArr) {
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

    @Override // ne.b
    public me.b selectScheme(Map<String, org.apache.http.d> map, org.apache.http.q qVar, org.apache.http.protocol.f fVar) throws AuthenticationException {
        me.b authScheme;
        me.e eVar = (me.e) fVar.getAttribute(se.a.AUTHSCHEME_REGISTRY);
        jf.b.notNull(eVar, "AuthScheme registry");
        List<String> authPreferences = getAuthPreferences(qVar, fVar);
        if (authPreferences == null) {
            authPreferences = f34564b;
        }
        if (this.f34565a.isDebugEnabled()) {
            this.f34565a.debug("Authentication schemes in the order of preference: " + authPreferences);
        }
        Iterator<String> it = authPreferences.iterator();
        while (true) {
            if (!it.hasNext()) {
                authScheme = null;
                break;
            }
            String next = it.next();
            if (map.get(next.toLowerCase(Locale.ENGLISH)) != null) {
                if (this.f34565a.isDebugEnabled()) {
                    this.f34565a.debug(next + " authentication scheme selected");
                }
                try {
                    authScheme = eVar.getAuthScheme(next, qVar.getParams());
                    break;
                } catch (IllegalStateException unused) {
                    if (this.f34565a.isWarnEnabled()) {
                        this.f34565a.warn("Authentication scheme " + next + " not supported");
                    }
                }
            } else if (this.f34565a.isDebugEnabled()) {
                this.f34565a.debug("Challenge for " + next + " authentication scheme not available");
            }
        }
        if (authScheme != null) {
            return authScheme;
        }
        throw new AuthenticationException("Unable to respond to any of these challenges: " + map);
    }

    public List<String> getAuthPreferences(org.apache.http.q qVar, org.apache.http.protocol.f fVar) {
        return getAuthPreferences();
    }
}
