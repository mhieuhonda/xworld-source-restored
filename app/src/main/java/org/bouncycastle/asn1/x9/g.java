package org.bouncycastle.asn1.x9;

import java.math.BigInteger;
import org.bouncycastle.asn1.b0;
import org.bouncycastle.asn1.p;
import org.bouncycastle.asn1.s;
import org.bouncycastle.asn1.v;
import org.bouncycastle.asn1.w1;
import org.bouncycastle.asn1.y;

/* JADX INFO: loaded from: classes7.dex */
public class g extends s implements m {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final BigInteger f35151h = BigInteger.valueOf(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k f35152a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public org.bouncycastle.math.ec.e f35153b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public i f35154c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public BigInteger f35155d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public BigInteger f35156e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte[] f35157g;

    public g(b0 b0Var) {
        if (!(b0Var.getObjectAt(0) instanceof p) || !((p) b0Var.getObjectAt(0)).hasValue(1)) {
            throw new IllegalArgumentException("bad version in X9ECParameters");
        }
        this.f35155d = ((p) b0Var.getObjectAt(4)).getValue();
        if (b0Var.size() == 6) {
            this.f35156e = ((p) b0Var.getObjectAt(5)).getValue();
        }
        f fVar = new f(k.getInstance(b0Var.getObjectAt(1)), this.f35155d, this.f35156e, b0.getInstance(b0Var.getObjectAt(2)));
        this.f35153b = fVar.getCurve();
        org.bouncycastle.asn1.f objectAt = b0Var.getObjectAt(3);
        if (objectAt instanceof i) {
            this.f35154c = (i) objectAt;
        } else {
            this.f35154c = new i(this.f35153b, (v) objectAt);
        }
        this.f35157g = fVar.getSeed();
    }

    public static g getInstance(Object obj) {
        if (obj instanceof g) {
            return (g) obj;
        }
        if (obj != null) {
            return new g(b0.getInstance(obj));
        }
        return null;
    }

    public i getBaseEntry() {
        return this.f35154c;
    }

    public org.bouncycastle.math.ec.e getCurve() {
        return this.f35153b;
    }

    public f getCurveEntry() {
        return new f(this.f35153b, this.f35157g);
    }

    public k getFieldIDEntry() {
        return this.f35152a;
    }

    public org.bouncycastle.math.ec.i getG() {
        return this.f35154c.getPoint();
    }

    public BigInteger getH() {
        return this.f35156e;
    }

    public BigInteger getN() {
        return this.f35155d;
    }

    public byte[] getSeed() {
        return org.bouncycastle.util.a.clone(this.f35157g);
    }

    public boolean hasSeed() {
        return this.f35157g != null;
    }

    @Override // org.bouncycastle.asn1.s, org.bouncycastle.asn1.f
    public y toASN1Primitive() {
        org.bouncycastle.asn1.g gVar = new org.bouncycastle.asn1.g(6);
        gVar.add(new p(f35151h));
        gVar.add(this.f35152a);
        gVar.add(new f(this.f35153b, this.f35157g));
        gVar.add(this.f35154c);
        gVar.add(new p(this.f35155d));
        if (this.f35156e != null) {
            gVar.add(new p(this.f35156e));
        }
        return new w1(gVar);
    }

    public g(org.bouncycastle.math.ec.e eVar, i iVar, BigInteger bigInteger) {
        this(eVar, iVar, bigInteger, null, null);
    }

    public g(org.bouncycastle.math.ec.e eVar, i iVar, BigInteger bigInteger, BigInteger bigInteger2) {
        this(eVar, iVar, bigInteger, bigInteger2, null);
    }

    public g(org.bouncycastle.math.ec.e eVar, i iVar, BigInteger bigInteger, BigInteger bigInteger2, byte[] bArr) {
        k kVar;
        this.f35153b = eVar;
        this.f35154c = iVar;
        this.f35155d = bigInteger;
        this.f35156e = bigInteger2;
        this.f35157g = org.bouncycastle.util.a.clone(bArr);
        if (org.bouncycastle.math.ec.c.isFpCurve(eVar)) {
            kVar = new k(eVar.getField().getCharacteristic());
        } else {
            if (!org.bouncycastle.math.ec.c.isF2mCurve(eVar)) {
                throw new IllegalArgumentException("'curve' is of an unsupported type");
            }
            int[] exponentsPresent = ((org.bouncycastle.math.field.g) eVar.getField()).getMinimalPolynomial().getExponentsPresent();
            if (exponentsPresent.length == 3) {
                kVar = new k(exponentsPresent[2], exponentsPresent[1]);
            } else {
                if (exponentsPresent.length != 5) {
                    throw new IllegalArgumentException("Only trinomial and pentomial curves are supported");
                }
                kVar = new k(exponentsPresent[4], exponentsPresent[1], exponentsPresent[2], exponentsPresent[3]);
            }
        }
        this.f35152a = kVar;
    }
}
