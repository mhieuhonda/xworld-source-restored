package org.bouncycastle.pqc.jcajce.provider.lms;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PrivateKey;
import org.bouncycastle.asn1.d0;
import org.bouncycastle.crypto.f;
import org.bouncycastle.pqc.crypto.lms.e;
import org.bouncycastle.pqc.crypto.lms.o;
import org.bouncycastle.pqc.crypto.lms.q;
import org.bouncycastle.pqc.jcajce.interfaces.LMSPrivateKey;
import qf.d;
import th.a;
import th.b;

/* JADX INFO: loaded from: classes7.dex */
public class BCLMSPrivateKey implements PrivateKey, LMSPrivateKey {
    private static final long serialVersionUID = 8568701712864512338L;
    private transient d0 attributes;
    private transient o keyParams;

    public BCLMSPrivateKey(o oVar) {
        this.keyParams = oVar;
    }

    private void init(d dVar) throws IOException {
        this.attributes = dVar.getAttributes();
        this.keyParams = (o) a.createKey(dVar);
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
        if (!(obj instanceof BCLMSPrivateKey)) {
            return false;
        }
        try {
            return org.bouncycastle.util.a.areEqual(this.keyParams.getEncoded(), ((BCLMSPrivateKey) obj).keyParams.getEncoded());
        } catch (IOException unused) {
            throw new IllegalStateException("unable to perform equals");
        }
    }

    @Override // org.bouncycastle.pqc.jcajce.interfaces.LMSPrivateKey
    public LMSPrivateKey extractKeyShard(int i10) {
        o oVar = this.keyParams;
        return oVar instanceof q ? new BCLMSPrivateKey(((q) oVar).extractKeyShard(i10)) : new BCLMSPrivateKey(((e) oVar).extractKeyShard(i10));
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "LMS";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return b.createPrivateKeyInfo(this.keyParams, this.attributes).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    @Override // org.bouncycastle.pqc.jcajce.interfaces.LMSPrivateKey
    public long getIndex() {
        if (getUsagesRemaining() == 0) {
            throw new IllegalStateException("key exhausted");
        }
        o oVar = this.keyParams;
        return oVar instanceof q ? ((q) oVar).getIndex() : ((e) oVar).getIndex();
    }

    public f getKeyParams() {
        return this.keyParams;
    }

    @Override // org.bouncycastle.pqc.jcajce.interfaces.LMSKey
    public int getLevels() {
        o oVar = this.keyParams;
        if (oVar instanceof q) {
            return 1;
        }
        return ((e) oVar).getL();
    }

    @Override // org.bouncycastle.pqc.jcajce.interfaces.LMSPrivateKey
    public long getUsagesRemaining() {
        o oVar = this.keyParams;
        return oVar instanceof q ? ((q) oVar).getUsagesRemaining() : ((e) oVar).getUsagesRemaining();
    }

    public int hashCode() {
        try {
            return org.bouncycastle.util.a.hashCode(this.keyParams.getEncoded());
        } catch (IOException unused) {
            throw new IllegalStateException("unable to calculate hashCode");
        }
    }

    public BCLMSPrivateKey(d dVar) throws IOException {
        init(dVar);
    }
}
