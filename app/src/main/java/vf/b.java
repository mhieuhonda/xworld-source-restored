package vf;

import org.bouncycastle.asn1.d0;
import org.bouncycastle.asn1.f;
import org.bouncycastle.asn1.j0;
import org.bouncycastle.asn1.s;
import org.bouncycastle.asn1.u;
import org.bouncycastle.asn1.x1;
import org.bouncycastle.asn1.y;

/* JADX INFO: loaded from: classes7.dex */
public class b extends s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d0 f47139a;

    public b(u uVar, f fVar) {
        this(new a(uVar, fVar));
    }

    public static b getInstance(Object obj) {
        if (obj instanceof b) {
            return (b) obj;
        }
        if (obj != null) {
            return new b(d0.getInstance(obj));
        }
        return null;
    }

    public int b(u[] uVarArr, int i10) {
        int size = this.f47139a.size();
        for (int i11 = 0; i11 < size; i11++) {
            uVarArr[i10 + i11] = a.getInstance(this.f47139a.getObjectAt(i11)).getType();
        }
        return size;
    }

    public boolean c(u uVar) {
        int size = this.f47139a.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (a.getInstance(this.f47139a.getObjectAt(i10)).getType().equals((y) uVar)) {
                return true;
            }
        }
        return false;
    }

    public a getFirst() {
        if (this.f47139a.size() == 0) {
            return null;
        }
        return a.getInstance(this.f47139a.getObjectAt(0));
    }

    public a[] getTypesAndValues() {
        int size = this.f47139a.size();
        a[] aVarArr = new a[size];
        for (int i10 = 0; i10 != size; i10++) {
            aVarArr[i10] = a.getInstance(this.f47139a.getObjectAt(i10));
        }
        return aVarArr;
    }

    public boolean isMultiValued() {
        return this.f47139a.size() > 1;
    }

    public int size() {
        return this.f47139a.size();
    }

    @Override // org.bouncycastle.asn1.s, org.bouncycastle.asn1.f
    public y toASN1Primitive() {
        return this.f47139a;
    }

    public b(d0 d0Var) {
        this.f47139a = d0Var;
    }

    public static b getInstance(j0 j0Var, boolean z10) {
        return new b(d0.getInstance(j0Var, z10));
    }

    public b(a aVar) {
        this.f47139a = new x1(aVar);
    }

    public b(a[] aVarArr) {
        this.f47139a = new x1(aVarArr);
    }
}
