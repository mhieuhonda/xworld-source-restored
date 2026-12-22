package org.bouncycastle.pqc.jcajce.provider.bike;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PrivateKey;
import jh.d;
import org.bouncycastle.asn1.d0;
import org.bouncycastle.pqc.jcajce.interfaces.BIKEKey;
import org.bouncycastle.util.Strings;
import th.a;
import th.b;

/* JADX INFO: loaded from: classes7.dex */
public class BCBIKEPrivateKey implements PrivateKey, BIKEKey {
    private static final long serialVersionUID = 1;
    private transient d0 attributes;
    private transient d params;

    public BCBIKEPrivateKey(d dVar) {
        this.params = dVar;
    }

    private void init(qf.d dVar) throws IOException {
        this.attributes = dVar.getAttributes();
        this.params = (d) a.createKey(dVar);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        init(qf.d.getInstance((byte[]) objectInputStream.readObject()));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof BCBIKEPrivateKey) {
            return org.bouncycastle.util.a.areEqual(this.params.getEncoded(), ((BCBIKEPrivateKey) obj).params.getEncoded());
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

    public d getKeyParams() {
        return this.params;
    }

    @Override // org.bouncycastle.pqc.jcajce.interfaces.BIKEKey
    public ji.a getParameterSpec() {
        return ji.a.fromName(this.params.getParameters().getName());
    }

    public int hashCode() {
        return org.bouncycastle.util.a.hashCode(this.params.getEncoded());
    }

    public BCBIKEPrivateKey(qf.d dVar) throws IOException {
        init(dVar);
    }
}
