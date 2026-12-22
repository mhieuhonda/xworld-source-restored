package wf;

import org.bouncycastle.asn1.p1;
import org.bouncycastle.asn1.w1;

/* JADX INFO: loaded from: classes7.dex */
public class b0 extends org.bouncycastle.asn1.s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public org.bouncycastle.asn1.u f47405a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public org.bouncycastle.asn1.f f47406b;

    public b0(String str) {
        this.f47405a = a0.id_qt_cps;
        this.f47406b = new p1(str);
    }

    public static b0 getInstance(Object obj) {
        if (obj instanceof b0) {
            return (b0) obj;
        }
        if (obj != null) {
            return new b0(org.bouncycastle.asn1.b0.getInstance(obj));
        }
        return null;
    }

    public org.bouncycastle.asn1.u getPolicyQualifierId() {
        return this.f47405a;
    }

    public org.bouncycastle.asn1.f getQualifier() {
        return this.f47406b;
    }

    @Override // org.bouncycastle.asn1.s, org.bouncycastle.asn1.f
    public org.bouncycastle.asn1.y toASN1Primitive() {
        org.bouncycastle.asn1.g gVar = new org.bouncycastle.asn1.g(2);
        gVar.add(this.f47405a);
        gVar.add(this.f47406b);
        return new w1(gVar);
    }

    public String toString() {
        return "PolicyQualifierInfo[" + this.f47405a + ", " + this.f47406b + "]";
    }

    public b0(org.bouncycastle.asn1.u uVar, org.bouncycastle.asn1.f fVar) {
        this.f47405a = uVar;
        this.f47406b = fVar;
    }

    public b0(org.bouncycastle.asn1.b0 b0Var) {
        if (b0Var.size() == 2) {
            this.f47405a = org.bouncycastle.asn1.u.getInstance(b0Var.getObjectAt(0));
            this.f47406b = b0Var.getObjectAt(1);
        } else {
            throw new IllegalArgumentException("Bad sequence size: " + b0Var.size());
        }
    }
}
