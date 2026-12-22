package org.bouncycastle.pqc.jcajce.provider.cmce;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PublicKey;
import ji.b;
import org.bouncycastle.pqc.crypto.cmce.h;
import org.bouncycastle.pqc.jcajce.interfaces.CMCEKey;
import org.bouncycastle.util.Strings;
import org.bouncycastle.util.a;
import th.c;
import th.d;
import wf.d0;

/* JADX INFO: loaded from: classes7.dex */
public class BCCMCEPublicKey implements PublicKey, CMCEKey {
    private static final long serialVersionUID = 1;
    private transient h params;

    public BCCMCEPublicKey(h hVar) {
        this.params = hVar;
    }

    private void init(d0 d0Var) throws IOException {
        this.params = (h) c.createKey(d0Var);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        init(d0.getInstance((byte[]) objectInputStream.readObject()));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof BCCMCEPublicKey) {
            return a.areEqual(this.params.getEncoded(), ((BCCMCEPublicKey) obj).params.getEncoded());
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return Strings.toUpperCase(this.params.getParameters().getName());
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return d.createSubjectPublicKeyInfo(this.params).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    public h getKeyParams() {
        return this.params;
    }

    @Override // org.bouncycastle.pqc.jcajce.interfaces.CMCEKey
    public b getParameterSpec() {
        return b.fromName(this.params.getParameters().getName());
    }

    public int hashCode() {
        return a.hashCode(this.params.getEncoded());
    }

    public BCCMCEPublicKey(d0 d0Var) throws IOException {
        init(d0Var);
    }
}
