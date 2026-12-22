package org.apache.http.impl.auth;

import com.google.common.net.HttpHeaders;
import java.nio.charset.Charset;
import org.apache.http.auth.AuthenticationException;
import org.apache.http.auth.ChallengeState;
import org.apache.http.auth.MalformedChallengeException;
import org.apache.http.message.BufferedHeader;
import org.apache.http.o;
import org.apache.http.util.CharArrayBuffer;

/* JADX INFO: loaded from: classes7.dex */
public class BasicScheme extends RFC2617Scheme {
    private static final long serialVersionUID = -1931571557597830536L;
    private boolean complete;

    public BasicScheme(Charset charset) {
        super(charset);
        this.complete = false;
    }

    @Override // org.apache.http.impl.auth.RFC2617Scheme, org.apache.http.impl.auth.a, me.h, me.b
    @Deprecated
    public org.apache.http.d authenticate(me.i iVar, o oVar) throws AuthenticationException {
        return authenticate(iVar, oVar, new org.apache.http.protocol.a());
    }

    @Override // org.apache.http.impl.auth.RFC2617Scheme, org.apache.http.impl.auth.a, me.h, me.b
    public String getSchemeName() {
        return "basic";
    }

    @Override // org.apache.http.impl.auth.RFC2617Scheme, org.apache.http.impl.auth.a, me.h, me.b
    public boolean isComplete() {
        return this.complete;
    }

    @Override // org.apache.http.impl.auth.RFC2617Scheme, org.apache.http.impl.auth.a, me.h, me.b
    public boolean isConnectionBased() {
        return false;
    }

    @Override // org.apache.http.impl.auth.a, me.h, me.b
    public void processChallenge(org.apache.http.d dVar) throws MalformedChallengeException {
        super.processChallenge(dVar);
        this.complete = true;
    }

    @Override // org.apache.http.impl.auth.a
    public String toString() {
        return "BASIC [complete=" + this.complete + "]";
    }

    @Override // org.apache.http.impl.auth.a, me.h
    public org.apache.http.d authenticate(me.i iVar, o oVar, org.apache.http.protocol.f fVar) throws AuthenticationException {
        jf.a.notNull(iVar, "Credentials");
        jf.a.notNull(oVar, "HTTP request");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(iVar.getUserPrincipal().getName());
        sb2.append(":");
        sb2.append(iVar.getPassword() == null ? kotlinx.serialization.json.internal.b.NULL : iVar.getPassword());
        byte[] bArrEncode = new org.apache.commons.codec.binary.a(0).encode(jf.d.getBytes(sb2.toString(), getCredentialsCharset(oVar)));
        CharArrayBuffer charArrayBuffer = new CharArrayBuffer(32);
        if (isProxy()) {
            charArrayBuffer.append(HttpHeaders.PROXY_AUTHORIZATION);
        } else {
            charArrayBuffer.append("Authorization");
        }
        charArrayBuffer.append(": Basic ");
        charArrayBuffer.append(bArrEncode, 0, bArrEncode.length);
        return new BufferedHeader(charArrayBuffer);
    }

    @Deprecated
    public BasicScheme(ChallengeState challengeState) {
        super(challengeState);
    }

    public BasicScheme() {
        this(org.apache.http.b.ASCII);
    }

    @Deprecated
    public static org.apache.http.d authenticate(me.i iVar, String str, boolean z10) {
        jf.a.notNull(iVar, "Credentials");
        jf.a.notNull(str, "charset");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(iVar.getUserPrincipal().getName());
        sb2.append(":");
        sb2.append(iVar.getPassword() == null ? kotlinx.serialization.json.internal.b.NULL : iVar.getPassword());
        byte[] bArrEncodeBase64 = org.apache.commons.codec.binary.a.encodeBase64(jf.d.getBytes(sb2.toString(), str), false);
        CharArrayBuffer charArrayBuffer = new CharArrayBuffer(32);
        if (z10) {
            charArrayBuffer.append(HttpHeaders.PROXY_AUTHORIZATION);
        } else {
            charArrayBuffer.append("Authorization");
        }
        charArrayBuffer.append(": Basic ");
        charArrayBuffer.append(bArrEncodeBase64, 0, bArrEncodeBase64.length);
        return new BufferedHeader(charArrayBuffer);
    }
}
