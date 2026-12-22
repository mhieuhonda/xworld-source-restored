package org.spongycastle.asn1;

import java.io.IOException;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.Vector;
import org.spongycastle.util.a;

/* JADX INFO: loaded from: classes7.dex */
public abstract class s extends r implements org.spongycastle.util.g {
    protected Vector seq;

    public class a implements t {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f36642a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f36643b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ s f36644c;

        public a(s sVar) {
            this.f36644c = sVar;
            this.f36642a = s.this.size();
        }

        @Override // org.spongycastle.asn1.t, org.spongycastle.asn1.u1
        public r getLoadedObject() {
            return this.f36644c;
        }

        @Override // org.spongycastle.asn1.t
        public f readObject() throws IOException {
            int i10 = this.f36643b;
            if (i10 == this.f36642a) {
                return null;
            }
            s sVar = s.this;
            this.f36643b = i10 + 1;
            f objectAt = sVar.getObjectAt(i10);
            return objectAt instanceof s ? ((s) objectAt).parser() : objectAt instanceof u ? ((u) objectAt).parser() : objectAt;
        }

        @Override // org.spongycastle.asn1.t, org.spongycastle.asn1.f
        public r toASN1Primitive() {
            return this.f36644c;
        }
    }

    public s() {
        this.seq = new Vector();
    }

    public static s getInstance(Object obj) {
        if (obj == null || (obj instanceof s)) {
            return (s) obj;
        }
        if (obj instanceof t) {
            return getInstance(((t) obj).toASN1Primitive());
        }
        if (obj instanceof byte[]) {
            try {
                return getInstance(r.fromByteArray((byte[]) obj));
            } catch (IOException e10) {
                throw new IllegalArgumentException("failed to construct sequence from byte[]: " + e10.getMessage());
            }
        }
        if (obj instanceof f) {
            r aSN1Primitive = ((f) obj).toASN1Primitive();
            if (aSN1Primitive instanceof s) {
                return (s) aSN1Primitive;
            }
        }
        throw new IllegalArgumentException("unknown object in getInstance: " + obj.getClass().getName());
    }

    @Override // org.spongycastle.asn1.r
    public boolean asn1Equals(r rVar) {
        if (!(rVar instanceof s)) {
            return false;
        }
        s sVar = (s) rVar;
        if (size() != sVar.size()) {
            return false;
        }
        Enumeration objects = getObjects();
        Enumeration objects2 = sVar.getObjects();
        while (objects.hasMoreElements()) {
            f fVarE = e(objects);
            f fVarE2 = e(objects2);
            r aSN1Primitive = fVarE.toASN1Primitive();
            r aSN1Primitive2 = fVarE2.toASN1Primitive();
            if (aSN1Primitive != aSN1Primitive2 && !aSN1Primitive.equals(aSN1Primitive2)) {
                return false;
            }
        }
        return true;
    }

    @Override // org.spongycastle.asn1.r
    public r c() {
        d1 d1Var = new d1();
        d1Var.seq = this.seq;
        return d1Var;
    }

    @Override // org.spongycastle.asn1.r
    public r d() {
        q1 q1Var = new q1();
        q1Var.seq = this.seq;
        return q1Var;
    }

    public final f e(Enumeration enumeration) {
        return (f) enumeration.nextElement();
    }

    public f getObjectAt(int i10) {
        return (f) this.seq.elementAt(i10);
    }

    public Enumeration getObjects() {
        return this.seq.elements();
    }

    @Override // org.spongycastle.asn1.r, org.spongycastle.asn1.m
    public int hashCode() {
        Enumeration objects = getObjects();
        int size = size();
        while (objects.hasMoreElements()) {
            size = (size * 17) ^ e(objects).hashCode();
        }
        return size;
    }

    @Override // org.spongycastle.asn1.r
    public boolean isConstructed() {
        return true;
    }

    @Override // org.spongycastle.util.g, java.lang.Iterable
    public Iterator<f> iterator() {
        return new a.C0519a(toArray());
    }

    public t parser() {
        return new a(this);
    }

    public int size() {
        return this.seq.size();
    }

    public f[] toArray() {
        f[] fVarArr = new f[size()];
        for (int i10 = 0; i10 != size(); i10++) {
            fVarArr[i10] = getObjectAt(i10);
        }
        return fVarArr;
    }

    public String toString() {
        return this.seq.toString();
    }

    public s(f fVar) {
        Vector vector = new Vector();
        this.seq = vector;
        vector.addElement(fVar);
    }

    public s(g gVar) {
        this.seq = new Vector();
        for (int i10 = 0; i10 != gVar.size(); i10++) {
            this.seq.addElement(gVar.get(i10));
        }
    }

    public s(f[] fVarArr) {
        this.seq = new Vector();
        for (int i10 = 0; i10 != fVarArr.length; i10++) {
            this.seq.addElement(fVarArr[i10]);
        }
    }

    public static s getInstance(y yVar, boolean z10) {
        if (z10) {
            if (yVar.isExplicit()) {
                return getInstance(yVar.getObject().toASN1Primitive());
            }
            throw new IllegalArgumentException("object implicit - explicit expected.");
        }
        if (yVar.isExplicit()) {
            if (yVar instanceof k0) {
                return new g0(yVar.getObject());
            }
            return new q1(yVar.getObject());
        }
        if (yVar.getObject() instanceof s) {
            return (s) yVar.getObject();
        }
        throw new IllegalArgumentException("unknown object in getInstance: " + yVar.getClass().getName());
    }
}
