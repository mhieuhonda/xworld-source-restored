package tf;

import org.bouncycastle.asn1.b0;
import org.bouncycastle.asn1.g;
import org.bouncycastle.asn1.p;
import org.bouncycastle.asn1.s;
import org.bouncycastle.asn1.w1;
import org.bouncycastle.asn1.y;

/* JADX INFO: loaded from: classes7.dex */
public class a extends s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f46504a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f46505b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f46506c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f46507d;

    public a(int i10, int i11) {
        this(i10, i11, 0, 0);
    }

    public static a getInstance(Object obj) {
        if (obj instanceof a) {
            return (a) obj;
        }
        if (obj != null) {
            return new a(b0.getInstance(obj));
        }
        return null;
    }

    public int getK1() {
        return this.f46505b;
    }

    public int getK2() {
        return this.f46506c;
    }

    public int getK3() {
        return this.f46507d;
    }

    public int getM() {
        return this.f46504a;
    }

    @Override // org.bouncycastle.asn1.s, org.bouncycastle.asn1.f
    public y toASN1Primitive() {
        g gVar = new g(2);
        gVar.add(new p(this.f46504a));
        if (this.f46506c == 0) {
            gVar.add(new p(this.f46505b));
        } else {
            g gVar2 = new g(3);
            gVar2.add(new p(this.f46505b));
            gVar2.add(new p(this.f46506c));
            gVar2.add(new p(this.f46507d));
            gVar.add(new w1(gVar2));
        }
        return new w1(gVar);
    }

    public a(int i10, int i11, int i12, int i13) {
        this.f46504a = i10;
        this.f46505b = i11;
        this.f46506c = i12;
        this.f46507d = i13;
    }

    public a(b0 b0Var) {
        this.f46504a = p.getInstance(b0Var.getObjectAt(0)).intPositiveValueExact();
        if (b0Var.getObjectAt(1) instanceof p) {
            this.f46505b = ((p) b0Var.getObjectAt(1)).intPositiveValueExact();
        } else {
            if (!(b0Var.getObjectAt(1) instanceof b0)) {
                throw new IllegalArgumentException("object parse error");
            }
            b0 b0Var2 = b0.getInstance(b0Var.getObjectAt(1));
            this.f46505b = p.getInstance(b0Var2.getObjectAt(0)).intPositiveValueExact();
            this.f46506c = p.getInstance(b0Var2.getObjectAt(1)).intPositiveValueExact();
            this.f46507d = p.getInstance(b0Var2.getObjectAt(2)).intPositiveValueExact();
        }
    }
}
