package al;

import java.util.Vector;
import org.spongycastle.asn1.f;
import org.spongycastle.asn1.n;

/* JADX INFO: loaded from: classes7.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f421a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Vector f422b;

    public d() {
        this(org.spongycastle.asn1.x500.style.b.INSTANCE);
    }

    public d addMultiValuedRDN(n[] nVarArr, String[] strArr) {
        int length = strArr.length;
        f[] fVarArr = new f[length];
        for (int i10 = 0; i10 != length; i10++) {
            fVarArr[i10] = this.f421a.stringToValue(nVarArr[i10], strArr[i10]);
        }
        return addMultiValuedRDN(nVarArr, fVarArr);
    }

    public d addRDN(n nVar, String str) {
        addRDN(nVar, this.f421a.stringToValue(nVar, str));
        return this;
    }

    public c build() {
        int size = this.f422b.size();
        b[] bVarArr = new b[size];
        for (int i10 = 0; i10 != size; i10++) {
            bVarArr[i10] = (b) this.f422b.elementAt(i10);
        }
        return new c(this.f421a, bVarArr);
    }

    public d(e eVar) {
        this.f422b = new Vector();
        this.f421a = eVar;
    }

    public d addRDN(n nVar, f fVar) {
        this.f422b.addElement(new b(nVar, fVar));
        return this;
    }

    public d addRDN(a aVar) {
        this.f422b.addElement(new b(aVar));
        return this;
    }

    public d addMultiValuedRDN(n[] nVarArr, f[] fVarArr) {
        a[] aVarArr = new a[nVarArr.length];
        for (int i10 = 0; i10 != nVarArr.length; i10++) {
            aVarArr[i10] = new a(nVarArr[i10], fVarArr[i10]);
        }
        return addMultiValuedRDN(aVarArr);
    }

    public d addMultiValuedRDN(a[] aVarArr) {
        this.f422b.addElement(new b(aVarArr));
        return this;
    }
}
