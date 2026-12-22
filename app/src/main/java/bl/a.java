package bl;

import org.spongycastle.asn1.d1;

/* JADX INFO: loaded from: classes7.dex */
public class a extends org.spongycastle.asn1.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public org.spongycastle.asn1.n f16220a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public org.spongycastle.asn1.f f16221b;

    public a(org.spongycastle.asn1.n nVar) {
        this.f16220a = nVar;
    }

    public static a getInstance(org.spongycastle.asn1.y yVar, boolean z10) {
        return getInstance(org.spongycastle.asn1.s.getInstance(yVar, z10));
    }

    public org.spongycastle.asn1.n getAlgorithm() {
        return this.f16220a;
    }

    public org.spongycastle.asn1.f getParameters() {
        return this.f16221b;
    }

    @Override // org.spongycastle.asn1.m, org.spongycastle.asn1.f
    public org.spongycastle.asn1.r toASN1Primitive() {
        org.spongycastle.asn1.g gVar = new org.spongycastle.asn1.g();
        gVar.add(this.f16220a);
        org.spongycastle.asn1.f fVar = this.f16221b;
        if (fVar != null) {
            gVar.add(fVar);
        }
        return new d1(gVar);
    }

    public static a getInstance(Object obj) {
        if (obj instanceof a) {
            return (a) obj;
        }
        if (obj != null) {
            return new a(org.spongycastle.asn1.s.getInstance(obj));
        }
        return null;
    }

    public a(org.spongycastle.asn1.n nVar, org.spongycastle.asn1.f fVar) {
        this.f16220a = nVar;
        this.f16221b = fVar;
    }

    public a(org.spongycastle.asn1.s sVar) {
        if (sVar.size() >= 1 && sVar.size() <= 2) {
            this.f16220a = org.spongycastle.asn1.n.getInstance(sVar.getObjectAt(0));
            if (sVar.size() == 2) {
                this.f16221b = sVar.getObjectAt(1);
                return;
            } else {
                this.f16221b = null;
                return;
            }
        }
        throw new IllegalArgumentException("Bad sequence size: " + sVar.size());
    }
}
