package wf;

import org.bouncycastle.asn1.w1;

/* JADX INFO: loaded from: classes7.dex */
public class b extends org.bouncycastle.asn1.s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public org.bouncycastle.asn1.u f47403a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public org.bouncycastle.asn1.f f47404b;

    public b(org.bouncycastle.asn1.u uVar) {
        this.f47403a = uVar;
    }

    public static b getInstance(Object obj) {
        if (obj instanceof b) {
            return (b) obj;
        }
        if (obj != null) {
            return new b(org.bouncycastle.asn1.b0.getInstance(obj));
        }
        return null;
    }

    public org.bouncycastle.asn1.u getAlgorithm() {
        return this.f47403a;
    }

    public org.bouncycastle.asn1.f getParameters() {
        return this.f47404b;
    }

    @Override // org.bouncycastle.asn1.s, org.bouncycastle.asn1.f
    public org.bouncycastle.asn1.y toASN1Primitive() {
        org.bouncycastle.asn1.g gVar = new org.bouncycastle.asn1.g(2);
        gVar.add(this.f47403a);
        org.bouncycastle.asn1.f fVar = this.f47404b;
        if (fVar != null) {
            gVar.add(fVar);
        }
        return new w1(gVar);
    }

    public b(org.bouncycastle.asn1.u uVar, org.bouncycastle.asn1.f fVar) {
        this.f47403a = uVar;
        this.f47404b = fVar;
    }

    public static b getInstance(org.bouncycastle.asn1.j0 j0Var, boolean z10) {
        return getInstance(org.bouncycastle.asn1.b0.getInstance(j0Var, z10));
    }

    public b(org.bouncycastle.asn1.b0 b0Var) {
        if (b0Var.size() >= 1 && b0Var.size() <= 2) {
            this.f47403a = org.bouncycastle.asn1.u.getInstance(b0Var.getObjectAt(0));
            this.f47404b = b0Var.size() == 2 ? b0Var.getObjectAt(1) : null;
        } else {
            throw new IllegalArgumentException("Bad sequence size: " + b0Var.size());
        }
    }
}
