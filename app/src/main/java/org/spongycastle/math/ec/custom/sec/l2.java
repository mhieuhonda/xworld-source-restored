package org.spongycastle.math.ec.custom.sec;

import com.google.api.client.http.HttpStatusCodes;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class l2 extends org.spongycastle.math.ec.e {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected long[] f37012x;

    public l2(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 409) {
            throw new IllegalArgumentException("x value invalid for SecT409FieldElement");
        }
        this.f37012x = k2.fromBigInteger(bigInteger);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e add(org.spongycastle.math.ec.e eVar) {
        long[] jArrCreate64 = tl.j.create64();
        k2.add(this.f37012x, ((l2) eVar).f37012x, jArrCreate64);
        return new l2(jArrCreate64);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e addOne() {
        long[] jArrCreate64 = tl.j.create64();
        k2.addOne(this.f37012x, jArrCreate64);
        return new l2(jArrCreate64);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e divide(org.spongycastle.math.ec.e eVar) {
        return multiply(eVar.invert());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof l2) {
            return tl.j.eq64(this.f37012x, ((l2) obj).f37012x);
        }
        return false;
    }

    @Override // org.spongycastle.math.ec.e
    public String getFieldName() {
        return "SecT409Field";
    }

    @Override // org.spongycastle.math.ec.e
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

    public int hashCode() {
        return org.spongycastle.util.a.hashCode(this.f37012x, 0, 7) ^ 4090087;
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e invert() {
        long[] jArrCreate64 = tl.j.create64();
        k2.invert(this.f37012x, jArrCreate64);
        return new l2(jArrCreate64);
    }

    @Override // org.spongycastle.math.ec.e
    public boolean isOne() {
        return tl.j.isOne64(this.f37012x);
    }

    @Override // org.spongycastle.math.ec.e
    public boolean isZero() {
        return tl.j.isZero64(this.f37012x);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e multiply(org.spongycastle.math.ec.e eVar) {
        long[] jArrCreate64 = tl.j.create64();
        k2.multiply(this.f37012x, ((l2) eVar).f37012x, jArrCreate64);
        return new l2(jArrCreate64);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e multiplyMinusProduct(org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2, org.spongycastle.math.ec.e eVar3) {
        return multiplyPlusProduct(eVar, eVar2, eVar3);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e multiplyPlusProduct(org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2, org.spongycastle.math.ec.e eVar3) {
        long[] jArr = this.f37012x;
        long[] jArr2 = ((l2) eVar).f37012x;
        long[] jArr3 = ((l2) eVar2).f37012x;
        long[] jArr4 = ((l2) eVar3).f37012x;
        long[] jArrCreate64 = tl.m.create64(13);
        k2.multiplyAddToExt(jArr, jArr2, jArrCreate64);
        k2.multiplyAddToExt(jArr3, jArr4, jArrCreate64);
        long[] jArrCreate642 = tl.j.create64();
        k2.reduce(jArrCreate64, jArrCreate642);
        return new l2(jArrCreate642);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e negate() {
        return this;
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e sqrt() {
        long[] jArrCreate64 = tl.j.create64();
        k2.sqrt(this.f37012x, jArrCreate64);
        return new l2(jArrCreate64);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e square() {
        long[] jArrCreate64 = tl.j.create64();
        k2.square(this.f37012x, jArrCreate64);
        return new l2(jArrCreate64);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e squareMinusProduct(org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2) {
        return squarePlusProduct(eVar, eVar2);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e squarePlusProduct(org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2) {
        long[] jArr = this.f37012x;
        long[] jArr2 = ((l2) eVar).f37012x;
        long[] jArr3 = ((l2) eVar2).f37012x;
        long[] jArrCreate64 = tl.m.create64(13);
        k2.squareAddToExt(jArr, jArrCreate64);
        k2.multiplyAddToExt(jArr2, jArr3, jArrCreate64);
        long[] jArrCreate642 = tl.j.create64();
        k2.reduce(jArrCreate64, jArrCreate642);
        return new l2(jArrCreate642);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e squarePow(int i10) {
        if (i10 < 1) {
            return this;
        }
        long[] jArrCreate64 = tl.j.create64();
        k2.squareN(this.f37012x, i10, jArrCreate64);
        return new l2(jArrCreate64);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e subtract(org.spongycastle.math.ec.e eVar) {
        return add(eVar);
    }

    @Override // org.spongycastle.math.ec.e
    public boolean testBitZero() {
        return (this.f37012x[0] & 1) != 0;
    }

    @Override // org.spongycastle.math.ec.e
    public BigInteger toBigInteger() {
        return tl.j.toBigInteger64(this.f37012x);
    }

    public l2() {
        this.f37012x = tl.j.create64();
    }

    public l2(long[] jArr) {
        this.f37012x = jArr;
    }
}
