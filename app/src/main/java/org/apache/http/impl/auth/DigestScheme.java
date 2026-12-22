package org.apache.http.impl.auth;

import com.facebook.share.internal.ShareConstants;
import com.google.common.base.Ascii;
import com.google.common.net.HttpHeaders;
import java.io.IOException;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Formatter;
import java.util.HashSet;
import java.util.Locale;
import java.util.StringTokenizer;
import org.apache.http.auth.AuthenticationException;
import org.apache.http.auth.ChallengeState;
import org.apache.http.auth.MalformedChallengeException;
import org.apache.http.l;
import org.apache.http.message.BasicNameValuePair;
import org.apache.http.message.BufferedHeader;
import org.apache.http.o;
import org.apache.http.t;
import org.apache.http.util.CharArrayBuffer;

/* JADX INFO: loaded from: classes7.dex */
public class DigestScheme extends RFC2617Scheme {
    private static final char[] HEXADECIMAL = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    private static final int QOP_AUTH = 2;
    private static final int QOP_AUTH_INT = 1;
    private static final int QOP_MISSING = 0;
    private static final int QOP_UNKNOWN = -1;
    private static final long serialVersionUID = 3883908186234566916L;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    private String f34517a1;

    /* JADX INFO: renamed from: a2, reason: collision with root package name */
    private String f34518a2;
    private String cnonce;
    private boolean complete;
    private String lastNonce;
    private long nounceCount;

    public DigestScheme(Charset charset) {
        super(charset);
        this.complete = false;
    }

