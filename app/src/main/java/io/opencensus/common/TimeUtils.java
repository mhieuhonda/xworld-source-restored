package io.opencensus.common;

import java.math.BigInteger;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: classes6.dex */
final class TimeUtils {
    static final int MAX_NANOS = 999999999;
    static final long MAX_SECONDS = 315576000000L;
    static final long MILLIS_PER_SECOND = 1000;
    static final long NANOS_PER_MILLI = 1000000;
    static final long NANOS_PER_SECOND = 1000000000;
    private static final BigInteger MAX_LONG_VALUE = BigInteger.valueOf(LongCompanionObject.MAX_VALUE);
    private static final BigInteger MIN_LONG_VALUE = BigInteger.valueOf(Long.MIN_VALUE);

    private TimeUtils() {
    }

    public static long checkedAdd(long j10, long j11) {
        BigInteger bigIntegerAdd = BigInteger.valueOf(j10).add(BigInteger.valueOf(j11));
        if (bigIntegerAdd.compareTo(MAX_LONG_VALUE) <= 0 && bigIntegerAdd.compareTo(MIN_LONG_VALUE) >= 0) {
            return j10 + j11;
        }
        throw new ArithmeticException("Long sum overflow: x=" + j10 + ", y=" + j11);
    }

    public static int compareLongs(long j10, long j11) {
        if (j10 < j11) {
            return -1;
        }
        return j10 == j11 ? 0 : 1;
    }
}
