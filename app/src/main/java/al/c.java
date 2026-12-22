package al;

import java.util.Enumeration;
import org.spongycastle.asn1.d1;
import org.spongycastle.asn1.f;
import org.spongycastle.asn1.m;
import org.spongycastle.asn1.n;
import org.spongycastle.asn1.r;
import org.spongycastle.asn1.s;
import org.spongycastle.asn1.y;

/* JADX INFO: loaded from: classes7.dex */
public class c extends m implements org.spongycastle.asn1.e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static e f416e = org.spongycastle.asn1.x500.style.b.INSTANCE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f417a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f418b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public e f419c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public b[] f420d;

    public c(e eVar, c cVar) {
        this.f420d = cVar.f420d;
        this.f419c = eVar;
    }

    public static e getDefaultStyle() {
        return f416e;
    }

    public static c getInstance(y yVar, boolean z10) {
        return getInstance(s.getInstance(yVar, true));
    }

    public static void setDefaultStyle(e eVar) {
        if (eVar == null) {
            throw new NullPointerException("cannot set style to null");
        }
        f416e = eVar;
    }

    @Override // org.spongycastle.asn1.m
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c) && !(obj instanceof s)) {
            return false;
        }
        if (toASN1Primitive().equals(((f) obj).toASN1Primitive())) {
            return true;
        }
        try {
            return this.f419c.areEqual(this, new c(s.getInstance(((f) obj).toASN1Primitive())));
        } catch (Exception unused) {
            return false;
        }
    }

    public n[] getAttributeTypes() {
        int i10 = 0;
        int size = 0;
        while (true) {
            b[] bVarArr = this.f420d;
            if (i10 == bVarArr.length) {
                break;
            }
            size += bVarArr[i10].size();
            i10++;
        }
        n[] nVarArr = new n[size];
        int i11 = 0;
        int i12 = 0;
        while (true) {
            b[] bVarArr2 = this.f420d;
            if (i11 == bVarArr2.length) {
                return nVarArr;
            }
            b bVar = bVarArr2[i11];
            if (bVar.isMultiValued()) {
                a[] typesAndValues = bVar.getTypesAndValues();
                int i13 = 0;
                while (i13 != typesAndValues.length) {
                    nVarArr[i12] = typesAndValues[i13].getType();
                    i13++;
                    i12++;
                }
            } else if (bVar.size() != 0) {
                nVarArr[i12] = bVar.getFirst().getType();
                i12++;
            }
            i11++;
        }
    }

    public b[] getRDNs() {
        b[] bVarArr = this.f420d;
        int length = bVarArr.length;
        b[] bVarArr2 = new b[length];
        System.arraycopy(bVarArr, 0, bVarArr2, 0, length);
        return bVarArr2;
    }

    @Override // org.spongycastle.asn1.m
    public int hashCode() {
        if (this.f417a) {
            return this.f418b;
        }
        this.f417a = true;
        int iCalculateHashCode = this.f419c.calculateHashCode(this);
        this.f418b = iCalculateHashCode;
        return iCalculateHashCode;
    }

    @Override // org.spongycastle.asn1.m, org.spongycastle.asn1.f
    public r toASN1Primitive() {
        return new d1(this.f420d);
    }

    public String toString() {
        return this.f419c.toString(this);
    }

    public static c getInstance(Object obj) {
        if (obj instanceof c) {
            return (c) obj;
        }
        if (obj != null) {
            return new c(s.getInstance(obj));
        }
        return null;
    }

    public b[] getRDNs(n nVar) {
        int i10;
        b[] bVarArr = new b[this.f420d.length];
        int i11 = 0;
        int i12 = 0;
        while (true) {
            b[] bVarArr2 = this.f420d;
            if (i11 != bVarArr2.length) {
                b bVar = bVarArr2[i11];
                if (bVar.isMultiValued()) {
                    a[] typesAndValues = bVar.getTypesAndValues();
                    for (int i13 = 0; i13 != typesAndValues.length; i13++) {
                        if (typesAndValues[i13].getType().equals(nVar)) {
                            i10 = i12 + 1;
                            bVarArr[i12] = bVar;
                            i12 = i10;
                            break;
                        }
                    }
                } else if (bVar.getFirst().getType().equals(nVar)) {
                    i10 = i12 + 1;
                    bVarArr[i12] = bVar;
                    i12 = i10;
                    break;
                    break;
                }
                i11++;
            } else {
                b[] bVarArr3 = new b[i12];
                System.arraycopy(bVarArr, 0, bVarArr3, 0, i12);
                return bVarArr3;
            }
        }
    }

    public c(s sVar) {
        this(f416e, sVar);
    }

    public c(e eVar, s sVar) {
        this.f419c = eVar;
        this.f420d = new b[sVar.size()];
        Enumeration objects = sVar.getObjects();
        int i10 = 0;
        while (objects.hasMoreElements()) {
            this.f420d[i10] = b.getInstance(objects.nextElement());
            i10++;
        }
    }

    public static c getInstance(e eVar, Object obj) {
        if (obj instanceof c) {
            return new c(eVar, (c) obj);
        }
        if (obj != null) {
            return new c(eVar, s.getInstance(obj));
        }
        return null;
    }

    public c(b[] bVarArr) {
        this(f416e, bVarArr);
    }

    public c(e eVar, b[] bVarArr) {
        this.f420d = bVarArr;
        this.f419c = eVar;
    }

    public c(String str) {
        this(f416e, str);
    }

    public c(e eVar, String str) {
        this(eVar.fromString(str));
        this.f419c = eVar;
    }
}
