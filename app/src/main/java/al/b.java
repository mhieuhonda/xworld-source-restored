package al;

import org.spongycastle.asn1.d1;
import org.spongycastle.asn1.f;
import org.spongycastle.asn1.f1;
import org.spongycastle.asn1.g;
import org.spongycastle.asn1.m;
import org.spongycastle.asn1.n;
import org.spongycastle.asn1.r;
import org.spongycastle.asn1.u;

/* JADX INFO: loaded from: classes7.dex */
public class b extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public u f415a;

    public b(u uVar) {
        this.f415a = uVar;
    }

    public static b getInstance(Object obj) {
        if (obj instanceof b) {
            return (b) obj;
        }
        if (obj != null) {
            return new b(u.getInstance(obj));
        }
        return null;
    }

    public a getFirst() {
        if (this.f415a.size() == 0) {
            return null;
        }
        return a.getInstance(this.f415a.getObjectAt(0));
    }

    public a[] getTypesAndValues() {
        int size = this.f415a.size();
        a[] aVarArr = new a[size];
        for (int i10 = 0; i10 != size; i10++) {
            aVarArr[i10] = a.getInstance(this.f415a.getObjectAt(i10));
        }
        return aVarArr;
    }

    public boolean isMultiValued() {
        return this.f415a.size() > 1;
    }

    public int size() {
        return this.f415a.size();
    }

    @Override // org.spongycastle.asn1.m, org.spongycastle.asn1.f
    public r toASN1Primitive() {
        return this.f415a;
    }

    public b(n nVar, f fVar) {
        g gVar = new g();
        gVar.add(nVar);
        gVar.add(fVar);
        this.f415a = new f1(new d1(gVar));
    }

    public b(a aVar) {
        this.f415a = new f1(aVar);
    }

    public b(a[] aVarArr) {
        this.f415a = new f1(aVarArr);
    }
}
