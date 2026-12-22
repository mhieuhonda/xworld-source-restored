package org.apache.http.impl.auth;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.apache.http.auth.AuthenticationException;
import org.apache.http.auth.ChallengeState;
import org.apache.http.auth.MalformedChallengeException;
import org.apache.http.message.q;
import org.apache.http.o;
import org.apache.http.util.CharArrayBuffer;

/* JADX INFO: loaded from: classes7.dex */
public abstract class RFC2617Scheme extends a implements Serializable {
    private static final long serialVersionUID = -2845454858205884623L;
    private transient Charset credentialsCharset;
    private final Map<String, String> params;

    @Deprecated
    public RFC2617Scheme(ChallengeState challengeState) {
        super(challengeState);
        this.params = new HashMap();
        this.credentialsCharset = org.apache.http.b.ASCII;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        Charset charset = jf.c.get(objectInputStream.readUTF());
        this.credentialsCharset = charset;
        if (charset == null) {
            this.credentialsCharset = org.apache.http.b.ASCII;
        }
        this.challengeState = (ChallengeState) objectInputStream.readObject();
    }

    private void readObjectNoData() throws ObjectStreamException {
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeUTF(this.credentialsCharset.name());
        objectOutputStream.writeObject(this.challengeState);
    }

    @Override // org.apache.http.impl.auth.a, me.h, me.b
    @Deprecated
    public abstract /* synthetic */ org.apache.http.d authenticate(me.i iVar, o oVar) throws AuthenticationException;

    public Charset getCredentialsCharset() {
        Charset charset = this.credentialsCharset;
        return charset != null ? charset : org.apache.http.b.ASCII;
    }

    @Override // org.apache.http.impl.auth.a, me.h, me.b
    public String getParameter(String str) {
        if (str == null) {
            return null;
        }
        return this.params.get(str.toLowerCase(Locale.ROOT));
    }

    public Map<String, String> getParameters() {
        return this.params;
    }

    @Override // org.apache.http.impl.auth.a, me.h, me.b
    public String getRealm() {
        return getParameter("realm");
    }

    @Override // org.apache.http.impl.auth.a, me.h, me.b
    public abstract /* synthetic */ String getSchemeName();

    @Override // org.apache.http.impl.auth.a, me.h, me.b
    public abstract /* synthetic */ boolean isComplete();

    @Override // org.apache.http.impl.auth.a, me.h, me.b
    public abstract /* synthetic */ boolean isConnectionBased();

    @Override // org.apache.http.impl.auth.a
    public void parseChallenge(CharArrayBuffer charArrayBuffer, int i10, int i11) throws MalformedChallengeException {
        org.apache.http.e[] elements = org.apache.http.message.f.INSTANCE.parseElements(charArrayBuffer, new q(i10, charArrayBuffer.length()));
        this.params.clear();
        for (org.apache.http.e eVar : elements) {
            this.params.put(eVar.getName().toLowerCase(Locale.ROOT), eVar.getValue());
        }
    }

    public String getCredentialsCharset(o oVar) {
        String str = (String) oVar.getParams().getParameter("http.auth.credential-charset");
        return str == null ? getCredentialsCharset().name() : str;
    }

    public RFC2617Scheme(Charset charset) {
        this.params = new HashMap();
        this.credentialsCharset = charset == null ? org.apache.http.b.ASCII : charset;
    }

    public RFC2617Scheme() {
        this(org.apache.http.b.ASCII);
    }
}
