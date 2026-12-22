package org.spongycastle.asn1.x9;

import java.math.BigInteger;
import org.spongycastle.asn1.d1;
import org.spongycastle.asn1.r;
import org.spongycastle.asn1.s;

/* JADX INFO: loaded from: classes7.dex */
public class i extends org.spongycastle.asn1.m implements o {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final BigInteger f36731h = BigInteger.valueOf(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m f36732a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public org.spongycastle.math.ec.d f36733b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public k f36734c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public BigInteger f36735d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public BigInteger f36736e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte[] f36737g;

    public i(s sVar) {
        if (!(sVar.getObjectAt(0) instanceof org.spongycastle.asn1.k) || !((org.spongycastle.asn1.k) sVar.getObjectAt(0)).getValue().equals(f36731h)) {
            throw new IllegalArgumentException("bad version in X9ECParameters");
        }
        h hVar = new h(m.getInstance(sVar.getObjectAt(1)), s.getInstance(sVar.getObjectAt(2)));
        this.f36733b = hVar.getCurve();
        org.spongycastle.asn1.f objectAt = sVar.getObjectAt(3);
        if (objectAt instanceof k) {
            this.f36734c = (k) objectAt;
        } else {
            this.f36734c = new k(this.f36733b, (org.spongycastle.asn1.o) objectAt);
        }
        this.f36735d = ((org.spongycastle.asn1.k) sVar.getObjectAt(4)).getValue();
        this.f36737g = hVar.getSeed();
        if (sVar.size() == 6) {
            this.f36736e = ((org.spongycastle.asn1.k) sVar.getObjectAt(5)).getValue();
        }
    }

    public static i getInstance(Object obj) {
        if (obj instanceof i) {
            return (i) obj;
        }
        if (obj != null) {
            return new i(s.getInstance(obj));
        }
        return null;
    }

    public k getBaseEntry() {
        return this.f36734c;
    }

    public org.spongycastle.math.ec.d getCurve() {
        return this.f36733b;
    }

    public h getCurveEntry() {
        return new h(this.f36733b, this.f36737g);
    }

    public m getFieldIDEntry() {
        return this.f36732a;
    }

    public org.spongycastle.math.ec.g getG() {
        return this.f36734c.getPoint();
    }

    public BigInteger getH() {
        return this.f36736e;
    }

    public BigInteger getN() {
        return this.f36735d;
    }

    public byte[] getSeed() {
        return this.f36737g;
    }

    @Override // org.spongycastle.asn1.m, org.spongycastle.asn1.f
    public r toASN1Primitive() {
        org.spongycastle.asn1.g gVar = new org.spongycastle.asn1.g();
        gVar.add(new org.spongycastle.asn1.k(f36731h));
        gVar.add(this.f36732a);
        gVar.add(new h(this.f36733b, this.f36737g));
        gVar.add(this.f36734c);
        gVar.add(new org.spongycastle.asn1.k(this.f36735d));
        BigInteger bigInteger = this.f36736e;
        if (bigInteger != null) {
            gVar.add(new org.spongycastle.asn1.k(bigInteger));
        }
        return new d1(gVar);
    }

    public i(org.spongycastle.math.ec.d dVar, org.spongycastle.math.ec.g gVar, BigInteger bigInteger) {
        this(dVar, gVar, bigInteger, (BigInteger) null, (byte[]) null);
    }

    public i(org.spongycastle.math.ec.d dVar, k kVar, BigInteger bigInteger, BigInteger bigInteger2) {
        this(dVar, kVar, bigInteger, bigInteger2, (byte[]) null);
    }

    public i(org.spongycastle.math.ec.d dVar, org.spongycastle.math.ec.g gVar, BigInteger bigInteger, BigInteger bigInteger2) {
        this(dVar, gVar, bigInteger, bigInteger2, (byte[]) null);
    }

    public i(org.spongycastle.math.ec.d dVar, org.spongycastle.math.ec.g gVar, BigInteger bigInteger, BigInteger bigInteger2, byte[] bArr) {
        this(dVar, new k(gVar), bigInteger, bigInteger2, bArr);
    }

    public i(org.spongycastle.math.ec.d dVar, k kVar, BigInteger bigInteger, BigInteger bigInteger2, byte[] bArr) {
        this.f36733b = dVar;
        this.f36734c = kVar;
        this.f36735d = bigInteger;
        this.f36736e = bigInteger2;
        this.f36737g = bArr;
        if (org.spongycastle.math.ec.b.isFpCurve(dVar)) {
            this.f36732a = new m(dVar.getField().getCharacteristic());
            return;
        }
        if (org.spongycastle.math.ec.b.isF2mCurve(dVar)) {
            int[] exponentsPresent = ((org.spongycastle.math.field.g) dVar.getField()).getMinimalPolynomial().getExponentsPresent();
            if (exponentsPresent.length == 3) {
                this.f36732a = new m(exponentsPresent[2], exponentsPresent[1]);
                return;
            } else {
                if (exponentsPresent.length == 5) {
                    this.f36732a = new m(exponentsPresent[4], exponentsPresent[1], exponentsPresent[2], exponentsPresent[3]);
                    return;
                }
                throw new IllegalArgumentException("Only trinomial and pentomial curves are supported");
            }
        }
        throw new IllegalArgumentException("'curve' is of an unsupported type");
    }
}