    public static String createCnonce() {
        byte[] bArr = new byte[8];
        new SecureRandom().nextBytes(bArr);
        return encode(bArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private org.apache.http.d createDigestHeader(me.i iVar, o oVar) throws AuthenticationException {
        String str;
        int i10;
        byte b10;
        String str2;
        String str3;
        byte b11;
        int i11;
        String string;
        String str4;
        String parameter = getParameter(ShareConstants.MEDIA_URI);
        String parameter2 = getParameter("realm");
        String parameter3 = getParameter("nonce");
        String parameter4 = getParameter("opaque");
        String parameter5 = getParameter("methodname");
        String parameter6 = getParameter("algorithm");
        if (parameter6 == null) {
            parameter6 = "MD5";
        }
        HashSet hashSet = new HashSet(8);
        String parameter7 = getParameter("qop");
        if (parameter7 != null) {
            i10 = 0;
            str = "qop";
            for (StringTokenizer stringTokenizer = new StringTokenizer(parameter7, ","); stringTokenizer.hasMoreTokens(); stringTokenizer = stringTokenizer) {
                hashSet.add(stringTokenizer.nextToken().trim().toLowerCase(Locale.ROOT));
            }
            b10 = ((oVar instanceof l) && hashSet.contains("auth-int")) ? (byte) 1 : hashSet.contains("auth") ? (byte) 2 : (byte) -1;
        } else {
            str = "qop";
            i10 = 0;
            b10 = 0;
        }
        if (b10 == -1) {
            throw new AuthenticationException("None of the qop methods is supported: " + parameter7);
        }
        String parameter8 = getParameter("charset");
        if (parameter8 == null) {
            parameter8 = "ISO-8859-1";
        }
        String str5 = parameter6.equalsIgnoreCase("MD5-sess") ? "MD5" : parameter6;
        try {
            MessageDigest messageDigestCreateMessageDigest = createMessageDigest(str5);
            String name = iVar.getUserPrincipal().getName();
            String password = iVar.getPassword();
            if (parameter3.equals(this.lastNonce)) {
                this.nounceCount++;
            } else {
                this.nounceCount = 1L;
                this.cnonce = null;
                this.lastNonce = parameter3;
            }
            StringBuilder sb2 = new StringBuilder(256);
            Formatter formatter = new Formatter(sb2, Locale.US);
            Object[] objArr = new Object[1];
            objArr[i10] = Long.valueOf(this.nounceCount);
            formatter.format("%08x", objArr);
            formatter.close();
            String string2 = sb2.toString();
            if (this.cnonce == null) {
                this.cnonce = createCnonce();
            }
            this.f34517a1 = null;
            this.f34518a2 = null;
            if (parameter6.equalsIgnoreCase("MD5-sess")) {
                int i12 = i10;
                sb2.setLength(i12);
                sb2.append(name);
                sb2.append(kotlinx.serialization.json.internal.b.COLON);
                sb2.append(parameter2);
                sb2.append(kotlinx.serialization.json.internal.b.COLON);
                sb2.append(password);
                String strEncode = encode(messageDigestCreateMessageDigest.digest(jf.d.getBytes(sb2.toString(), parameter8)));
                sb2.setLength(i12);
                sb2.append(strEncode);
                sb2.append(kotlinx.serialization.json.internal.b.COLON);
                sb2.append(parameter3);
                sb2.append(kotlinx.serialization.json.internal.b.COLON);
                sb2.append(this.cnonce);
                this.f34517a1 = sb2.toString();
            } else {
                sb2.setLength(i10);
                sb2.append(name);
                sb2.append(kotlinx.serialization.json.internal.b.COLON);
                sb2.append(parameter2);
                sb2.append(kotlinx.serialization.json.internal.b.COLON);
                sb2.append(password);
                this.f34517a1 = sb2.toString();
            }
            String strEncode2 = encode(messageDigestCreateMessageDigest.digest(jf.d.getBytes(this.f34517a1, parameter8)));
            if (b10 == 2) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(parameter5);
                sb3.append(kotlinx.serialization.json.internal.b.COLON);
                str2 = parameter;
                sb3.append(str2);
                this.f34518a2 = sb3.toString();
                str3 = "auth";
            } else {
                str2 = parameter;
                if (b10 == 1) {
                    org.apache.http.k entity = oVar instanceof l ? ((l) oVar).getEntity() : null;
                    if (entity == null || entity.isRepeatable()) {
                        str3 = "auth";
                        e eVar = new e(messageDigestCreateMessageDigest);
                        if (entity != null) {
                            try {
                                entity.writeTo(eVar);
                            } catch (IOException e10) {
                                throw new AuthenticationException("I/O error reading entity content", e10);
                            }
                        }
                        eVar.close();
                        this.f34518a2 = parameter5 + kotlinx.serialization.json.internal.b.COLON + str2 + kotlinx.serialization.json.internal.b.COLON + encode(eVar.getDigest());
                        b11 = b10;
                    } else {
                        str3 = "auth";
                        if (!hashSet.contains(str3)) {
                            throw new AuthenticationException("Qop auth-int cannot be used with a non-repeatable entity");
                        }
                        this.f34518a2 = parameter5 + kotlinx.serialization.json.internal.b.COLON + str2;
                        b11 = 2;
                    }
                    b10 = b11;
                } else {
                    str3 = "auth";
                    this.f34518a2 = parameter5 + kotlinx.serialization.json.internal.b.COLON + str2;
                }
            }
            String strEncode3 = encode(messageDigestCreateMessageDigest.digest(jf.d.getBytes(this.f34518a2, parameter8)));
            if (b10 == 0) {
                i11 = 0;
                sb2.setLength(0);
                sb2.append(strEncode2);
                sb2.append(kotlinx.serialization.json.internal.b.COLON);
                sb2.append(parameter3);
                sb2.append(kotlinx.serialization.json.internal.b.COLON);
                sb2.append(strEncode3);
                string = sb2.toString();
            } else {
                i11 = 0;
                sb2.setLength(0);
                sb2.append(strEncode2);
                sb2.append(kotlinx.serialization.json.internal.b.COLON);
                sb2.append(parameter3);
                sb2.append(kotlinx.serialization.json.internal.b.COLON);
                sb2.append(string2);
                sb2.append(kotlinx.serialization.json.internal.b.COLON);
                sb2.append(this.cnonce);
                sb2.append(kotlinx.serialization.json.internal.b.COLON);
                sb2.append(b10 == 1 ? "auth-int" : str3);
                sb2.append(kotlinx.serialization.json.internal.b.COLON);
                sb2.append(strEncode3);
                string = sb2.toString();
            }
            String strEncode4 = encode(messageDigestCreateMessageDigest.digest(jf.d.getAsciiBytes(string)));
            CharArrayBuffer charArrayBuffer = new CharArrayBuffer(128);
            if (isProxy()) {
                charArrayBuffer.append(HttpHeaders.PROXY_AUTHORIZATION);
            } else {
                charArrayBuffer.append("Authorization");
            }
            charArrayBuffer.append(": Digest ");
            ArrayList arrayList = new ArrayList(20);
            arrayList.add(new BasicNameValuePair("username", name));
            arrayList.add(new BasicNameValuePair("realm", parameter2));
            arrayList.add(new BasicNameValuePair("nonce", parameter3));
            arrayList.add(new BasicNameValuePair(ShareConstants.MEDIA_URI, str2));
            arrayList.add(new BasicNameValuePair("response", strEncode4));
            if (b10 != 0) {
                str4 = str;
                arrayList.add(new BasicNameValuePair(str4, b10 == 1 ? "auth-int" : str3));
                arrayList.add(new BasicNameValuePair("nc", string2));
                arrayList.add(new BasicNameValuePair("cnonce", this.cnonce));
            } else {
                str4 = str;
            }
            arrayList.add(new BasicNameValuePair("algorithm", parameter6));
            if (parameter4 != null) {
                arrayList.add(new BasicNameValuePair("opaque", parameter4));
            }
            for (int i13 = i11; i13 < arrayList.size(); i13++) {
                t tVar = (BasicNameValuePair) arrayList.get(i13);
                if (i13 > 0) {
                    charArrayBuffer.append(", ");
                }
                String name2 = tVar.getName();
                org.apache.http.message.e.INSTANCE.formatNameValuePair(charArrayBuffer, tVar, (("nc".equals(name2) || str4.equals(name2) || "algorithm".equals(name2)) ? 1 : i11) ^ 1);
            }
            return new BufferedHeader(charArrayBuffer);
        } catch (UnsupportedDigestAlgorithmException unused) {
            throw new AuthenticationException("Unsuppported digest algorithm: " + str5);
        }
    }

    private static MessageDigest createMessageDigest(String str) throws UnsupportedDigestAlgorithmException {
        try {
            return MessageDigest.getInstance(str);
        } catch (Exception unused) {
            throw new UnsupportedDigestAlgorithmException("Unsupported algorithm in HTTP Digest authentication: " + str);
        }
    }

    public static String encode(byte[] bArr) {
        int length = bArr.length;
        char[] cArr = new char[length * 2];
        for (int i10 = 0; i10 < length; i10++) {
            byte b10 = bArr[i10];
            int i11 = b10 & Ascii.SI;
            int i12 = i10 * 2;
            char[] cArr2 = HEXADECIMAL;
            cArr[i12] = cArr2[(b10 & 240) >> 4];
            cArr[i12 + 1] = cArr2[i11];
        }
        return new String(cArr);
    }

    @Override // org.apache.http.impl.auth.RFC2617Scheme, org.apache.http.impl.auth.a, me.h, me.b
    @Deprecated
    public org.apache.http.d authenticate(me.i iVar, o oVar) throws AuthenticationException {
        return authenticate(iVar, oVar, new org.apache.http.protocol.a());
    }

    public String getA1() {
        return this.f34517a1;
    }

    public String getA2() {
        return this.f34518a2;
    }

    public String getCnonce() {
        return this.cnonce;
    }

    @Override // org.apache.http.impl.auth.RFC2617Scheme, org.apache.http.impl.auth.a, me.h, me.b
    public String getSchemeName() {
        return "digest";
    }

    @Override // org.apache.http.impl.auth.RFC2617Scheme, org.apache.http.impl.auth.a, me.h, me.b
    public boolean isComplete() {
        if ("true".equalsIgnoreCase(getParameter("stale"))) {
            return false;
        }
        return this.complete;
    }

    @Override // org.apache.http.impl.auth.RFC2617Scheme, org.apache.http.impl.auth.a, me.h, me.b
    public boolean isConnectionBased() {
        return false;
    }

    public void overrideParamter(String str, String str2) {
        getParameters().put(str, str2);
    }

    @Override // org.apache.http.impl.auth.a, me.h, me.b
    public void processChallenge(org.apache.http.d dVar) throws MalformedChallengeException {
        super.processChallenge(dVar);
        this.complete = true;
        if (getParameters().isEmpty()) {
            throw new MalformedChallengeException("Authentication challenge is empty");
        }
    }

    @Override // org.apache.http.impl.auth.a
    public String toString() {
        return "DIGEST [complete=" + this.complete + ", nonce=" + this.lastNonce + ", nc=" + this.nounceCount + "]";
    }

    @Override // org.apache.http.impl.auth.a, me.h
    public org.apache.http.d authenticate(me.i iVar, o oVar, org.apache.http.protocol.f fVar) throws AuthenticationException {
        jf.a.notNull(iVar, "Credentials");
        jf.a.notNull(oVar, "HTTP request");
        if (getParameter("realm") == null) {
            throw new AuthenticationException("missing realm in challenge");
        }
        if (getParameter("nonce") == null) {
            throw new AuthenticationException("missing nonce in challenge");
        }
        getParameters().put("methodname", oVar.getRequestLine().getMethod());
        getParameters().put(ShareConstants.MEDIA_URI, oVar.getRequestLine().getUri());
        if (getParameter("charset") == null) {
            getParameters().put("charset", getCredentialsCharset(oVar));
        }
        return createDigestHeader(iVar, oVar);
    }

    @Deprecated
    public DigestScheme(ChallengeState challengeState) {
        super(challengeState);
    }

    public DigestScheme() {
        this(org.apache.http.b.ASCII);
    }
}
