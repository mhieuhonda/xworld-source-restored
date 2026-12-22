package vf;

import java.util.Vector;
import org.bouncycastle.asn1.f;
import org.bouncycastle.asn1.u;

/* JADX INFO: loaded from: classes7.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f47146a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Vector f47147b;

    public d() {
        this(org.bouncycastle.asn1.x500.style.c.INSTANCE);
    }

    public d addMultiValuedRDN(u[] uVarArr, String[] strArr) {
        int length = strArr.length;
        f[] fVarArr = new f[length];
        for (int i10 = 0; i10 != length; i10++) {
            fVarArr[i10] = this.f47146a.stringToValue(uVarArr[i10], strArr[i10]);
        }
        return addMultiValuedRDN(uVarArr, fVarArr);
    }

    public d addRDN(u uVar, String str) {
        addRDN(uVar, this.f47146a.stringToValue(uVar, str));
        return this;
    }

    public c build() {
        int size = this.f47147b.size();
        b[] bVarArr = new b[size];
        for (int i10 = 0; i10 != size; i10++) {
            bVarArr[i10] = (b) this.f47147b.elementAt(i10);
        }
        return new c(this.f47146a, bVarArr);
    }

    public d(e eVar) {
        this.f47147b = new Vector();
        this.f47146a = eVar;
    }

    public d addMultiValuedRDN(u[] uVarArr, f[] fVarArr) {
        a[] aVarArr = new a[uVarArr.length];
        for (int i10 = 0; i10 != uVarArr.length; i10++) {
            aVarArr[i10] = new a(uVarArr[i10], fVarArr[i10]);
        }
        return addMultiValuedRDN(aVarArr);
    }

    public d addRDN(u uVar, f fVar) {
        this.f47147b.addElement(new b(uVar, fVar));
        return this;
    }

    public d addMultiValuedRDN(a[] aVarArr) {
        this.f47147b.addElement(new b(aVarArr));
        return this;
    }

    public d addRDN(a aVar) {
        this.f47147b.addElement(new b(aVar));
        return this;
    }
}
