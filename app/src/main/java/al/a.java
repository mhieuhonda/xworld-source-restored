package al;

import org.spongycastle.asn1.d1;
import org.spongycastle.asn1.f;
import org.spongycastle.asn1.g;
import org.spongycastle.asn1.m;
import org.spongycastle.asn1.n;
import org.spongycastle.asn1.r;
import org.spongycastle.asn1.s;

/* JADX INFO: loaded from: classes7.dex */
public class a extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public n f413a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public f f414b;

    public a(s sVar) {
        this.f413a = (n) sVar.getObjectAt(0);
        this.f414b = sVar.getObjectAt(1);
    }

    public static a getInstance(Object obj) {
        if (obj instanceof a) {
            return (a) obj;
        }
        if (obj != null) {
            return new a(s.getInstance(obj));
        }
        throw new IllegalArgumentException("null value in getInstance()");
    }

    public n getType() {
        return this.f413a;
    }

    public f getValue() {
        return this.f414b;
    }

    @Override // org.spongycastle.asn1.m, org.spongycastle.asn1.f
    public r toASN1Primitive() {
        g gVar = new g();
        gVar.add(this.f413a);
        gVar.add(this.f414b);
        return new d1(gVar);
    }

    public a(n nVar, f fVar) {
        this.f413a = nVar;
        this.f414b = fVar;
    }
}
