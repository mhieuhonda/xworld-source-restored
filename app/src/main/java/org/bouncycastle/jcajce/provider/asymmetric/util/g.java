package org.bouncycastle.jcajce.provider.asymmetric.util;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;
import org.bouncycastle.asn1.o;
import org.bouncycastle.asn1.u;
import org.bouncycastle.asn1.x;
import org.bouncycastle.asn1.y;

/* JADX INFO: loaded from: classes7.dex */
public class g implements ch.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Hashtable f35371a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Vector f35372b;

    public g() {
        this(new Hashtable(), new Vector());
    }

    @Override // ch.f
    public org.bouncycastle.asn1.f getBagAttribute(u uVar) {
        return (org.bouncycastle.asn1.f) this.f35371a.get(uVar);
    }

    @Override // ch.f
    public Enumeration getBagAttributeKeys() {
        return this.f35372b.elements();
    }

    public void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        Object object = objectInputStream.readObject();
        if (object instanceof Hashtable) {
            this.f35371a = (Hashtable) object;
            this.f35372b = (Vector) objectInputStream.readObject();
        } else {
            o oVar = new o((byte[]) object);
            while (true) {
                u uVar = (u) oVar.readObject();
                if (uVar == null) {
                    return;
                } else {
                    setBagAttribute(uVar, oVar.readObject());
                }
            }
        }
    }

    @Override // ch.f
    public void setBagAttribute(u uVar, org.bouncycastle.asn1.f fVar) {
        if (this.f35371a.containsKey(uVar)) {
            this.f35371a.put(uVar, fVar);
        } else {
            this.f35371a.put(uVar, fVar);
            this.f35372b.addElement(uVar);
        }
    }

    public void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        Object byteArray;
        if (this.f35372b.size() == 0) {
            objectOutputStream.writeObject(new Hashtable());
            byteArray = new Vector();
        } else {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            x xVarCreate = x.create(byteArrayOutputStream);
            Enumeration bagAttributeKeys = getBagAttributeKeys();
            while (bagAttributeKeys.hasMoreElements()) {
                u uVar = u.getInstance(bagAttributeKeys.nextElement());
                xVarCreate.writeObject((y) uVar);
                xVarCreate.writeObject((org.bouncycastle.asn1.f) this.f35371a.get(uVar));
            }
            byteArray = byteArrayOutputStream.toByteArray();
        }
        objectOutputStream.writeObject(byteArray);
    }

    public g(Hashtable hashtable, Vector vector) {
        this.f35371a = hashtable;
        this.f35372b = vector;
    }
}
