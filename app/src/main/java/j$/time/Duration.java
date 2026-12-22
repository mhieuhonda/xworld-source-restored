package j$.time;

import j$.time.temporal.ChronoUnit;
import j$.time.temporal.TemporalAmount;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class Duration implements TemporalAmount, Comparable<Duration>, Serializable {
    public static final Duration ZERO = new Duration(0, 0);
    private static final long serialVersionUID = 3078945930695997490L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f28661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f28662b;

    static {
        BigInteger.valueOf(1000000000L);
    }

    public static Duration ofMinutes(long j10) {
        return g(j$.com.android.tools.r8.a.N(j10, 60), 0);
    }

    public static Duration ofMillis(long j10) {
        long j11 = j10 / 1000;
        int i10 = (int) (j10 % 1000);
        if (i10 < 0) {
            i10 += 1000;
            j11--;
        }
        return g(j11, i10 * kotlin.time.g.NANOS_IN_MILLIS);
    }

    public static Duration ofNanos(long j10) {
        long j11 = j10 / 1000000000;
        int i10 = (int) (j10 % 1000000000);
        if (i10 < 0) {
            i10 = (int) (((long) i10) + 1000000000);
            j11--;
        }
        return g(j11, i10);
    }

    public static Duration g(long j10, int i10) {
        if ((((long) i10) | j10) == 0) {
            return ZERO;
        }
        return new Duration(j10, i10);
    }

    public Duration(long j10, int i10) {
        this.f28661a = j10;
        this.f28662b = i10;
    }

    public boolean isZero() {
        return (this.f28661a | ((long) this.f28662b)) == 0;
    }

    public boolean isNegative() {
        return this.f28661a < 0;
    }

    public long getSeconds() {
        return this.f28661a;
    }

    public int getNano() {
        return this.f28662b;
    }

    @Override // j$.time.temporal.TemporalAmount
    public final j$.time.temporal.l e(j$.time.temporal.l lVar) {
        long j10 = this.f28661a;
        if (j10 != 0) {
            lVar = lVar.b(j10, ChronoUnit.SECONDS);
        }
        int i10 = this.f28662b;
        return i10 != 0 ? lVar.b(i10, ChronoUnit.NANOS) : lVar;
    }

    @Override // j$.time.temporal.TemporalAmount
    public final j$.time.temporal.l f(Instant instant) {
        long j10 = this.f28661a;
        Instant instantT = instant;
        if (j10 != 0) {
            instantT = instant.t(j10, ChronoUnit.SECONDS);
        }
        int i10 = this.f28662b;
        if (i10 == 0) {
            return instantT;
        }
        return instantT.t(i10, ChronoUnit.NANOS);
    }

    public long toMillis() {
        long j10 = this.f28661a;
        long j11 = this.f28662b;
        if (j10 < 0) {
            j10++;
            j11 -= 1000000000;
        }
        return j$.com.android.tools.r8.a.H(j$.com.android.tools.r8.a.N(j10, 1000), j11 / 1000000);
    }

    public long toNanos() {
        long j10 = this.f28661a;
        long j11 = this.f28662b;
        if (j10 < 0) {
            j10++;
            j11 -= 1000000000;
        }
        return j$.com.android.tools.r8.a.H(j$.com.android.tools.r8.a.N(j10, 1000000000L), j11);
    }

    @Override // java.lang.Comparable
    public int compareTo(Duration duration) {
        int iCompare = Long.compare(this.f28661a, duration.f28661a);
        return iCompare != 0 ? iCompare : this.f28662b - duration.f28662b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Duration) {
            Duration duration = (Duration) obj;
            if (this.f28661a == duration.f28661a && this.f28662b == duration.f28662b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j10 = this.f28661a;
        return (this.f28662b * 51) + ((int) (j10 ^ (j10 >>> 32)));
    }

    public final String toString() {
        if (this == ZERO) {
            return "PT0S";
        }
        long j10 = this.f28661a;
        if (j10 < 0 && this.f28662b > 0) {
            j10++;
        }
        long j11 = j10 / 3600;
        int i10 = (int) ((j10 % 3600) / 60);
        int i11 = (int) (j10 % 60);
        StringBuilder sb2 = new StringBuilder(24);
        sb2.append("PT");
        if (j11 != 0) {
            sb2.append(j11);
            sb2.append('H');
        }
        if (i10 != 0) {
            sb2.append(i10);
            sb2.append('M');
        }
        if (i11 == 0 && this.f28662b == 0 && sb2.length() > 2) {
            return sb2.toString();
        }
        if (this.f28661a < 0 && this.f28662b > 0 && i11 == 0) {
            sb2.append("-0");
        } else {
            sb2.append(i11);
        }
        if (this.f28662b > 0) {
            int length = sb2.length();
            if (this.f28661a < 0) {
                sb2.append(2000000000 - ((long) this.f28662b));
            } else {
                sb2.append(((long) this.f28662b) + 1000000000);
            }
            while (sb2.charAt(sb2.length() - 1) == '0') {
                sb2.setLength(sb2.length() - 1);
            }
            sb2.setCharAt(length, he.e.EXTENSION_SEPARATOR);
        }
        sb2.append('S');
        return sb2.toString();
    }

    private Object writeReplace() {
        return new o((byte) 1, this);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }
}
