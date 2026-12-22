package org.bouncycastle.asn1;

import java.io.IOException;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.NoSuchElementException;
import okhttp3.internal.url._UrlKt;
import org.bouncycastle.util.a;

/* JADX INFO: loaded from: classes7.dex */
public abstract class b0 extends y implements org.bouncycastle.util.j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p0 f34967b = new a(b0.class, 16);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f[] f34968a;

    public class a extends p0 {
        public a(Class cls, int i10) {
            super(cls, i10);
        }

        @Override // org.bouncycastle.asn1.p0
        public y c(b0 b0Var) {
            return b0Var;
        }
    }

    public class b implements Enumeration {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f34969a = 0;

        public b() {
        }

        @Override // java.util.Enumeration
        public boolean hasMoreElements() {
            return this.f34969a < b0.this.f34968a.length;
        }

        @Override // java.util.Enumeration
        public Object nextElement() {
            int i10 = this.f34969a;
            f[] fVarArr = b0.this.f34968a;
            if (i10 >= fVarArr.length) {
                throw new NoSuchElementException();
            }
            this.f34969a = i10 + 1;
            return fVarArr[i10];
        }
    }

    public class c implements c0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f34971a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f34972b;

        public c(int i10) {
            this.f34972b = i10;
        }

        @Override // org.bouncycastle.asn1.c0, org.bouncycastle.asn1.r2
        public y getLoadedObject() {
            return b0.this;
        }

        @Override // org.bouncycastle.asn1.c0
        public f readObject() throws IOException {
            int i10 = this.f34972b;
            int i11 = this.f34971a;
            if (i10 == i11) {
                return null;
            }
            f[] fVarArr = b0.this.f34968a;
            this.f34971a = i11 + 1;
            f fVar = fVarArr[i11];
            return fVar instanceof b0 ? ((b0) fVar).parser() : fVar instanceof d0 ? ((d0) fVar).parser() : fVar;
        }

        @Override // org.bouncycastle.asn1.c0, org.bouncycastle.asn1.f
        public y toASN1Primitive() {
            return b0.this;
        }
    }

    public b0() {
        this.f34968a = g.f34995d;
    }

    public static b0 getInstance(Object obj) {
        if (obj == null || (obj instanceof b0)) {
            return (b0) obj;
        }
        if (obj instanceof f) {
            y aSN1Primitive = ((f) obj).toASN1Primitive();
            if (aSN1Primitive instanceof b0) {
                return (b0) aSN1Primitive;
            }
        } else if (obj instanceof byte[]) {
            try {
                return (b0) f34967b.b((byte[]) obj);
            } catch (IOException e10) {
                throw new IllegalArgumentException("failed to construct sequence from byte[]: " + e10.getMessage());
            }
        }
        throw new IllegalArgumentException("unknown object in getInstance: " + obj.getClass().getName());
    }

    @Override // org.bouncycastle.asn1.y
    public boolean b(y yVar) {
        if (!(yVar instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) yVar;
        int size = size();
        if (b0Var.size() != size) {
            return false;
        }
        for (int i10 = 0; i10 < size; i10++) {
            y aSN1Primitive = this.f34968a[i10].toASN1Primitive();
            y aSN1Primitive2 = b0Var.f34968a[i10].toASN1Primitive();
            if (aSN1Primitive != aSN1Primitive2 && !aSN1Primitive.b(aSN1Primitive2)) {
                return false;
            }
        }
        return true;
    }

    @Override // org.bouncycastle.asn1.y
    public boolean d() {
        return true;
    }

    @Override // org.bouncycastle.asn1.y
    public y f() {
        return new w1(this.f34968a, false);
    }

    @Override // org.bouncycastle.asn1.y
    public y g() {
        return new k2(this.f34968a, false);
    }

    public f getObjectAt(int i10) {
        return this.f34968a[i10];
    }

    public Enumeration getObjects() {
        return new b();
    }

    public org.bouncycastle.asn1.b[] h() {
        int size = size();
        org.bouncycastle.asn1.b[] bVarArr = new org.bouncycastle.asn1.b[size];
        for (int i10 = 0; i10 < size; i10++) {
            bVarArr[i10] = org.bouncycastle.asn1.b.getInstance(this.f34968a[i10]);
        }
        return bVarArr;
    }

    @Override // org.bouncycastle.asn1.y, org.bouncycastle.asn1.s
    public int hashCode() {
        int length = this.f34968a.length;
        int iHashCode = length + 1;
        while (true) {
            length--;
            if (length < 0) {
                return iHashCode;
            }
            iHashCode = (iHashCode * androidx.constraintlayout.core.widgets.i.OPTIMIZATION_STANDARD) ^ this.f34968a[length].toASN1Primitive().hashCode();
        }
    }

    public v[] i() {
        int size = size();
        v[] vVarArr = new v[size];
        for (int i10 = 0; i10 < size; i10++) {
            vVarArr[i10] = v.getInstance(this.f34968a[i10]);
        }
        return vVarArr;
    }

    @Override // org.bouncycastle.util.j, java.lang.Iterable
    public Iterator<f> iterator() {
        return new a.C0509a(this.f34968a);
    }

    public abstract org.bouncycastle.asn1.b j();

    public abstract i k();

    public abstract v l();

    public abstract d0 m();

    public f[] n() {
        return this.f34968a;
    }

    public c0 parser() {
        return new c(size());
    }

    public int size() {
        return this.f34968a.length;
    }

    public f[] toArray() {
        return g.a(this.f34968a);
    }

    public String toString() {
        int size = size();
        if (size == 0) {
            return _UrlKt.PATH_SEGMENT_ENCODE_SET_URI;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(kotlinx.serialization.json.internal.b.BEGIN_LIST);
        int i10 = 0;
        while (true) {
            stringBuffer.append(this.f34968a[i10]);
            i10++;
            if (i10 >= size) {
                stringBuffer.append(kotlinx.serialization.json.internal.b.END_LIST);
                return stringBuffer.toString();
            }
            stringBuffer.append(", ");
        }
    }

    public b0(f fVar) {
        if (fVar == null) {
            throw new NullPointerException("'element' cannot be null");
        }
        this.f34968a = new f[]{fVar};
    }

    public static b0 getInstance(j0 j0Var, boolean z10) {
        return (b0) f34967b.e(j0Var, z10);
    }

    public b0(g gVar) {
        if (gVar == null) {
            throw new NullPointerException("'elementVector' cannot be null");
        }
        this.f34968a = gVar.e();
    }

    public b0(f[] fVarArr) {
        if (org.bouncycastle.util.a.isNullOrContainsNull(fVarArr)) {
            throw new NullPointerException("'elements' cannot be null, or contain null");
        }
        this.f34968a = g.a(fVarArr);
    }

    public b0(f[] fVarArr, boolean z10) {
        this.f34968a = z10 ? g.a(fVarArr) : fVarArr;
    }
}
