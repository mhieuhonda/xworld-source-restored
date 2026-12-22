package tk;

import java.math.BigInteger;
import java.util.Enumeration;
import org.spongycastle.asn1.d1;
import org.spongycastle.asn1.g;
import org.spongycastle.asn1.k;
import org.spongycastle.asn1.m;
import org.spongycastle.asn1.r;
import org.spongycastle.asn1.s;

/* JADX INFO: loaded from: classes7.dex */
public class a extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k f46563a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public k f46564b;

    public a(BigInteger bigInteger, BigInteger bigInteger2) {
        this.f46563a = new k(bigInteger);
        this.f46564b = new k(bigInteger2);
    }

    public static a getInstance(Object obj) {
        if (obj instanceof a) {
            return (a) obj;
        }
        if (obj != null) {
            return new a(s.getInstance(obj));
        }
        return null;
    }

    public BigInteger getG() {
        return this.f46564b.getPositiveValue();
    }

    public BigInteger getP() {
        return this.f46563a.getPositiveValue();
    }

    @Override // org.spongycastle.asn1.m, org.spongycastle.asn1.f
    public r toASN1Primitive() {
        g gVar = new g();
        gVar.add(this.f46563a);
        gVar.add(this.f46564b);
        return new d1(gVar);
    }

    public a(s sVar) {
        Enumeration objects = sVar.getObjects();
        this.f46563a = (k) objects.nextElement();
        this.f46564b = (k) objects.nextElement();
    }
}
