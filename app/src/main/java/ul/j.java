package ul;

import org.spongycastle.asn1.d1;
import org.spongycastle.asn1.r;
import org.spongycastle.asn1.s;

/* JADX INFO: loaded from: classes7.dex */
public class j extends org.spongycastle.asn1.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final org.spongycastle.asn1.k f46789a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final bl.a f46790b;

    public j(bl.a aVar) {
        this.f46789a = new org.spongycastle.asn1.k(0L);
        this.f46790b = aVar;
    }

    public static final j getInstance(Object obj) {
        if (obj instanceof j) {
            return (j) obj;
        }
        if (obj != null) {
            return new j(s.getInstance(obj));
        }
        return null;
    }

    public bl.a getTreeDigest() {
        return this.f46790b;
    }

    @Override // org.spongycastle.asn1.m, org.spongycastle.asn1.f
    public r toASN1Primitive() {
        org.spongycastle.asn1.g gVar = new org.spongycastle.asn1.g();
        gVar.add(this.f46789a);
        gVar.add(this.f46790b);
        return new d1(gVar);
    }

    public j(s sVar) {
        this.f46789a = org.spongycastle.asn1.k.getInstance(sVar.getObjectAt(0));
        this.f46790b = bl.a.getInstance(sVar.getObjectAt(1));
    }
}
