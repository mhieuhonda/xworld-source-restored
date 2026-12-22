package ul;

import java.math.BigInteger;
import org.spongycastle.asn1.d1;
import org.spongycastle.asn1.r;
import org.spongycastle.asn1.s;

/* JADX INFO: loaded from: classes7.dex */
public class g extends org.spongycastle.asn1.m {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final BigInteger f46770e = BigInteger.valueOf(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f46771a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f46772b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f46773c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f46774d;

    public g(s sVar) {
        if (sVar.size() != 4) {
            throw new IllegalArgumentException("sie of seqOfParams = " + sVar.size());
        }
        this.f46771a = b(((org.spongycastle.asn1.k) sVar.getObjectAt(0)).getValue());
        s sVar2 = (s) sVar.getObjectAt(1);
        s sVar3 = (s) sVar.getObjectAt(2);
        s sVar4 = (s) sVar.getObjectAt(3);
        if (sVar2.size() != this.f46771a || sVar3.size() != this.f46771a || sVar4.size() != this.f46771a) {
            throw new IllegalArgumentException("invalid size of sequences");
        }
        this.f46772b = new int[sVar2.size()];
        this.f46773c = new int[sVar3.size()];
        this.f46774d = new int[sVar4.size()];
        for (int i10 = 0; i10 < this.f46771a; i10++) {
            this.f46772b[i10] = b(((org.spongycastle.asn1.k) sVar2.getObjectAt(i10)).getValue());
            this.f46773c[i10] = b(((org.spongycastle.asn1.k) sVar3.getObjectAt(i10)).getValue());
            this.f46774d[i10] = b(((org.spongycastle.asn1.k) sVar4.getObjectAt(i10)).getValue());
        }
    }

    public static int b(BigInteger bigInteger) {
        if (bigInteger.compareTo(BigInteger.valueOf(2147483647L)) <= 0 && bigInteger.compareTo(f46770e) > 0) {
            return bigInteger.intValue();
        }
        throw new IllegalArgumentException("BigInteger not in Range: " + bigInteger.toString());
    }

    public static g getInstance(Object obj) {
        if (obj instanceof g) {
            return (g) obj;
        }
        if (obj != null) {
            return new g(s.getInstance(obj));
        }
        return null;
    }

    public int[] getH() {
        return org.spongycastle.util.a.clone(this.f46772b);
    }

    public int[] getK() {
        return org.spongycastle.util.a.clone(this.f46774d);
    }

    public int getT() {
        return this.f46771a;
    }

    public int[] getW() {
        return org.spongycastle.util.a.clone(this.f46773c);
    }

    @Override // org.spongycastle.asn1.m, org.spongycastle.asn1.f
    public r toASN1Primitive() {
        org.spongycastle.asn1.g gVar = new org.spongycastle.asn1.g();
        org.spongycastle.asn1.g gVar2 = new org.spongycastle.asn1.g();
        org.spongycastle.asn1.g gVar3 = new org.spongycastle.asn1.g();
        int i10 = 0;
        while (true) {
            if (i10 >= this.f46772b.length) {
                org.spongycastle.asn1.g gVar4 = new org.spongycastle.asn1.g();
                gVar4.add(new org.spongycastle.asn1.k(this.f46771a));
                gVar4.add(new d1(gVar));
                gVar4.add(new d1(gVar2));
                gVar4.add(new d1(gVar3));
                return new d1(gVar4);
            }
            gVar.add(new org.spongycastle.asn1.k(r4[i10]));
            gVar2.add(new org.spongycastle.asn1.k(this.f46773c[i10]));
            gVar3.add(new org.spongycastle.asn1.k(this.f46774d[i10]));
            i10++;
        }
    }

    public g(int i10, int[] iArr, int[] iArr2, int[] iArr3) {
        this.f46771a = i10;
        this.f46772b = iArr;
        this.f46773c = iArr2;
        this.f46774d = iArr3;
    }
}
