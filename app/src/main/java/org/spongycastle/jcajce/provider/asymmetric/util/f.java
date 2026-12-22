package org.spongycastle.jcajce.provider.asymmetric.util;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;
import org.spongycastle.asn1.j;
import org.spongycastle.asn1.n;
import org.spongycastle.asn1.q;

/* JADX INFO: loaded from: classes7.dex */
public class f implements rl.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Hashtable f36873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Vector f36874b;

    public f(Hashtable hashtable, Vector vector) {
        this.f36873a = hashtable;
        this.f36874b = vector;
    }

    @Override // rl.f
    public org.spongycastle.asn1.f getBagAttribute(n nVar) {
        return (org.spongycastle.asn1.f) this.f36873a.get(nVar);
    }

    @Override // rl.f
    public Enumeration getBagAttributeKeys() {
        return this.f36874b.elements();
    }

    public void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        Object object = objectInputStream.readObject();
        if (object instanceof Hashtable) {
            this.f36873a = (Hashtable) object;
            this.f36874b = (Vector) objectInputStream.readObject();
        } else {
            j jVar = new j((byte[]) object);
            while (true) {
                n nVar = (n) jVar.readObject();
                if (nVar == null) {
                    return;
                } else {
                    setBagAttribute(nVar, jVar.readObject());
                }
            }
        }
    }

    @Override // rl.f
    public void setBagAttribute(n nVar, org.spongycastle.asn1.f fVar) {
        if (this.f36873a.containsKey(nVar)) {
            this.f36873a.put(nVar, fVar);
        } else {
            this.f36873a.put(nVar, fVar);
            this.f36874b.addElement(nVar);
        }
    }

    public void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        if (this.f36874b.size() == 0) {
            objectOutputStream.writeObject(new Hashtable());
            objectOutputStream.writeObject(new Vector());
            return;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        q qVar = new q(byteArrayOutputStream);
        Enumeration bagAttributeKeys = getBagAttributeKeys();
        while (bagAttributeKeys.hasMoreElements()) {
            n nVar = (n) bagAttributeKeys.nextElement();
            qVar.writeObject(nVar);
            qVar.writeObject((org.spongycastle.asn1.f) this.f36873a.get(nVar));
        }
        objectOutputStream.writeObject(byteArrayOutputStream.toByteArray());
    }

    public f() {
        this(new Hashtable(), new Vector());
    }
}
