package org.spongycastle.asn1;

import java.io.IOException;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.Vector;
import org.spongycastle.util.a;

/* JADX INFO: loaded from: classes7.dex */
public abstract class u extends r implements org.spongycastle.util.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Vector f36653a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f36654b;

    public class a implements v {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f36655a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f36656b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ u f36657c;

        public a(u uVar) {
            this.f36657c = uVar;
            this.f36655a = u.this.size();
        }

        @Override // org.spongycastle.asn1.v, org.spongycastle.asn1.u1
        public r getLoadedObject() {
            return this.f36657c;
        }

        @Override // org.spongycastle.asn1.v
        public f readObject() throws IOException {
            int i10 = this.f36656b;
            if (i10 == this.f36655a) {
                return null;
            }
            u uVar = u.this;
            this.f36656b = i10 + 1;
            f objectAt = uVar.getObjectAt(i10);
            return objectAt instanceof s ? ((s) objectAt).parser() : objectAt instanceof u ? ((u) objectAt).parser() : objectAt;
        }

        @Override // org.spongycastle.asn1.v, org.spongycastle.asn1.f
        public r toASN1Primitive() {
            return this.f36657c;
        }
    }

    public u() {
        this.f36653a = new Vector();
        this.f36654b = false;
    }

    private f f(Enumeration enumeration) {
        f fVar = (f) enumeration.nextElement();
        return fVar == null ? x0.INSTANCE : fVar;
    }

    public static u getInstance(Object obj) {
        if (obj == null || (obj instanceof u)) {
            return (u) obj;
        }
        if (obj instanceof v) {
            return getInstance(((v) obj).toASN1Primitive());
        }
        if (obj instanceof byte[]) {
            try {
                return getInstance(r.fromByteArray((byte[]) obj));
            } catch (IOException e10) {
                throw new IllegalArgumentException("failed to construct set from byte[]: " + e10.getMessage());
            }
        }
        if (obj instanceof f) {
            r aSN1Primitive = ((f) obj).toASN1Primitive();
            if (aSN1Primitive instanceof u) {
                return (u) aSN1Primitive;
            }
        }
        throw new IllegalArgumentException("unknown object in getInstance: " + obj.getClass().getName());
    }

    @Override // org.spongycastle.asn1.r
    public boolean asn1Equals(r rVar) {
        if (!(rVar instanceof u)) {
            return false;
        }
        u uVar = (u) rVar;
        if (size() != uVar.size()) {
            return false;
        }
        Enumeration objects = getObjects();
        Enumeration objects2 = uVar.getObjects();
        while (objects.hasMoreElements()) {
            f fVarF = f(objects);
            f fVarF2 = f(objects2);
            r aSN1Primitive = fVarF.toASN1Primitive();
            r aSN1Primitive2 = fVarF2.toASN1Primitive();
            if (aSN1Primitive != aSN1Primitive2 && !aSN1Primitive.equals(aSN1Primitive2)) {
                return false;
            }
        }
        return true;
    }

    @Override // org.spongycastle.asn1.r
    public r c() {
        if (this.f36654b) {
            f1 f1Var = new f1();
            f1Var.f36653a = this.f36653a;
            return f1Var;
        }
        Vector vector = new Vector();
        for (int i10 = 0; i10 != this.f36653a.size(); i10++) {
            vector.addElement(this.f36653a.elementAt(i10));
        }
        f1 f1Var2 = new f1();
        f1Var2.f36653a = vector;
        f1Var2.sort();
        return f1Var2;
    }

    @Override // org.spongycastle.asn1.r
    public r d() {
        r1 r1Var = new r1();
        r1Var.f36653a = this.f36653a;
        return r1Var;
    }

    public final byte[] e(f fVar) {
        try {
            return fVar.toASN1Primitive().getEncoded("DER");
        } catch (IOException unused) {
            throw new IllegalArgumentException("cannot encode object added to SET");
        }
    }

    public final boolean g(byte[] bArr, byte[] bArr2) {
        int iMin = Math.min(bArr.length, bArr2.length);
        for (int i10 = 0; i10 != iMin; i10++) {
            byte b10 = bArr[i10];
            byte b11 = bArr2[i10];
            if (b10 != b11) {
                return (b10 & 255) < (b11 & 255);
            }
        }
        return iMin == bArr.length;
    }

    public f getObjectAt(int i10) {
        return (f) this.f36653a.elementAt(i10);
    }

    public Enumeration getObjects() {
        return this.f36653a.elements();
    }

    @Override // org.spongycastle.asn1.r, org.spongycastle.asn1.m
    public int hashCode() {
        Enumeration objects = getObjects();
        int size = size();
        while (objects.hasMoreElements()) {
            size = (size * 17) ^ f(objects).hashCode();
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

    public v parser() {
        return new a(this);
    }

    public int size() {
        return this.f36653a.size();
    }

    public void sort() {
        if (this.f36654b) {
            return;
        }
        this.f36654b = true;
        if (this.f36653a.size() > 1) {
            int size = this.f36653a.size() - 1;
            boolean z10 = true;
            while (z10) {
                int i10 = 0;
                byte[] bArrE = e((f) this.f36653a.elementAt(0));
                z10 = false;
                int i11 = 0;
                while (i11 != size) {
                    int i12 = i11 + 1;
                    byte[] bArrE2 = e((f) this.f36653a.elementAt(i12));
                    if (g(bArrE, bArrE2)) {
                        bArrE = bArrE2;
                    } else {
                        Object objElementAt = this.f36653a.elementAt(i11);
                        Vector vector = this.f36653a;
                        vector.setElementAt(vector.elementAt(i12), i11);
                        this.f36653a.setElementAt(objElementAt, i12);
                        z10 = true;
                        i10 = i11;
                    }
                    i11 = i12;
                }
                size = i10;
            }
        }
    }

    public f[] toArray() {
        f[] fVarArr = new f[size()];
        for (int i10 = 0; i10 != size(); i10++) {
            fVarArr[i10] = getObjectAt(i10);
        }
        return fVarArr;
    }

    public String toString() {
        return this.f36653a.toString();
    }

    public u(f fVar) {
        Vector vector = new Vector();
        this.f36653a = vector;
        this.f36654b = false;
        vector.addElement(fVar);
    }

    public u(g gVar, boolean z10) {
        this.f36653a = new Vector();
        this.f36654b = false;
        for (int i10 = 0; i10 != gVar.size(); i10++) {
            this.f36653a.addElement(gVar.get(i10));
        }
        if (z10) {
            sort();
        }
    }

    public static u getInstance(y yVar, boolean z10) {
        if (z10) {
            if (yVar.isExplicit()) {
                return (u) yVar.getObject();
            }
            throw new IllegalArgumentException("object implicit - explicit expected.");
        }
        if (yVar.isExplicit()) {
            if (yVar instanceof k0) {
                return new i0(yVar.getObject());
            }
            return new r1(yVar.getObject());
        }
        if (yVar.getObject() instanceof u) {
            return (u) yVar.getObject();
        }
        if (yVar.getObject() instanceof s) {
            s sVar = (s) yVar.getObject();
            if (yVar instanceof k0) {
                return new i0(sVar.toArray());
            }
            return new r1(sVar.toArray());
        }
        throw new IllegalArgumentException("unknown object in getInstance: " + yVar.getClass().getName());
    }

    public u(f[] fVarArr, boolean z10) {
        this.f36653a = new Vector();
        this.f36654b = false;
        for (int i10 = 0; i10 != fVarArr.length; i10++) {
            this.f36653a.addElement(fVarArr[i10]);
        }
        if (z10) {
            sort();
        }
    }
}
