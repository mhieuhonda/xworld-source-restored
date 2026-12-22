package j$.time.temporal;

import j$.time.Duration;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: classes2.dex */
public enum ChronoUnit implements r {
    NANOS("Nanos", Duration.ofNanos(1)),
    MICROS("Micros", Duration.ofNanos(1000)),
    MILLIS("Millis", Duration.ofNanos(1000000)),
    SECONDS("Seconds", Duration.g(1, 0)),
    MINUTES("Minutes", Duration.g(60, 0)),
    HOURS("Hours", Duration.g(3600, 0)),
    HALF_DAYS("HalfDays", Duration.g(43200, 0)),
    DAYS("Days", Duration.g(86400, 0)),
    WEEKS("Weeks", Duration.g(604800, 0)),
    MONTHS("Months", Duration.g(2629746, 0)),
    YEARS("Years", Duration.g(31556952, 0)),
    DECADES("Decades", Duration.g(315569520, 0)),
    CENTURIES("Centuries", Duration.g(3155695200L, 0)),
    MILLENNIA("Millennia", Duration.g(31556952000L, 0)),
    ERAS("Eras", Duration.g(31556952000000000L, 0)),
    FOREVER("Forever", Duration.g(j$.com.android.tools.r8.a.H(LongCompanionObject.MAX_VALUE, j$.com.android.tools.r8.a.M(999999999, 1000000000)), (int) j$.com.android.tools.r8.a.L(999999999, 1000000000)));


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28904a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Duration f28905b;

    ChronoUnit(String str, Duration duration) {
        this.f28904a = str;
        this.f28905b = duration;
    }

    public Duration getDuration() {
        return this.f28905b;
    }

    @Override // j$.time.temporal.r
    public final l e(l lVar, long j10) {
        return lVar.b(j10, this);
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f28904a;
    }
}
