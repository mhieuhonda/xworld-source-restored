package bl;

import org.spongycastle.asn1.d1;
import org.spongycastle.asn1.w0;

/* JADX INFO: loaded from: classes7.dex */
public class v extends org.spongycastle.asn1.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public org.spongycastle.asn1.n f16290a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public org.spongycastle.asn1.f f16291b;

    public v(org.spongycastle.asn1.n nVar, org.spongycastle.asn1.f fVar) {
        this.f16290a = nVar;
        this.f16291b = fVar;
    }

    public static v getInstance(Object obj) {
        if (obj instanceof v) {
            return (v) obj;
        }
        if (obj != null) {
            return new v(org.spongycastle.asn1.s.getInstance(obj));
        }
        return null;
    }

    public org.spongycastle.asn1.n getPolicyQualifierId() {
        return this.f16290a;
    }

    public org.spongycastle.asn1.f getQualifier() {
        return this.f16291b;
    }

    @Override // org.spongycastle.asn1.m, org.spongycastle.asn1.f
    public org.spongycastle.asn1.r toASN1Primitive() {
        org.spongycastle.asn1.g gVar = new org.spongycastle.asn1.g();
        gVar.add(this.f16290a);
        gVar.add(this.f16291b);
        return new d1(gVar);
    }

    public v(String str) {
        this.f16290a = u.id_qt_cps;
        this.f16291b = new w0(str);
    }

    public v(org.spongycastle.asn1.s sVar) {
        if (sVar.size() == 2) {
            this.f16290a = org.spongycastle.asn1.n.getInstance(sVar.getObjectAt(0));
            this.f16291b = sVar.getObjectAt(1);
        } else {
            throw new IllegalArgumentException("Bad sequence size: " + sVar.size());
        }
    }
}
