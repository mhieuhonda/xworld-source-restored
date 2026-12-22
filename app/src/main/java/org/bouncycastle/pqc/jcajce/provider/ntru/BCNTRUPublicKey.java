package org.bouncycastle.pqc.jcajce.provider.ntru;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PublicKey;
import ji.i;
import org.bouncycastle.pqc.jcajce.interfaces.NTRUKey;
import org.bouncycastle.util.a;
import ph.d;
import th.c;
import wf.d0;

/* JADX INFO: loaded from: classes7.dex */
public class BCNTRUPublicKey implements PublicKey, NTRUKey {
    private static final long serialVersionUID = 1;
    private transient d params;

    public BCNTRUPublicKey(d dVar) {
        this.params = dVar;
    }

    private void init(d0 d0Var) throws IOException {
        this.params = (d) c.createKey(d0Var);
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
        if (obj instanceof BCNTRUPublicKey) {
            return a.areEqual(this.params.getEncoded(), ((BCNTRUPublicKey) obj).params.getEncoded());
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
            return th.d.createSubjectPublicKeyInfo(this.params).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    public d getKeyParams() {
        return this.params;
    }

    @Override // org.bouncycastle.pqc.jcajce.interfaces.NTRUKey
    public i getParameterSpec() {
        return i.fromName(this.params.getParameters().getName());
    }

    public int hashCode() {
        return a.hashCode(this.params.getEncoded());
    }

    public BCNTRUPublicKey(d0 d0Var) throws IOException {
        init(d0Var);
    }
}
