package wf;

import java.math.BigInteger;
import org.bouncycastle.asn1.w1;
import org.bouncycastle.asn1.z1;

/* JADX INFO: loaded from: classes7.dex */
public class r extends org.bouncycastle.asn1.s {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final BigInteger f47486d = BigInteger.valueOf(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p f47487a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public org.bouncycastle.asn1.p f47488b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public org.bouncycastle.asn1.p f47489c;

    public r(org.bouncycastle.asn1.b0 b0Var) {
        this.f47487a = p.getInstance(b0Var.getObjectAt(0));
        int size = b0Var.size();
        if (size != 1) {
            if (size == 2) {
                org.bouncycastle.asn1.j0 j0Var = org.bouncycastle.asn1.j0.getInstance(b0Var.getObjectAt(1));
                int tagNo = j0Var.getTagNo();
                if (tagNo == 0) {
                    this.f47488b = org.bouncycastle.asn1.p.getInstance(j0Var, false);
                    return;
                } else {
                    if (tagNo == 1) {
                        this.f47489c = org.bouncycastle.asn1.p.getInstance(j0Var, false);
                        return;
                    }
                    throw new IllegalArgumentException("Bad tag number: " + j0Var.getTagNo());
                }
            }
            if (size != 3) {
                throw new IllegalArgumentException("Bad sequence size: " + b0Var.size());
            }
            org.bouncycastle.asn1.j0 j0Var2 = org.bouncycastle.asn1.j0.getInstance(b0Var.getObjectAt(1));
            if (j0Var2.getTagNo() != 0) {
                throw new IllegalArgumentException("Bad tag number for 'minimum': " + j0Var2.getTagNo());
            }
            this.f47488b = org.bouncycastle.asn1.p.getInstance(j0Var2, false);
            org.bouncycastle.asn1.j0 j0Var3 = org.bouncycastle.asn1.j0.getInstance(b0Var.getObjectAt(2));
            if (j0Var3.getTagNo() == 1) {
                this.f47489c = org.bouncycastle.asn1.p.getInstance(j0Var3, false);
                return;
            }
            throw new IllegalArgumentException("Bad tag number for 'maximum': " + j0Var3.getTagNo());
        }
    }

    public static r getInstance(Object obj) {
        if (obj == null) {
            return null;
        }
        return obj instanceof r ? (r) obj : new r(org.bouncycastle.asn1.b0.getInstance(obj));
    }

    public p getBase() {
        return this.f47487a;
    }

    public BigInteger getMaximum() {
        org.bouncycastle.asn1.p pVar = this.f47489c;
        if (pVar == null) {
            return null;
        }
        return pVar.getValue();
    }

    public BigInteger getMinimum() {
        org.bouncycastle.asn1.p pVar = this.f47488b;
        return pVar == null ? f47486d : pVar.getValue();
    }

    @Override // org.bouncycastle.asn1.s, org.bouncycastle.asn1.f
    public org.bouncycastle.asn1.y toASN1Primitive() {
        org.bouncycastle.asn1.g gVar = new org.bouncycastle.asn1.g(3);
        gVar.add(this.f47487a);
        org.bouncycastle.asn1.p pVar = this.f47488b;
        if (pVar != null && !pVar.hasValue(0)) {
            gVar.add(new z1(false, 0, (org.bouncycastle.asn1.f) this.f47488b));
        }
        org.bouncycastle.asn1.p pVar2 = this.f47489c;
        if (pVar2 != null) {
            gVar.add(new z1(false, 1, (org.bouncycastle.asn1.f) pVar2));
        }
        return new w1(gVar);
    }

    public r(p pVar) {
        this(pVar, null, null);
    }

    public static r getInstance(org.bouncycastle.asn1.j0 j0Var, boolean z10) {
        return new r(org.bouncycastle.asn1.b0.getInstance(j0Var, z10));
    }

    public r(p pVar, BigInteger bigInteger, BigInteger bigInteger2) {
        this.f47487a = pVar;
        if (bigInteger2 != null) {
            this.f47489c = new org.bouncycastle.asn1.p(bigInteger2);
        }
        this.f47488b = bigInteger == null ? null : new org.bouncycastle.asn1.p(bigInteger);
    }
}
