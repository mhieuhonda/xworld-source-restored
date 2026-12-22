package org.apache.http.impl.auth;

import com.google.common.net.HttpHeaders;
import org.apache.http.auth.AuthenticationException;
import org.apache.http.auth.InvalidCredentialsException;
import org.apache.http.auth.MalformedChallengeException;
import org.apache.http.auth.NTCredentials;
import org.apache.http.message.BufferedHeader;
import org.apache.http.o;
import org.apache.http.util.CharArrayBuffer;

/* JADX INFO: loaded from: classes7.dex */
public class NTLMScheme extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f34541a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public State f34542b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f34543c;

    public enum State {
        UNINITIATED,
        CHALLENGE_RECEIVED,
        MSG_TYPE1_GENERATED,
        MSG_TYPE2_RECEVIED,
        MSG_TYPE3_GENERATED,
        FAILED
    }

    public NTLMScheme(h hVar) {
        jf.a.notNull(hVar, "NTLM engine");
        this.f34541a = hVar;
        this.f34542b = State.UNINITIATED;
        this.f34543c = null;
    }

    @Override // org.apache.http.impl.auth.a, me.h, me.b
    public org.apache.http.d authenticate(me.i iVar, o oVar) throws AuthenticationException {
        String strGenerateType3Msg;
        try {
            NTCredentials nTCredentials = (NTCredentials) iVar;
            State state = this.f34542b;
            if (state == State.FAILED) {
                throw new AuthenticationException("NTLM authentication failed");
            }
            if (state == State.CHALLENGE_RECEIVED) {
                strGenerateType3Msg = this.f34541a.generateType1Msg(nTCredentials.getDomain(), nTCredentials.getWorkstation());
                this.f34542b = State.MSG_TYPE1_GENERATED;
            } else {
                if (state != State.MSG_TYPE2_RECEVIED) {
                    throw new AuthenticationException("Unexpected state: " + this.f34542b);
                }
                strGenerateType3Msg = this.f34541a.generateType3Msg(nTCredentials.getUserName(), nTCredentials.getPassword(), nTCredentials.getDomain(), nTCredentials.getWorkstation(), this.f34543c);
                this.f34542b = State.MSG_TYPE3_GENERATED;
            }
            CharArrayBuffer charArrayBuffer = new CharArrayBuffer(32);
            if (isProxy()) {
                charArrayBuffer.append(HttpHeaders.PROXY_AUTHORIZATION);
            } else {
                charArrayBuffer.append("Authorization");
            }
            charArrayBuffer.append(": NTLM ");
            charArrayBuffer.append(strGenerateType3Msg);
            return new BufferedHeader(charArrayBuffer);
        } catch (ClassCastException unused) {
            throw new InvalidCredentialsException("Credentials cannot be used for NTLM authentication: " + iVar.getClass().getName());
        }
    }

    @Override // org.apache.http.impl.auth.a, me.h, me.b
    public String getParameter(String str) {
        return null;
    }

    @Override // org.apache.http.impl.auth.a, me.h, me.b
    public String getRealm() {
        return null;
    }

    @Override // org.apache.http.impl.auth.a, me.h, me.b
    public String getSchemeName() {
        return "ntlm";
    }

    @Override // org.apache.http.impl.auth.a, me.h, me.b
    public boolean isComplete() {
        State state = this.f34542b;
        return state == State.MSG_TYPE3_GENERATED || state == State.FAILED;
    }

    @Override // org.apache.http.impl.auth.a, me.h, me.b
    public boolean isConnectionBased() {
        return true;
    }

    @Override // org.apache.http.impl.auth.a
    public void parseChallenge(CharArrayBuffer charArrayBuffer, int i10, int i11) throws MalformedChallengeException {
        String strSubstringTrimmed = charArrayBuffer.substringTrimmed(i10, i11);
        this.f34543c = strSubstringTrimmed;
        if (strSubstringTrimmed.isEmpty()) {
            if (this.f34542b == State.UNINITIATED) {
                this.f34542b = State.CHALLENGE_RECEIVED;
                return;
            } else {
                this.f34542b = State.FAILED;
                return;
            }
        }
        State state = this.f34542b;
        State state2 = State.MSG_TYPE1_GENERATED;
        if (state.compareTo(state2) < 0) {
            this.f34542b = State.FAILED;
            throw new MalformedChallengeException("Out of sequence NTLM response message");
        }
        if (this.f34542b == state2) {
            this.f34542b = State.MSG_TYPE2_RECEVIED;
        }
    }

    public NTLMScheme() {
        this(new NTLMEngineImpl());
    }
}
