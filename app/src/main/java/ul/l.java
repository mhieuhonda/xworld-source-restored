package ul;

import org.spongycastle.asn1.d1;
import org.spongycastle.asn1.r;
import org.spongycastle.asn1.s;

/* JADX INFO: loaded from: classes7.dex */
public class l extends org.spongycastle.asn1.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final org.spongycastle.asn1.k f46794a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f46795b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f46796c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final bl.a f46797d;

    public l(int i10, int i11, bl.a aVar) {
        this.f46794a = new org.spongycastle.asn1.k(0L);
        this.f46795b = i10;
        this.f46796c = i11;
        this.f46797d = aVar;
    }

    public static l getInstance(Object obj) {
        if (obj instanceof l) {
            return (l) obj;
        }
        if (obj != null) {
            return new l(s.getInstance(obj));
        }
        return null;
    }

    public int getHeight() {
        return this.f46795b;
    }

    public int getLayers() {
        return this.f46796c;
    }

    public bl.a getTreeDigest() {
        return this.f46797d;
    }

    @Override // org.spongycastle.asn1.m, org.spongycastle.asn1.f
    public r toASN1Primitive() {
        org.spongycastle.asn1.g gVar = new org.spongycastle.asn1.g();
        gVar.add(this.f46794a);
        gVar.add(new org.spongycastle.asn1.k(this.f46795b));
        gVar.add(new org.spongycastle.asn1.k(this.f46796c));
        gVar.add(this.f46797d);
        return new d1(gVar);
    }

    public l(s sVar) {
        this.f46794a = org.spongycastle.asn1.k.getInstance(sVar.getObjectAt(0));
        this.f46795b = org.spongycastle.asn1.k.getInstance(sVar.getObjectAt(1)).getValue().intValue();
        this.f46796c = org.spongycastle.asn1.k.getInstance(sVar.getObjectAt(2)).getValue().intValue();
        this.f46797d = bl.a.getInstance(sVar.getObjectAt(3));
    }
}
