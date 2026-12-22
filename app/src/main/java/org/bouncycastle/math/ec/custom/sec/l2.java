package org.bouncycastle.math.ec.custom.sec;

import com.google.api.client.http.HttpStatusCodes;
import java.math.BigInteger;
import org.bouncycastle.math.ec.f;

/* JADX INFO: loaded from: classes7.dex */
public class l2 extends f.a {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected long[] f35649x;

    public l2() {
        this.f35649x = hh.k.create64();
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f add(org.bouncycastle.math.ec.f fVar) {
        long[] jArrCreate64 = hh.k.create64();
        k2.add(this.f35649x, ((l2) fVar).f35649x, jArrCreate64);
        return new l2(jArrCreate64);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f addOne() {
        long[] jArrCreate64 = hh.k.create64();
        k2.addOne(this.f35649x, jArrCreate64);
        return new l2(jArrCreate64);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f divide(org.bouncycastle.math.ec.f fVar) {
        return multiply(fVar.invert());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof l2) {
            return hh.k.eq64(this.f35649x, ((l2) obj).f35649x);
        }
        return false;
    }

    @Override // org.bouncycastle.math.ec.f
    public String getFieldName() {
        return "SecT409Field";
    }

    @Override // org.bouncycastle.math.ec.f
    public int getFieldSize() {
        return HttpStatusCodes.STATUS_CODE_CONFLICT;
    }

    public int getK1() {
        return 87;
    }

    public int getK2() {
        return 0;
    }

    public int getK3() {
        return 0;
    }

    public int getM() {
        return HttpStatusCodes.STATUS_CODE_CONFLICT;
    }

    public int getRepresentation() {
        return 2;
    }

    @Override // org.bouncycastle.math.ec.f.a
    public org.bouncycastle.math.ec.f halfTrace() {
        long[] jArrCreate64 = hh.k.create64();
        k2.halfTrace(this.f35649x, jArrCreate64);
        return new l2(jArrCreate64);
    }

    @Override // org.bouncycastle.math.ec.f.a
    public boolean hasFastTrace() {
        return true;
    }

    public int hashCode() {
        return org.bouncycastle.util.a.hashCode(this.f35649x, 0, 7) ^ 4090087;
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f invert() {
        long[] jArrCreate64 = hh.k.create64();
        k2.invert(this.f35649x, jArrCreate64);
        return new l2(jArrCreate64);
    }

    @Override // org.bouncycastle.math.ec.f
    public boolean isOne() {
        return hh.k.isOne64(this.f35649x);
    }

    @Override // org.bouncycastle.math.ec.f
    public boolean isZero() {
        return hh.k.isZero64(this.f35649x);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f multiply(org.bouncycastle.math.ec.f fVar) {
        long[] jArrCreate64 = hh.k.create64();
        k2.multiply(this.f35649x, ((l2) fVar).f35649x, jArrCreate64);
        return new l2(jArrCreate64);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f multiplyMinusProduct(org.bouncycastle.math.ec.f fVar, org.bouncycastle.math.ec.f fVar2, org.bouncycastle.math.ec.f fVar3) {
        return multiplyPlusProduct(fVar, fVar2, fVar3);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f multiplyPlusProduct(org.bouncycastle.math.ec.f fVar, org.bouncycastle.math.ec.f fVar2, org.bouncycastle.math.ec.f fVar3) {
        long[] jArr = this.f35649x;
        long[] jArr2 = ((l2) fVar).f35649x;
        long[] jArr3 = ((l2) fVar2).f35649x;
        long[] jArr4 = ((l2) fVar3).f35649x;
        long[] jArrCreate64 = hh.n.create64(13);
        k2.multiplyAddToExt(jArr, jArr2, jArrCreate64);
        k2.multiplyAddToExt(jArr3, jArr4, jArrCreate64);
        long[] jArrCreate642 = hh.k.create64();
        k2.reduce(jArrCreate64, jArrCreate642);
        return new l2(jArrCreate642);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f negate() {
        return this;
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f sqrt() {
        long[] jArrCreate64 = hh.k.create64();
        k2.sqrt(this.f35649x, jArrCreate64);
        return new l2(jArrCreate64);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f square() {
        long[] jArrCreate64 = hh.k.create64();
        k2.square(this.f35649x, jArrCreate64);
        return new l2(jArrCreate64);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f squareMinusProduct(org.bouncycastle.math.ec.f fVar, org.bouncycastle.math.ec.f fVar2) {
        return squarePlusProduct(fVar, fVar2);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f squarePlusProduct(org.bouncycastle.math.ec.f fVar, org.bouncycastle.math.ec.f fVar2) {
        long[] jArr = this.f35649x;
        long[] jArr2 = ((l2) fVar).f35649x;
        long[] jArr3 = ((l2) fVar2).f35649x;
        long[] jArrCreate64 = hh.n.create64(13);
        k2.squareAddToExt(jArr, jArrCreate64);
        k2.multiplyAddToExt(jArr2, jArr3, jArrCreate64);
        long[] jArrCreate642 = hh.k.create64();
        k2.reduce(jArrCreate64, jArrCreate642);
        return new l2(jArrCreate642);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f squarePow(int i10) {
        if (i10 < 1) {
            return this;
        }
        long[] jArrCreate64 = hh.k.create64();
        k2.squareN(this.f35649x, i10, jArrCreate64);
        return new l2(jArrCreate64);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f subtract(org.bouncycastle.math.ec.f fVar) {
        return add(fVar);
    }

    @Override // org.bouncycastle.math.ec.f
    public boolean testBitZero() {
        return (this.f35649x[0] & 1) != 0;
    }

    @Override // org.bouncycastle.math.ec.f
    public BigInteger toBigInteger() {
        return hh.k.toBigInteger64(this.f35649x);
    }

    @Override // org.bouncycastle.math.ec.f.a
    public int trace() {
        return k2.trace(this.f35649x);
    }

    public l2(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 409) {
            throw new IllegalArgumentException("x value invalid for SecT409FieldElement");
        }
        this.f35649x = k2.fromBigInteger(bigInteger);
    }

    public l2(long[] jArr) {
        this.f35649x = jArr;
    }
}
