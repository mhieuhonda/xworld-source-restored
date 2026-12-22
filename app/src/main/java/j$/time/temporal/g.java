package j$.time.temporal;

import j$.time.DayOfWeek;
import j$.time.LocalDate;
import j$.time.chrono.Chronology;
import j$.time.format.A;
import j$.time.format.B;
import java.util.Map;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public abstract class g implements p {
    public static final g DAY_OF_QUARTER;
    public static final g QUARTER_OF_YEAR;
    public static final g WEEK_BASED_YEAR;
    public static final g WEEK_OF_WEEK_BASED_YEAR;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f28918a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ g[] f28919b;

    public /* synthetic */ m g(Map map, A a10, B b10) {
        return null;
    }

    @Override // j$.time.temporal.p
    public final boolean isDateBased() {
        return true;
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) f28919b.clone();
    }

    static {
        g gVar = new g() { // from class: j$.time.temporal.c
            @Override // j$.time.temporal.p
            public final t range() {
                return t.g(1L, 90L, 92L);
            }

            @Override // j$.time.temporal.p
            public final boolean e(m mVar) {
                if (!mVar.c(a.DAY_OF_YEAR) || !mVar.c(a.MONTH_OF_YEAR) || !mVar.c(a.YEAR)) {
                    return false;
                }
                g gVar2 = i.f28922a;
                return Chronology.CC.a(mVar).equals(j$.time.chrono.p.f28741d);
            }

            @Override // j$.time.temporal.p
            public final t f(m mVar) {
                if (!e(mVar)) {
                    throw new s("Unsupported field: DayOfQuarter");
                }
                long jX = mVar.x(g.QUARTER_OF_YEAR);
                if (jX == 1) {
                    return j$.time.chrono.p.f28741d.H(mVar.x(a.YEAR)) ? t.f(1L, 91L) : t.f(1L, 90L);
                }
                if (jX == 2) {
                    return t.f(1L, 91L);
                }
                if (jX == 3 || jX == 4) {
                    return t.f(1L, 92L);
                }
                return range();
            }

            @Override // j$.time.temporal.p
            public final long j(m mVar) {
                if (!e(mVar)) {
                    throw new s("Unsupported field: DayOfQuarter");
                }
                return mVar.e(a.DAY_OF_YEAR) - g.f28918a[((mVar.e(a.MONTH_OF_YEAR) - 1) / 3) + (j$.time.chrono.p.f28741d.H(mVar.x(a.YEAR)) ? 4 : 0)];
            }

            @Override // j$.time.temporal.p
            public final l t(l lVar, long j10) {
                long j11 = j(lVar);
                range().b(j10, this);
                a aVar = a.DAY_OF_YEAR;
                return lVar.a((j10 - j11) + lVar.x(aVar), aVar);
            }

            @Override // j$.time.temporal.g, j$.time.temporal.p
            public final m g(Map map, A a10, B b10) {
                LocalDate localDatePlusMonths;
                long jO;
                a aVar = a.YEAR;
                Long l10 = (Long) map.get(aVar);
                p pVar = g.QUARTER_OF_YEAR;
                Long l11 = (Long) map.get(pVar);
                if (l10 == null || l11 == null) {
                    return null;
                }
                int iA = aVar.f28916b.a(l10.longValue(), aVar);
                long jLongValue = ((Long) map.get(g.DAY_OF_QUARTER)).longValue();
                g gVar2 = i.f28922a;
                if (!Chronology.CC.a(a10).equals(j$.time.chrono.p.f28741d)) {
                    throw new j$.time.b("Resolve requires IsoChronology");
                }
                if (b10 == B.LENIENT) {
                    localDatePlusMonths = LocalDate.of(iA, 1, 1).plusMonths(j$.com.android.tools.r8.a.N(j$.com.android.tools.r8.a.O(l11.longValue(), 1L), 3));
                    jO = j$.com.android.tools.r8.a.O(jLongValue, 1L);
                } else {
                    LocalDate localDateOf = LocalDate.of(iA, ((pVar.range().a(l11.longValue(), pVar) - 1) * 3) + 1, 1);
                    if (jLongValue < 1 || jLongValue > 90) {
                        if (b10 == B.STRICT) {
                            f(localDateOf).b(jLongValue, this);
                        } else {
                            range().b(jLongValue, this);
                        }
                    }
                    localDatePlusMonths = localDateOf;
                    jO = jLongValue - 1;
                }
                map.remove(this);
                map.remove(aVar);
                map.remove(pVar);
                return localDatePlusMonths.T(jO);
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "DayOfQuarter";
            }
        };
        DAY_OF_QUARTER = gVar;
        g gVar2 = new g() { // from class: j$.time.temporal.d
            @Override // j$.time.temporal.p
            public final t range() {
                return t.f(1L, 4L);
            }

            @Override // j$.time.temporal.p
            public final boolean e(m mVar) {
                if (!mVar.c(a.MONTH_OF_YEAR)) {
                    return false;
                }
                g gVar3 = i.f28922a;
                return Chronology.CC.a(mVar).equals(j$.time.chrono.p.f28741d);
            }

            @Override // j$.time.temporal.p
            public final long j(m mVar) {
                if (!e(mVar)) {
                    throw new s("Unsupported field: QuarterOfYear");
                }
                return (mVar.x(a.MONTH_OF_YEAR) + 2) / 3;
            }

            @Override // j$.time.temporal.p
            public final t f(m mVar) {
                if (!e(mVar)) {
                    throw new s("Unsupported field: QuarterOfYear");
                }
                return range();
            }

            @Override // j$.time.temporal.p
            public final l t(l lVar, long j10) {
                long j11 = j(lVar);
                range().b(j10, this);
                a aVar = a.MONTH_OF_YEAR;
                return lVar.a(((j10 - j11) * 3) + lVar.x(aVar), aVar);
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "QuarterOfYear";
            }
        };
        QUARTER_OF_YEAR = gVar2;
        g gVar3 = new g() { // from class: j$.time.temporal.e
            @Override // j$.time.temporal.p
            public final t range() {
                return t.g(1L, 52L, 53L);
            }

            @Override // j$.time.temporal.p
            public final boolean e(m mVar) {
                if (!mVar.c(a.EPOCH_DAY)) {
                    return false;
                }
                g gVar4 = i.f28922a;
                return Chronology.CC.a(mVar).equals(j$.time.chrono.p.f28741d);
            }

            @Override // j$.time.temporal.p
            public final t f(m mVar) {
                if (e(mVar)) {
                    return g.J(LocalDate.K(mVar));
                }
                throw new s("Unsupported field: WeekOfWeekBasedYear");
            }

            @Override // j$.time.temporal.p
            public final long j(m mVar) {
                if (!e(mVar)) {
                    throw new s("Unsupported field: WeekOfWeekBasedYear");
                }
                return g.w(LocalDate.K(mVar));
            }

            @Override // j$.time.temporal.p
            public final l t(l lVar, long j10) {
                range().b(j10, this);
                return lVar.b(j$.com.android.tools.r8.a.O(j10, j(lVar)), ChronoUnit.WEEKS);
            }

            @Override // j$.time.temporal.g, j$.time.temporal.p
            public final m g(Map map, A a10, B b10) {
                LocalDate localDateA;
                long j10;
                long j11;
                p pVar = g.WEEK_BASED_YEAR;
                Long l10 = (Long) map.get(pVar);
                a aVar = a.DAY_OF_WEEK;
                Long l11 = (Long) map.get(aVar);
                if (l10 == null || l11 == null) {
                    return null;
                }
                int iA = pVar.range().a(l10.longValue(), pVar);
                long jLongValue = ((Long) map.get(g.WEEK_OF_WEEK_BASED_YEAR)).longValue();
                g gVar4 = i.f28922a;
                if (!Chronology.CC.a(a10).equals(j$.time.chrono.p.f28741d)) {
                    throw new j$.time.b("Resolve requires IsoChronology");
                }
                LocalDate localDateOf = LocalDate.of(iA, 1, 4);
                if (b10 == B.LENIENT) {
                    long jLongValue2 = l11.longValue();
                    if (jLongValue2 > 7) {
                        long j12 = jLongValue2 - 1;
                        j10 = 1;
                        localDateOf = localDateOf.U(j12 / 7);
                        j11 = j12 % 7;
                    } else {
                        j10 = 1;
                        if (jLongValue2 < 1) {
                            localDateOf = localDateOf.U(j$.com.android.tools.r8.a.O(jLongValue2, 7L) / 7);
                            j11 = (jLongValue2 + 6) % 7;
                        }
                        localDateA = localDateOf.U(j$.com.android.tools.r8.a.O(jLongValue, j10)).a(jLongValue2, aVar);
                    }
                    jLongValue2 = j11 + j10;
                    localDateA = localDateOf.U(j$.com.android.tools.r8.a.O(jLongValue, j10)).a(jLongValue2, aVar);
                } else {
                    int iA2 = aVar.f28916b.a(l11.longValue(), aVar);
                    if (jLongValue < 1 || jLongValue > 52) {
                        if (b10 == B.STRICT) {
                            g.J(localDateOf).b(jLongValue, this);
                        } else {
                            range().b(jLongValue, this);
                        }
                    }
                    localDateA = localDateOf.U(jLongValue - 1).a(iA2, aVar);
                }
                map.remove(this);
                map.remove(pVar);
                map.remove(aVar);
                return localDateA;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "WeekOfWeekBasedYear";
            }
        };
        WEEK_OF_WEEK_BASED_YEAR = gVar3;
        g gVar4 = new g() { // from class: j$.time.temporal.f
            @Override // j$.time.temporal.p
            public final t range() {
                return a.YEAR.f28916b;
            }

            @Override // j$.time.temporal.p
            public final boolean e(m mVar) {
                if (!mVar.c(a.EPOCH_DAY)) {
                    return false;
                }
                g gVar5 = i.f28922a;
                return Chronology.CC.a(mVar).equals(j$.time.chrono.p.f28741d);
            }

            @Override // j$.time.temporal.p
            public final long j(m mVar) {
                if (e(mVar)) {
                    return g.x(LocalDate.K(mVar));
                }
                throw new s("Unsupported field: WeekBasedYear");
            }

            @Override // j$.time.temporal.p
            public final t f(m mVar) {
                if (!e(mVar)) {
                    throw new s("Unsupported field: WeekBasedYear");
                }
                return range();
            }

            @Override // j$.time.temporal.p
            public final l t(l lVar, long j10) {
                if (!e(lVar)) {
                    throw new s("Unsupported field: WeekBasedYear");
                }
                int iA = a.YEAR.f28916b.a(j10, g.WEEK_BASED_YEAR);
                LocalDate localDateK = LocalDate.K(lVar);
                int iE = localDateK.e(a.DAY_OF_WEEK);
                int iW = g.w(localDateK);
                if (iW == 53 && g.I(iA) == 52) {
                    iW = 52;
                }
                return lVar.s(LocalDate.of(iA, 1, 4).T(((iW - 1) * 7) + (iE - r6.e(r0))));
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "WeekBasedYear";
            }
        };
        WEEK_BASED_YEAR = gVar4;
        f28919b = new g[]{gVar, gVar2, gVar3, gVar4};
        f28918a = new int[]{0, 90, 181, 273, 0, 91, 182, 274};
    }

    public static t J(LocalDate localDate) {
        return t.f(1L, I(x(localDate)));
    }

    public static int I(int i10) {
        LocalDate localDateOf = LocalDate.of(i10, 1, 1);
        if (localDateOf.getDayOfWeek() != DayOfWeek.THURSDAY) {
            return (localDateOf.getDayOfWeek() == DayOfWeek.WEDNESDAY && localDateOf.k()) ? 53 : 52;
        }
        return 53;
    }

    public static int w(LocalDate localDate) {
        int iOrdinal = localDate.getDayOfWeek().ordinal();
        int iM = localDate.M() - 1;
        int i10 = (3 - iOrdinal) + iM;
        int i11 = i10 - ((i10 / 7) * 7);
        int i12 = i11 - 3;
        if (i12 < -3) {
            i12 = i11 + 4;
        }
        if (iM >= i12) {
            int i13 = ((iM - i12) / 7) + 1;
            if (i13 != 53 || i12 == -3 || (i12 == -2 && localDate.k())) {
                return i13;
            }
            return 1;
        }
        if (localDate.M() != 180) {
            localDate = LocalDate.R(localDate.f28668a, 180);
        }
        return (int) J(localDate.V(-1L)).f28943d;
    }

    public static int x(LocalDate localDate) {
        int year = localDate.getYear();
        int iM = localDate.M();
        if (iM <= 3) {
            return iM - localDate.getDayOfWeek().ordinal() < -2 ? year - 1 : year;
        }
        if (iM >= 363) {
            return ((iM - 363) - (localDate.k() ? 1 : 0)) - localDate.getDayOfWeek().ordinal() >= 0 ? year + 1 : year;
        }
        return year;
    }
}
