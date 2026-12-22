package io.opencensus.common;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public abstract class Duration implements Comparable<Duration> {
    public static Duration create(long j10, int i10) {
        if (j10 < -315576000000L) {
            throw new IllegalArgumentException("'seconds' is less than minimum (-315576000000): " + j10);
        }
        if (j10 > 315576000000L) {
            throw new IllegalArgumentException("'seconds' is greater than maximum (315576000000): " + j10);
        }
        if (i10 < -999999999) {
            throw new IllegalArgumentException("'nanos' is less than minimum (-999999999): " + i10);
        }
        if (i10 > 999999999) {
            throw new IllegalArgumentException("'nanos' is greater than maximum (999999999): " + i10);
        }
        if ((j10 >= 0 || i10 <= 0) && (j10 <= 0 || i10 >= 0)) {
            return new AutoValue_Duration(j10, i10);
        }
        throw new IllegalArgumentException("'seconds' and 'nanos' have inconsistent sign: seconds=" + j10 + ", nanos=" + i10);
    }

    public static Duration fromMillis(long j10) {
        return create(j10 / 1000, (int) ((j10 % 1000) * 1000000));
    }

    public abstract int getNanos();

    public abstract long getSeconds();

    public long toMillis() {
        return TimeUnit.SECONDS.toMillis(getSeconds()) + TimeUnit.NANOSECONDS.toMillis(getNanos());
    }

    @Override // java.lang.Comparable
    public int compareTo(Duration duration) {
        int iCompareLongs = TimeUtils.compareLongs(getSeconds(), duration.getSeconds());
        return iCompareLongs != 0 ? iCompareLongs : TimeUtils.compareLongs(getNanos(), duration.getNanos());
    }
}
