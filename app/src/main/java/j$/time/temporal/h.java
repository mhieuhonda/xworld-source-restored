package j$.time.temporal;

import j$.time.Duration;

/* JADX INFO: loaded from: classes2.dex */
public enum h implements r {
    WEEK_BASED_YEARS("WeekBasedYears"),
    QUARTER_YEARS("QuarterYears");


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28921a;

    static {
        Duration.g(31556952L, 0);
        Duration.g(7889238L, 0);
    }

    h(String str) {
        this.f28921a = str;
    }

    @Override // j$.time.temporal.r
    public final l e(l lVar, long j10) {
        int i10 = b.f28917a[ordinal()];
        if (i10 == 1) {
            return lVar.a(j$.com.android.tools.r8.a.H(lVar.e(r0), j10), i.f28924c);
        }
        if (i10 == 2) {
            return lVar.b(j10 / 4, ChronoUnit.YEARS).b((j10 % 4) * 3, ChronoUnit.MONTHS);
        }
        throw new IllegalStateException("Unreachable");
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f28921a;
    }
}
