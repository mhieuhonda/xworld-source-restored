package org.bouncycastle.math.ec;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BigInteger f35794a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f35795b;

    public s(BigInteger bigInteger, int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("scale may not be negative");
        }
        this.f35794a = bigInteger;
        this.f35795b = i10;
    }

    public static s getInstance(BigInteger bigInteger, int i10) {
        return new s(bigInteger.shiftLeft(i10), i10);
    }

    public final void a(s sVar) {
        if (this.f35795b != sVar.f35795b) {
            throw new IllegalArgumentException("Only SimpleBigDecimal of same scale allowed in arithmetic operations");
        }
    }

    public s add(BigInteger bigInteger) {
        return new s(this.f35794a.add(bigInteger.shiftLeft(this.f35795b)), this.f35795b);
    }

    public s adjustScale(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("scale may not be negative");
        }
        int i11 = this.f35795b;
        return i10 == i11 ? this : new s(this.f35794a.shiftLeft(i10 - i11), i10);
    }

    public int compareTo(BigInteger bigInteger) {
        return this.f35794a.compareTo(bigInteger.shiftLeft(this.f35795b));
    }

    public s divide(BigInteger bigInteger) {
        return new s(this.f35794a.divide(bigInteger), this.f35795b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return this.f35794a.equals(sVar.f35794a) && this.f35795b == sVar.f35795b;
    }

    public BigInteger floor() {
        return this.f35794a.shiftRight(this.f35795b);
    }

    public int getScale() {
        return this.f35795b;
    }

    public int hashCode() {
        return this.f35794a.hashCode() ^ this.f35795b;
    }

    public int intValue() {
        return floor().intValue();
    }

    public long longValue() {
        return floor().longValue();
    }

    public s multiply(BigInteger bigInteger) {
        return new s(this.f35794a.multiply(bigInteger), this.f35795b);
    }

    public s negate() {
        return new s(this.f35794a.negate(), this.f35795b);
    }

    public BigInteger round() {
        return add(new s(d.ONE, 1).adjustScale(this.f35795b)).floor();
    }

    public s shiftLeft(int i10) {
        return new s(this.f35794a.shiftLeft(i10), this.f35795b);
    }

    public s subtract(BigInteger bigInteger) {
        return new s(this.f35794a.subtract(bigInteger.shiftLeft(this.f35795b)), this.f35795b);
    }

    public String toString() {
        if (this.f35795b == 0) {
            return this.f35794a.toString();
        }
        BigInteger bigIntegerFloor = floor();
        BigInteger bigIntegerSubtract = this.f35794a.subtract(bigIntegerFloor.shiftLeft(this.f35795b));
        if (this.f35794a.signum() == -1) {
            bigIntegerSubtract = d.ONE.shiftLeft(this.f35795b).subtract(bigIntegerSubtract);
        }
        if (bigIntegerFloor.signum() == -1 && !bigIntegerSubtract.equals(d.ZERO)) {
            bigIntegerFloor = bigIntegerFloor.add(d.ONE);
        }
        String string = bigIntegerFloor.toString();
        char[] cArr = new char[this.f35795b];
        String string2 = bigIntegerSubtract.toString(2);
        int length = string2.length();
        int i10 = this.f35795b - length;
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

    public s add(s sVar) {
        a(sVar);
        return new s(this.f35794a.add(sVar.f35794a), this.f35795b);
    }

    public int compareTo(s sVar) {
        a(sVar);
        return this.f35794a.compareTo(sVar.f35794a);
    }

    public s divide(s sVar) {
        a(sVar);
        return new s(this.f35794a.shiftLeft(this.f35795b).divide(sVar.f35794a), this.f35795b);
    }

    public s multiply(s sVar) {
        a(sVar);
        BigInteger bigIntegerMultiply = this.f35794a.multiply(sVar.f35794a);
        int i10 = this.f35795b;
        return new s(bigIntegerMultiply, i10 + i10);
    }

    public s subtract(s sVar) {
        return add(sVar.negate());
    }
}
