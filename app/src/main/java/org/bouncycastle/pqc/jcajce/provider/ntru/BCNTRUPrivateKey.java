package org.bouncycastle.pqc.jcajce.provider.ntru;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PrivateKey;
import ji.i;
import org.bouncycastle.asn1.d0;
import org.bouncycastle.pqc.jcajce.interfaces.NTRUKey;
import ph.c;
import qf.d;
import th.a;
import th.b;

/* JADX INFO: loaded from: classes7.dex */
public class BCNTRUPrivateKey implements PrivateKey, NTRUKey {
    private static final long serialVersionUID = 1;
    private transient d0 attributes;
    private transient c params;

    public BCNTRUPrivateKey(c cVar) {
        this.params = cVar;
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
        if (obj instanceof BCNTRUPrivateKey) {
            return org.bouncycastle.util.a.areEqual(this.params.getEncoded(), ((BCNTRUPrivateKey) obj).params.getEncoded());
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "NTRU";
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

    @Override // org.bouncycastle.pqc.jcajce.interfaces.NTRUKey
    public i getParameterSpec() {
        return i.fromName(this.params.getParameters().getName());
    }

    public int hashCode() {
        return org.bouncycastle.util.a.hashCode(this.params.getEncoded());
    }

    public BCNTRUPrivateKey(d dVar) throws IOException {
        init(dVar);
    }
}
