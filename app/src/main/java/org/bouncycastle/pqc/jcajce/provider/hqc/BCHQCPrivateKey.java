package org.bouncycastle.pqc.jcajce.provider.hqc;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PrivateKey;
import ji.f;
import org.bouncycastle.asn1.d0;
import org.bouncycastle.pqc.crypto.hqc.g;
import org.bouncycastle.pqc.jcajce.interfaces.HQCKey;
import org.bouncycastle.util.Strings;
import qf.d;
import th.a;
import th.b;

/* JADX INFO: loaded from: classes7.dex */
public class BCHQCPrivateKey implements PrivateKey, HQCKey {
    private static final long serialVersionUID = 1;
    private transient d0 attributes;
    private transient g params;

    public BCHQCPrivateKey(g gVar) {
        this.params = gVar;
    }

    private void init(d dVar) throws IOException {
        this.attributes = dVar.getAttributes();
        this.params = (g) a.createKey(dVar);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        init(d.getInstance((byte[]) objectInputStream.readObject()));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof BCHQCPrivateKey) {
            return org.bouncycastle.util.a.areEqual(this.params.getEncoded(), ((BCHQCPrivateKey) obj).params.getEncoded());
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
            return b.createPrivateKeyInfo(this.params, this.attributes).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    public g getKeyParams() {
        return this.params;
    }

    @Override // org.bouncycastle.pqc.jcajce.interfaces.HQCKey
    public f getParameterSpec() {
        return f.fromName(this.params.getParameters().getName());
    }

    public int hashCode() {
        return org.bouncycastle.util.a.hashCode(this.params.getEncoded());
    }

    public BCHQCPrivateKey(d dVar) throws IOException {
        init(dVar);
    }
}
