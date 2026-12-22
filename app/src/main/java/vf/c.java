package vf;

import org.bouncycastle.asn1.b0;
import org.bouncycastle.asn1.f;
import org.bouncycastle.asn1.j0;
import org.bouncycastle.asn1.s;
import org.bouncycastle.asn1.u;
import org.bouncycastle.asn1.w1;
import org.bouncycastle.asn1.y;

/* JADX INFO: loaded from: classes7.dex */
public class c extends s implements org.bouncycastle.asn1.e {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static e f47140g = org.bouncycastle.asn1.x500.style.c.INSTANCE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f47141a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f47142b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public e f47143c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public b[] f47144d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public w1 f47145e;

    public c(String str) {
        this(f47140g, str);
    }

    public static e getDefaultStyle() {
        return f47140g;
    }

    public static c getInstance(Object obj) {
        if (obj instanceof c) {
            return (c) obj;
        }
        if (obj != null) {
            return new c(b0.getInstance(obj));
        }
        return null;
    }

    public static void setDefaultStyle(e eVar) {
        if (eVar == null) {
            throw new NullPointerException("cannot set style to null");
        }
        f47140g = eVar;
    }

    @Override // org.bouncycastle.asn1.s
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c) && !(obj instanceof b0)) {
            return false;
        }
        if (toASN1Primitive().equals(((f) obj).toASN1Primitive())) {
            return true;
        }
        try {
            return this.f47143c.areEqual(this, getInstance(obj));
        } catch (Exception unused) {
            return false;
        }
    }

    public u[] getAttributeTypes() {
        int length = this.f47144d.length;
        int size = 0;
        for (int i10 = 0; i10 < length; i10++) {
            size += this.f47144d[i10].size();
        }
        u[] uVarArr = new u[size];
        int iB = 0;
        for (int i11 = 0; i11 < length; i11++) {
            iB += this.f47144d[i11].b(uVarArr, iB);
        }
        return uVarArr;
    }

    public b[] getRDNs() {
        return (b[]) this.f47144d.clone();
    }

    @Override // org.bouncycastle.asn1.s
    public int hashCode() {
        if (this.f47141a) {
            return this.f47142b;
        }
        this.f47141a = true;
        int iCalculateHashCode = this.f47143c.calculateHashCode(this);
        this.f47142b = iCalculateHashCode;
        return iCalculateHashCode;
    }

    public int size() {
        return this.f47144d.length;
    }

    @Override // org.bouncycastle.asn1.s, org.bouncycastle.asn1.f
    public y toASN1Primitive() {
        return this.f47145e;
    }

    public String toString() {
        return this.f47143c.toString(this);
    }

    public c(b0 b0Var) {
        this(f47140g, b0Var);
    }

    public static c getInstance(j0 j0Var, boolean z10) {
        return getInstance(b0.getInstance(j0Var, true));
    }

    public b[] getRDNs(u uVar) {
        int length = this.f47144d.length;
        b[] bVarArr = new b[length];
        int i10 = 0;
        int i11 = 0;
        while (true) {
            b[] bVarArr2 = this.f47144d;
            if (i10 == bVarArr2.length) {
                break;
            }
            b bVar = bVarArr2[i10];
            if (bVar.c(uVar)) {
                bVarArr[i11] = bVar;
                i11++;
            }
            i10++;
        }
        if (i11 >= length) {
            return bVarArr;
        }
        b[] bVarArr3 = new b[i11];
        System.arraycopy(bVarArr, 0, bVarArr3, 0, i11);
        return bVarArr3;
    }

    public c(e eVar, String str) {
        this(eVar.fromString(str));
        this.f47143c = eVar;
    }

    public static c getInstance(e eVar, Object obj) {
        if (obj instanceof c) {
            return new c(eVar, (c) obj);
        }
        if (obj != null) {
            return new c(eVar, b0.getInstance(obj));
        }
        return null;
    }

    public c(e eVar, b0 b0Var) {
        int size = b0Var.size();
        this.f47143c = eVar;
        this.f47144d = new b[size];
        boolean z10 = true;
        for (int i10 = 0; i10 < size; i10++) {
            f objectAt = b0Var.getObjectAt(i10);
            b bVar = b.getInstance(objectAt);
            z10 &= bVar == objectAt;
            this.f47144d[i10] = bVar;
        }
        this.f47145e = z10 ? w1.convert(b0Var) : new w1(this.f47144d);
    }

    public c(e eVar, c cVar) {
        this.f47143c = eVar;
        this.f47144d = cVar.f47144d;
        this.f47145e = cVar.f47145e;
    }

    public c(e eVar, b[] bVarArr) {
        this.f47143c = eVar;
        this.f47144d = (b[]) bVarArr.clone();
        this.f47145e = new w1(this.f47144d);
    }

    public c(b[] bVarArr) {
        this(f47140g, bVarArr);
    }
}
