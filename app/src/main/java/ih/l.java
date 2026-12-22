package ih;

import org.bouncycastle.asn1.b0;
import org.bouncycastle.asn1.w1;
import org.bouncycastle.asn1.y;

/* JADX INFO: loaded from: classes7.dex */
public class l extends org.bouncycastle.asn1.s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25667a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f25668b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f25669c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f25670d;

    public l(int i10, int[] iArr, int[] iArr2, int[] iArr3) {
        this.f25667a = i10;
        this.f25668b = iArr;
        this.f25669c = iArr2;
        this.f25670d = iArr3;
    }

    public static int b(org.bouncycastle.asn1.f fVar) {
        int iIntValueExact = ((org.bouncycastle.asn1.p) fVar).intValueExact();
        if (iIntValueExact > 0) {
            return iIntValueExact;
        }
        throw new IllegalArgumentException("BigInteger not in Range: " + iIntValueExact);
    }

    public static l getInstance(Object obj) {
        if (obj instanceof l) {
            return (l) obj;
        }
        if (obj != null) {
            return new l(b0.getInstance(obj));
        }
        return null;
    }

    public int[] getH() {
        return org.bouncycastle.util.a.clone(this.f25668b);
    }

    public int[] getK() {
        return org.bouncycastle.util.a.clone(this.f25670d);
    }

    public int getT() {
        return this.f25667a;
    }

    public int[] getW() {
        return org.bouncycastle.util.a.clone(this.f25669c);
    }

    @Override // org.bouncycastle.asn1.s, org.bouncycastle.asn1.f
    public y toASN1Primitive() {
        org.bouncycastle.asn1.g gVar = new org.bouncycastle.asn1.g();
        org.bouncycastle.asn1.g gVar2 = new org.bouncycastle.asn1.g();
        org.bouncycastle.asn1.g gVar3 = new org.bouncycastle.asn1.g();
        for (int i10 = 0; i10 < this.f25668b.length; i10++) {
            gVar.add(new org.bouncycastle.asn1.p(this.f25668b[i10]));
            gVar2.add(new org.bouncycastle.asn1.p(this.f25669c[i10]));
            gVar3.add(new org.bouncycastle.asn1.p(this.f25670d[i10]));
        }
        org.bouncycastle.asn1.g gVar4 = new org.bouncycastle.asn1.g();
        gVar4.add(new org.bouncycastle.asn1.p(this.f25667a));
        gVar4.add(new w1(gVar));
        gVar4.add(new w1(gVar2));
        gVar4.add(new w1(gVar3));
        return new w1(gVar4);
    }

    public l(b0 b0Var) {
        if (b0Var.size() != 4) {
            throw new IllegalArgumentException("sie of seqOfParams = " + b0Var.size());
        }
        this.f25667a = b(b0Var.getObjectAt(0));
        b0 b0Var2 = (b0) b0Var.getObjectAt(1);
        b0 b0Var3 = (b0) b0Var.getObjectAt(2);
        b0 b0Var4 = (b0) b0Var.getObjectAt(3);
        if (b0Var2.size() != this.f25667a || b0Var3.size() != this.f25667a || b0Var4.size() != this.f25667a) {
            throw new IllegalArgumentException("invalid size of sequences");
        }
        this.f25668b = new int[b0Var2.size()];
        this.f25669c = new int[b0Var3.size()];
        this.f25670d = new int[b0Var4.size()];
        for (int i10 = 0; i10 < this.f25667a; i10++) {
            this.f25668b[i10] = b(b0Var2.getObjectAt(i10));
            this.f25669c[i10] = b(b0Var3.getObjectAt(i10));
            this.f25670d[i10] = b(b0Var4.getObjectAt(i10));
        }
    }
}
