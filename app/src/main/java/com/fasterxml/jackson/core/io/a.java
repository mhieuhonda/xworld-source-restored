package com.fasterxml.jackson.core.io;

import java.math.BigDecimal;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final char[] f17916a;

    public a(char[] cArr) {
        this.f17916a = cArr;
    }

    public static BigDecimal parse(String str) {
        return parse(str.toCharArray());
    }

    public final int a(int i10, long j10) {
        long j11 = ((long) i10) - j10;
        if (j11 <= 2147483647L && j11 >= -2147483648L) {
            return (int) j11;
        }
        throw new NumberFormatException("Scale out of range: " + j11 + " while adjusting scale " + i10 + " to exponent " + j10);
    }

    public final BigDecimal b(int i10) {
        int i11;
        BigDecimal bigDecimalC;
        int length = this.f17916a.length;
        int i12 = -1;
        int i13 = -1;
        int iA = 0;
        boolean z10 = false;
        boolean z11 = false;
        int i14 = 0;
        boolean z12 = false;
        for (int i15 = 0; i15 < length; i15++) {
            char c10 = this.f17916a[i15];
            if (c10 != '+') {
                if (c10 == 'E' || c10 == 'e') {
                    if (i12 >= 0) {
                        throw new NumberFormatException("Multiple exponent markers");
                    }
                    i12 = i15;
                } else if (c10 != '-') {
                    if (c10 == '.') {
                        if (i13 >= 0) {
                            throw new NumberFormatException("Multiple decimal points");
                        }
                        i13 = i15;
                    } else if (i13 >= 0 && i12 == -1) {
                        iA++;
                    }
                } else if (i12 >= 0) {
                    if (z11) {
                        throw new NumberFormatException("Multiple signs in exponent");
                    }
                    z11 = true;
                } else {
                    if (z10) {
                        throw new NumberFormatException("Multiple signs in number");
                    }
                    i14 = i15 + 1;
                    z10 = true;
                    z12 = true;
                }
            } else if (i12 >= 0) {
                if (z11) {
                    throw new NumberFormatException("Multiple signs in exponent");
                }
                z11 = true;
            } else {
                if (z10) {
                    throw new NumberFormatException("Multiple signs in number");
                }
                i14 = i15 + 1;
                z10 = true;
            }
        }
        if (i12 >= 0) {
            i11 = Integer.parseInt(new String(this.f17916a, i12 + 1, (length - i12) - 1));
            iA = a(iA, i11);
            length = i12;
        } else {
            i11 = 0;
        }
        if (i13 >= 0) {
            int i16 = (length - i13) - 1;
            bigDecimalC = c(i14, i13 - i14, i11, i10).add(c(i13 + 1, i16, i11 - i16, i10));
        } else {
            bigDecimalC = c(i14, length - i14, i11, i10);
        }
        if (iA != 0) {
            bigDecimalC = bigDecimalC.setScale(iA);
        }
        return z12 ? bigDecimalC.negate() : bigDecimalC;
    }

    public final BigDecimal c(int i10, int i11, int i12, int i13) {
        if (i11 <= i13) {
            return i11 == 0 ? BigDecimal.ZERO : new BigDecimal(this.f17916a, i10, i11).movePointRight(i12);
        }
        int i14 = i11 / 2;
        return c(i10, i14, (i12 + i11) - i14, i13).add(c(i10 + i14, i11 - i14, i12, i13));
    }

    public static BigDecimal parse(char[] cArr, int i10, int i11) {
        if (i10 > 0 || i11 != cArr.length) {
            cArr = Arrays.copyOfRange(cArr, i10, i11 + i10);
        }
        return parse(cArr);
    }

    public static BigDecimal parse(char[] cArr) {
        String str;
        int length = cArr.length;
        try {
            if (length < 500) {
                return new BigDecimal(cArr);
            }
            return new a(cArr).b(length / 10);
        } catch (NumberFormatException e10) {
            String message = e10.getMessage();
            if (message == null) {
                message = "Not a valid number representation";
            }
            if (cArr.length <= 1000) {
                str = new String(cArr);
            } else {
                str = new String(Arrays.copyOfRange(cArr, 0, 1000)) + "(truncated, full length is " + cArr.length + " chars)";
            }
            throw new NumberFormatException("Value \"" + str + "\" can not be represented as `java.math.BigDecimal`, reason: " + message);
        }
    }
}
