package j$.time.temporal;

import j$.time.chrono.Chronology;
import j$.time.format.A;
import j$.time.format.B;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public enum j implements p {
    JULIAN_DAY("JulianDay", 2440588),
    MODIFIED_JULIAN_DAY("ModifiedJulianDay", 40587),
    RATA_DIE("RataDie", 719163);

    private static final long serialVersionUID = -7501623920830201812L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient String f28927a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final transient t f28928b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient long f28929c;

    @Override // j$.time.temporal.p
    public final boolean isDateBased() {
        return true;
    }

    static {
        ChronoUnit chronoUnit = ChronoUnit.NANOS;
    }

    j(String str, long j10) {
        this.f28927a = str;
        this.f28928b = t.f((-365243219162L) + j10, 365241780471L + j10);
        this.f28929c = j10;
    }

    @Override // j$.time.temporal.p
    public final t range() {
        return this.f28928b;
    }

    @Override // j$.time.temporal.p
    public final l t(l lVar, long j10) {
        if (!this.f28928b.e(j10)) {
            throw new j$.time.b("Invalid value: " + this.f28927a + " " + j10);
        }
        return lVar.a(j$.com.android.tools.r8.a.O(j10, this.f28929c), a.EPOCH_DAY);
    }

    @Override // j$.time.temporal.p
    public final boolean e(m mVar) {
        return mVar.c(a.EPOCH_DAY);
    }

    @Override // j$.time.temporal.p
    public final t f(m mVar) {
        if (mVar.c(a.EPOCH_DAY)) {
            return this.f28928b;
        }
        throw new j$.time.b("Unsupported field: " + this);
    }

    @Override // j$.time.temporal.p
    public final long j(m mVar) {
        return mVar.x(a.EPOCH_DAY) + this.f28929c;
    }

    @Override // j$.time.temporal.p
    public final m g(Map map, A a10, B b10) {
        long jLongValue = ((Long) map.remove(this)).longValue();
        Chronology chronologyA = Chronology.CC.a(a10);
        B b11 = B.LENIENT;
        long j10 = this.f28929c;
        if (b10 == b11) {
            return chronologyA.d(j$.com.android.tools.r8.a.O(jLongValue, j10));
        }
        this.f28928b.b(jLongValue, this);
        return chronologyA.d(jLongValue - j10);
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f28927a;
    }
}
