package org.spongycastle.asn1;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Enumeration;
import java.util.Vector;

/* JADX INFO: loaded from: classes7.dex */
public class e0 extends o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public o[] f36594b;

    public class a implements Enumeration {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f36595a = 0;

        public a() {
        }

        @Override // java.util.Enumeration
        public boolean hasMoreElements() {
            return this.f36595a < e0.this.f36594b.length;
        }

        @Override // java.util.Enumeration
        public Object nextElement() {
            o[] oVarArr = e0.this.f36594b;
            int i10 = this.f36595a;
            this.f36595a = i10 + 1;
            return oVarArr[i10];
        }
    }

    public e0(byte[] bArr) {
        super(bArr);
    }

    public static e0 f(s sVar) {
        o[] oVarArr = new o[sVar.size()];
        Enumeration objects = sVar.getObjects();
        int i10 = 0;
        while (objects.hasMoreElements()) {
            oVarArr[i10] = (o) objects.nextElement();
            i10++;
        }
        return new e0(oVarArr);
    }

    public static byte[] h(o[] oVarArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        for (int i10 = 0; i10 != oVarArr.length; i10++) {
            try {
                byteArrayOutputStream.write(((z0) oVarArr[i10]).getOctets());
            } catch (IOException e10) {
                throw new IllegalArgumentException("exception converting octets " + e10.toString());
            } catch (ClassCastException unused) {
                throw new IllegalArgumentException(oVarArr[i10].getClass().getName() + " found in input should only contain DEROctetString");
            }
        }
        return byteArrayOutputStream.toByteArray();
    }

    @Override // org.spongycastle.asn1.r
    public int b() {
        Enumeration objects = getObjects();
        int iB = 0;
        while (objects.hasMoreElements()) {
            iB += ((f) objects.nextElement()).toASN1Primitive().b();
        }
        return iB + 4;
    }

    @Override // org.spongycastle.asn1.r
    public void encode(q qVar) throws IOException {
        qVar.write(36);
        qVar.write(128);
        Enumeration objects = getObjects();
        while (objects.hasMoreElements()) {
            qVar.writeObject((f) objects.nextElement());
        }
        qVar.write(0);
        qVar.write(0);
    }

    public final Vector g() {
        Vector vector = new Vector();
        int i10 = 0;
        while (true) {
            byte[] bArr = this.f36629a;
            if (i10 >= bArr.length) {
                return vector;
            }
            int i11 = i10 + 1000;
            int length = (i11 > bArr.length ? bArr.length : i11) - i10;
            byte[] bArr2 = new byte[length];
            System.arraycopy(bArr, i10, bArr2, 0, length);
            vector.addElement(new z0(bArr2));
            i10 = i11;
        }
    }

    public Enumeration getObjects() {
        return this.f36594b == null ? g().elements() : new a();
    }

    @Override // org.spongycastle.asn1.o
    public byte[] getOctets() {
        return this.f36629a;
    }

    @Override // org.spongycastle.asn1.r
    public boolean isConstructed() {
        return true;
    }

    public e0(o[] oVarArr) {
        super(h(oVarArr));
        this.f36594b = oVarArr;
    }
}
