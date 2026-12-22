package org.bouncycastle.math.field;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f35817a = new h(BigInteger.valueOf(2));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f35818b = new h(BigInteger.valueOf(3));

    public static g getBinaryExtensionField(int[] iArr) {
        if (iArr[0] != 0) {
            throw new IllegalArgumentException("Irreducible polynomials in GF(2) must have constant term");
        }
        for (int i10 = 1; i10 < iArr.length; i10++) {
            if (iArr[i10] <= iArr[i10 - 1]) {
                throw new IllegalArgumentException("Polynomial exponents must be monotonically increasing");
            }
        }
        return new e(f35817a, new d(iArr));
    }

    public static b getPrimeField(BigInteger bigInteger) {
        int iBitLength = bigInteger.bitLength();
        if (bigInteger.signum() <= 0 || iBitLength < 2) {
            throw new IllegalArgumentException("'characteristic' must be >= 2");
        }
        if (iBitLength < 3) {
            int iIntValueExact = org.bouncycastle.util.b.intValueExact(bigInteger);
            if (iIntValueExact == 2) {
                return f35817a;
            }
            if (iIntValueExact == 3) {
                return f35818b;
            }
        }
        return new h(bigInteger);
    }
}
