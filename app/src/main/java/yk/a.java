package yk;

import org.spongycastle.asn1.d1;
import org.spongycastle.asn1.g;
import org.spongycastle.asn1.k;
import org.spongycastle.asn1.m;
import org.spongycastle.asn1.r;
import org.spongycastle.asn1.s;

/* JADX INFO: loaded from: classes7.dex */
public class a extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f47985a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f47986b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f47987c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f47988d;

    public a(s sVar) {
        this.f47985a = k.getInstance(sVar.getObjectAt(0)).getPositiveValue().intValue();
        if (sVar.getObjectAt(1) instanceof k) {
            this.f47986b = ((k) sVar.getObjectAt(1)).getPositiveValue().intValue();
        } else {
            if (!(sVar.getObjectAt(1) instanceof s)) {
                throw new IllegalArgumentException("object parse error");
            }
            s sVar2 = s.getInstance(sVar.getObjectAt(1));
            this.f47986b = k.getInstance(sVar2.getObjectAt(0)).getPositiveValue().intValue();
            this.f47987c = k.getInstance(sVar2.getObjectAt(1)).getPositiveValue().intValue();
            this.f47988d = k.getInstance(sVar2.getObjectAt(2)).getPositiveValue().intValue();
        }
    }

    public static a getInstance(Object obj) {
        if (obj instanceof a) {
            return (a) obj;
        }
        if (obj != null) {
            return new a(s.getInstance(obj));
        }
        return null;
    }

    public int getK1() {
        return this.f47986b;
    }

    public int getK2() {
        return this.f47987c;
    }

    public int getK3() {
        return this.f47988d;
    }

    public int getM() {
        return this.f47985a;
    }

    @Override // org.spongycastle.asn1.m, org.spongycastle.asn1.f
    public r toASN1Primitive() {
        g gVar = new g();
        gVar.add(new k(this.f47985a));
        if (this.f47987c == 0) {
            gVar.add(new k(this.f47986b));
        } else {
            g gVar2 = new g();
            gVar2.add(new k(this.f47986b));
            gVar2.add(new k(this.f47987c));
            gVar2.add(new k(this.f47988d));
            gVar.add(new d1(gVar2));
        }
        return new d1(gVar);
    }

    public a(int i10, int i11, int i12, int i13) {
        this.f47985a = i10;
        this.f47986b = i11;
        this.f47987c = i12;
        this.f47988d = i13;
    }

    public a(int i10, int i11) {
        this(i10, i11, 0, 0);
    }
}
