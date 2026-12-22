package org.bouncycastle.pqc.jcajce.provider.picnic;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PrivateKey;
import ji.j;
import org.bouncycastle.asn1.d0;
import org.bouncycastle.pqc.jcajce.interfaces.PicnicKey;
import qf.d;
import rh.c;
import th.a;
import th.b;

/* JADX INFO: loaded from: classes7.dex */
public class BCPicnicPrivateKey implements PrivateKey, PicnicKey {
    private static final long serialVersionUID = 1;
    private transient d0 attributes;
    private transient c params;

    public BCPicnicPrivateKey(d dVar) throws IOException {
        init(dVar);
    }

    private void init(d dVar) throws IOException {
        this.attributes = dVar.getAttributes();
        this.params = (c) a.createKey(dVar);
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
        if (obj instanceof BCPicnicPrivateKey) {
            return org.bouncycastle.util.a.areEqual(this.params.getEncoded(), ((BCPicnicPrivateKey) obj).params.getEncoded());
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "Picnic";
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

    public c getKeyParams() {
        return this.params;
    }

    @Override // org.bouncycastle.pqc.jcajce.interfaces.PicnicKey
    public j getParameterSpec() {
        return j.fromName(this.params.getParameters().getName());
    }

    public int hashCode() {
        return org.bouncycastle.util.a.hashCode(this.params.getEncoded());
    }

    public BCPicnicPrivateKey(c cVar) {
        this.params = cVar;
    }
}
