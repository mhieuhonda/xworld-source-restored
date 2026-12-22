package ul;

import org.spongycastle.asn1.d1;
import org.spongycastle.asn1.r;
import org.spongycastle.asn1.s;

/* JADX INFO: loaded from: classes7.dex */
public class k extends org.spongycastle.asn1.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final org.spongycastle.asn1.k f46791a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f46792b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final bl.a f46793c;

    public k(int i10, bl.a aVar) {
        this.f46791a = new org.spongycastle.asn1.k(0L);
        this.f46792b = i10;
        this.f46793c = aVar;
    }

    public static k getInstance(Object obj) {
        if (obj instanceof k) {
            return (k) obj;
        }
        if (obj != null) {
            return new k(s.getInstance(obj));
        }
        return null;
    }

    public int getHeight() {
        return this.f46792b;
    }

    public bl.a getTreeDigest() {
        return this.f46793c;
    }

    @Override // org.spongycastle.asn1.m, org.spongycastle.asn1.f
    public r toASN1Primitive() {
        org.spongycastle.asn1.g gVar = new org.spongycastle.asn1.g();
        gVar.add(this.f46791a);
        gVar.add(new org.spongycastle.asn1.k(this.f46792b));
        gVar.add(this.f46793c);
        return new d1(gVar);
    }

    public k(s sVar) {
        this.f46791a = org.spongycastle.asn1.k.getInstance(sVar.getObjectAt(0));
        this.f46792b = org.spongycastle.asn1.k.getInstance(sVar.getObjectAt(1)).getValue().intValue();
        this.f46793c = bl.a.getInstance(sVar.getObjectAt(2));
    }
}
