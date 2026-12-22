package org.apache.http.impl.auth;

import com.google.common.net.HttpHeaders;
import java.util.Locale;
import org.apache.http.auth.AuthenticationException;
import org.apache.http.auth.ChallengeState;
import org.apache.http.auth.MalformedChallengeException;
import org.apache.http.o;
import org.apache.http.util.CharArrayBuffer;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a implements me.h {
    protected ChallengeState challengeState;

    @Deprecated
    public a(ChallengeState challengeState) {
        this.challengeState = challengeState;
    }

    @Override // me.h, me.b
    @Deprecated
    public abstract /* synthetic */ org.apache.http.d authenticate(me.i iVar, o oVar) throws AuthenticationException;

    @Override // me.h
    public org.apache.http.d authenticate(me.i iVar, o oVar, org.apache.http.protocol.f fVar) throws AuthenticationException {
        return authenticate(iVar, oVar);
    }

    public ChallengeState getChallengeState() {
        return this.challengeState;
    }

    @Override // me.h, me.b
    public abstract /* synthetic */ String getParameter(String str);

    @Override // me.h, me.b
    public abstract /* synthetic */ String getRealm();

    @Override // me.h, me.b
    public abstract /* synthetic */ String getSchemeName();

    @Override // me.h, me.b
    public abstract /* synthetic */ boolean isComplete();

    @Override // me.h, me.b
    public abstract /* synthetic */ boolean isConnectionBased();

    public boolean isProxy() {
        ChallengeState challengeState = this.challengeState;
        return challengeState != null && challengeState == ChallengeState.PROXY;
    }

    public abstract void parseChallenge(CharArrayBuffer charArrayBuffer, int i10, int i11) throws MalformedChallengeException;

    @Override // me.h, me.b
    public void processChallenge(org.apache.http.d dVar) throws MalformedChallengeException {
        CharArrayBuffer charArrayBuffer;
        int valuePos;
        jf.a.notNull(dVar, "Header");
        String name = dVar.getName();
        if (name.equalsIgnoreCase(HttpHeaders.WWW_AUTHENTICATE)) {
            this.challengeState = ChallengeState.TARGET;
        } else {
            if (!name.equalsIgnoreCase(HttpHeaders.PROXY_AUTHENTICATE)) {
                throw new MalformedChallengeException("Unexpected header name: " + name);
            }
            this.challengeState = ChallengeState.PROXY;
        }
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
        String strSubstring = charArrayBuffer.substring(valuePos, i10);
        if (strSubstring.equalsIgnoreCase(getSchemeName())) {
            parseChallenge(charArrayBuffer, i10, charArrayBuffer.length());
            return;
        }
        throw new MalformedChallengeException("Invalid scheme identifier: " + strSubstring);
    }

    public String toString() {
        String schemeName = getSchemeName();
        return schemeName != null ? schemeName.toUpperCase(Locale.ROOT) : super.toString();
    }

    public a() {
    }
}
