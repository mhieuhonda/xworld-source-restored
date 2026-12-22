package org.spongycastle.math.ec;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BigInteger f37075a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f37076b;

    public p(BigInteger bigInteger, int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("scale may not be negative");
        }
        this.f37075a = bigInteger;
        this.f37076b = i10;
    }

    public static p getInstance(BigInteger bigInteger, int i10) {
        return new p(bigInteger.shiftLeft(i10), i10);
    }

    public final void a(p pVar) {
        if (this.f37076b != pVar.f37076b) {
            throw new IllegalArgumentException("Only SimpleBigDecimal of same scale allowed in arithmetic operations");
        }
    }

    public p add(p pVar) {
        a(pVar);
        return new p(this.f37075a.add(pVar.f37075a), this.f37076b);
    }

    public p adjustScale(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("scale may not be negative");
        }
        int i11 = this.f37076b;
        return i10 == i11 ? this : new p(this.f37075a.shiftLeft(i10 - i11), i10);
    }

    public int compareTo(p pVar) {
        a(pVar);
        return this.f37075a.compareTo(pVar.f37075a);
    }

    public p divide(p pVar) {
        a(pVar);
        return new p(this.f37075a.shiftLeft(this.f37076b).divide(pVar.f37075a), this.f37076b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return this.f37075a.equals(pVar.f37075a) && this.f37076b == pVar.f37076b;
    }

    public BigInteger floor() {
        return this.f37075a.shiftRight(this.f37076b);
    }

    public int getScale() {
        return this.f37076b;
    }

    public int hashCode() {
        return this.f37075a.hashCode() ^ this.f37076b;
    }

    public int intValue() {
        return floor().intValue();
    }

    public long longValue() {
        return floor().longValue();
    }

    public p multiply(p pVar) {
        a(pVar);
        BigInteger bigIntegerMultiply = this.f37075a.multiply(pVar.f37075a);
        int i10 = this.f37076b;
        return new p(bigIntegerMultiply, i10 + i10);
    }

    public p negate() {
        return new p(this.f37075a.negate(), this.f37076b);
    }

    public BigInteger round() {
        return add(new p(c.ONE, 1).adjustScale(this.f37076b)).floor();
    }

    public p shiftLeft(int i10) {
        return new p(this.f37075a.shiftLeft(i10), this.f37076b);
    }

    public p subtract(p pVar) {
        return add(pVar.negate());
    }

    public String toString() {
        if (this.f37076b == 0) {
            return this.f37075a.toString();
        }
        BigInteger bigIntegerFloor = floor();
        BigInteger bigIntegerSubtract = this.f37075a.subtract(bigIntegerFloor.shiftLeft(this.f37076b));
        if (this.f37075a.signum() == -1) {
            bigIntegerSubtract = c.ONE.shiftLeft(this.f37076b).subtract(bigIntegerSubtract);
        }
        if (bigIntegerFloor.signum() == -1 && !bigIntegerSubtract.equals(c.ZERO)) {
            bigIntegerFloor = bigIntegerFloor.add(c.ONE);
        }
        String string = bigIntegerFloor.toString();
        char[] cArr = new char[this.f37076b];
        String string2 = bigIntegerSubtract.toString(2);
        int length = string2.length();
        int i10 = this.f37076b - length;
        for (int i11 = 0; i11 < i10; i11++) {
            cArr[i11] = '0';
        }
        for (int i12 = 0; i12 < length; i12++) {
            cArr[i10 + i12] = string2.charAt(i12);
        }
        String str = new String(cArr);
        StringBuffer stringBuffer = new StringBuffer(string);
        stringBuffer.append(v8.a.JWT_DELIMITER);
        stringBuffer.append(str);
        return stringBuffer.toString();
    }

    public p subtract(BigInteger bigInteger) {
        return new p(this.f37075a.subtract(bigInteger.shiftLeft(this.f37076b)), this.f37076b);
    }

    public p add(BigInteger bigInteger) {
        return new p(this.f37075a.add(bigInteger.shiftLeft(this.f37076b)), this.f37076b);
    }

    public int compareTo(BigInteger bigInteger) {
        return this.f37075a.compareTo(bigInteger.shiftLeft(this.f37076b));
    }

    public p multiply(BigInteger bigInteger) {
        return new p(this.f37075a.multiply(bigInteger), this.f37076b);
    }

    public p divide(BigInteger bigInteger) {
        return new p(this.f37075a.divide(bigInteger), this.f37076b);
    }
}
