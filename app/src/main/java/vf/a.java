package vf;

import org.bouncycastle.asn1.b0;
import org.bouncycastle.asn1.f;
import org.bouncycastle.asn1.g;
import org.bouncycastle.asn1.s;
import org.bouncycastle.asn1.u;
import org.bouncycastle.asn1.w1;
import org.bouncycastle.asn1.y;

/* JADX INFO: loaded from: classes7.dex */
public class a extends s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public u f47137a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public f f47138b;

    public a(u uVar, f fVar) {
        this.f47137a = uVar;
        this.f47138b = fVar;
    }

    public static a getInstance(Object obj) {
        if (obj instanceof a) {
            return (a) obj;
        }
        if (obj != null) {
            return new a(b0.getInstance(obj));
        }
        throw new IllegalArgumentException("null value in getInstance()");
    }

    public u getType() {
        return this.f47137a;
    }

    public f getValue() {
        return this.f47138b;
    }

    @Override // org.bouncycastle.asn1.s, org.bouncycastle.asn1.f
    public y toASN1Primitive() {
        g gVar = new g(2);
        gVar.add(this.f47137a);
        gVar.add(this.f47138b);
        return new w1(gVar);
    }

    public a(b0 b0Var) {
        this.f47137a = (u) b0Var.getObjectAt(0);
        this.f47138b = b0Var.getObjectAt(1);
    }
}
