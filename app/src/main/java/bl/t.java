package bl;

import org.spongycastle.asn1.d1;

/* JADX INFO: loaded from: classes7.dex */
public class t extends org.spongycastle.asn1.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public org.spongycastle.asn1.n f16288a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public org.spongycastle.asn1.s f16289b;

    public t(org.spongycastle.asn1.s sVar) {
        if (sVar.size() < 1 || sVar.size() > 2) {
            throw new IllegalArgumentException("Bad sequence size: " + sVar.size());
        }
        this.f16288a = org.spongycastle.asn1.n.getInstance(sVar.getObjectAt(0));
        if (sVar.size() > 1) {
            this.f16289b = org.spongycastle.asn1.s.getInstance(sVar.getObjectAt(1));
        }
    }

    public static t getInstance(Object obj) {
        return (obj == null || (obj instanceof t)) ? (t) obj : new t(org.spongycastle.asn1.s.getInstance(obj));
    }

    public org.spongycastle.asn1.n getPolicyIdentifier() {
        return this.f16288a;
    }

    public org.spongycastle.asn1.s getPolicyQualifiers() {
        return this.f16289b;
    }

    @Override // org.spongycastle.asn1.m, org.spongycastle.asn1.f
    public org.spongycastle.asn1.r toASN1Primitive() {
        org.spongycastle.asn1.g gVar = new org.spongycastle.asn1.g();
        gVar.add(this.f16288a);
        org.spongycastle.asn1.s sVar = this.f16289b;
        if (sVar != null) {
            gVar.add(sVar);
        }
        return new d1(gVar);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("Policy information: ");
        stringBuffer.append(this.f16288a);
        if (this.f16289b != null) {
            StringBuffer stringBuffer2 = new StringBuffer();
            for (int i10 = 0; i10 < this.f16289b.size(); i10++) {
                if (stringBuffer2.length() != 0) {
                    stringBuffer2.append(", ");
                }
                stringBuffer2.append(v.getInstance(this.f16289b.getObjectAt(i10)));
            }
            stringBuffer.append("[");
            stringBuffer.append(stringBuffer2);
            stringBuffer.append("]");
        }
        return stringBuffer.toString();
    }

    public t(org.spongycastle.asn1.n nVar) {
        this.f16288a = nVar;
    }

    public t(org.spongycastle.asn1.n nVar, org.spongycastle.asn1.s sVar) {
        this.f16288a = nVar;
        this.f16289b = sVar;
    }
}
