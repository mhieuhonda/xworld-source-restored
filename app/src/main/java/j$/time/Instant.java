package j$.time;

import j$.time.format.DateTimeFormatter;
import j$.time.temporal.ChronoUnit;
import j$.time.temporal.TemporalAmount;
import j$.util.Objects;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: classes2.dex */
public final class Instant implements j$.time.temporal.l, j$.time.temporal.n, Comparable<Instant>, Serializable {
    private static final long serialVersionUID = -665713676816604388L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f28664a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f28665b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Instant f28663c = new Instant(0, 0);
    public static final Instant MIN = ofEpochSecond(-31557014167219200L, 0);
    public static final Instant MAX = ofEpochSecond(31556889864403199L, 999999999);

    @Override // java.lang.Comparable
    public final int compareTo(Instant instant) {
        Instant instant2 = instant;
        int iCompare = Long.compare(this.f28664a, instant2.f28664a);
        return iCompare != 0 ? iCompare : this.f28665b - instant2.f28665b;
    }

    public static Instant now() {
        return Clock.systemUTC().instant();
    }

    public static Instant ofEpochSecond(long j10) {
        return I(j10, 0);
    }

    public static Instant ofEpochSecond(long j10, long j11) {
        return I(j$.com.android.tools.r8.a.H(j10, j$.com.android.tools.r8.a.M(j11, 1000000000L)), (int) j$.com.android.tools.r8.a.L(j11, 1000000000L));
    }

    public static Instant ofEpochMilli(long j10) {
        long j11 = 1000;
        return I(j$.com.android.tools.r8.a.M(j10, j11), ((int) j$.com.android.tools.r8.a.L(j10, j11)) * kotlin.time.g.NANOS_IN_MILLIS);
    }

    public static Instant J(j$.time.temporal.m mVar) {
        if (mVar instanceof Instant) {
            return (Instant) mVar;
        }
        Objects.requireNonNull(mVar, "temporal");
        try {
            return ofEpochSecond(mVar.x(j$.time.temporal.a.INSTANT_SECONDS), mVar.e(j$.time.temporal.a.NANO_OF_SECOND));
        } catch (b e10) {
            throw new b("Unable to obtain Instant from TemporalAccessor: " + mVar + " of type " + mVar.getClass().getName(), e10);
        }
    }

    public static Instant parse(CharSequence charSequence) {
        return (Instant) DateTimeFormatter.f28782g.b(charSequence, new d(0));
    }

    public static Instant I(long j10, int i10) {
        if ((((long) i10) | j10) == 0) {
            return f28663c;
        }
        if (j10 < -31557014167219200L || j10 > 31556889864403199L) {
            throw new b("Instant exceeds minimum or maximum instant");
        }
        return new Instant(j10, i10);
    }

    public Instant(long j10, int i10) {
        this.f28664a = j10;
        this.f28665b = i10;
    }

    @Override // j$.time.temporal.m
    public final boolean c(j$.time.temporal.p pVar) {
        return pVar instanceof j$.time.temporal.a ? pVar == j$.time.temporal.a.INSTANT_SECONDS || pVar == j$.time.temporal.a.NANO_OF_SECOND || pVar == j$.time.temporal.a.MICRO_OF_SECOND || pVar == j$.time.temporal.a.MILLI_OF_SECOND : pVar != null && pVar.e(this);
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.t g(j$.time.temporal.p pVar) {
        return j$.time.temporal.q.d(this, pVar);
    }

    @Override // j$.time.temporal.m
    public final int e(j$.time.temporal.p pVar) {
        if (!(pVar instanceof j$.time.temporal.a)) {
            return j$.time.temporal.q.d(this, pVar).a(pVar.j(this), pVar);
        }
        int i10 = e.f28760a[((j$.time.temporal.a) pVar).ordinal()];
        if (i10 == 1) {
            return this.f28665b;
        }
        if (i10 == 2) {
            return this.f28665b / 1000;
        }
        if (i10 == 3) {
            return this.f28665b / kotlin.time.g.NANOS_IN_MILLIS;
        }
        if (i10 == 4) {
            j$.time.temporal.a aVar = j$.time.temporal.a.INSTANT_SECONDS;
            aVar.f28916b.a(this.f28664a, aVar);
        }
        throw new j$.time.temporal.s(c.a("Unsupported field: ", pVar));
    }

    @Override // j$.time.temporal.m
    public final long x(j$.time.temporal.p pVar) {
        int i10;
        if (!(pVar instanceof j$.time.temporal.a)) {
            return pVar.j(this);
        }
        int i11 = e.f28760a[((j$.time.temporal.a) pVar).ordinal()];
        if (i11 == 1) {
            i10 = this.f28665b;
        } else if (i11 == 2) {
            i10 = this.f28665b / 1000;
        } else {
            if (i11 != 3) {
                if (i11 == 4) {
                    return this.f28664a;
                }
                throw new j$.time.temporal.s(c.a("Unsupported field: ", pVar));
            }
            i10 = this.f28665b / kotlin.time.g.NANOS_IN_MILLIS;
        }
        return i10;
    }

    public long getEpochSecond() {
        return this.f28664a;
    }

    public int getNano() {
        return this.f28665b;
    }

    @Override // j$.time.temporal.l
    public final j$.time.temporal.l a(long j10, j$.time.temporal.p pVar) {
        if (!(pVar instanceof j$.time.temporal.a)) {
            return (Instant) pVar.t(this, j10);
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) pVar;
        aVar.w(j10);
        int i10 = e.f28760a[aVar.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                int i11 = ((int) j10) * 1000;
                if (i11 != this.f28665b) {
                    return I(this.f28664a, i11);
                }
            } else if (i10 == 3) {
                int i12 = ((int) j10) * kotlin.time.g.NANOS_IN_MILLIS;
                if (i12 != this.f28665b) {
                    return I(this.f28664a, i12);
                }
            } else {
                if (i10 != 4) {
                    throw new j$.time.temporal.s(c.a("Unsupported field: ", pVar));
                }
                if (j10 != this.f28664a) {
                    return I(j10, this.f28665b);
                }
            }
        } else if (j10 != this.f28665b) {
            return I(this.f28664a, (int) j10);
        }
        return this;
    }

    public Instant plus(TemporalAmount temporalAmount) {
        return (Instant) temporalAmount.e(this);
    }

    @Override // j$.time.temporal.l
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public final Instant b(long j10, j$.time.temporal.r rVar) {
        if (!(rVar instanceof ChronoUnit)) {
            return (Instant) rVar.e(this, j10);
        }
        switch (e.f28761b[((ChronoUnit) rVar).ordinal()]) {
            case 1:
                return K(0L, j10);
            case 2:
                return K(j10 / 1000000, (j10 % 1000000) * 1000);
            case 3:
                return K(j10 / 1000, (j10 % 1000) * 1000000);
            case 4:
                return K(j10, 0L);
            case 5:
                return K(j$.com.android.tools.r8.a.N(j10, 60), 0L);
            case 6:
                return K(j$.com.android.tools.r8.a.N(j10, 3600), 0L);
            case 7:
                return K(j$.com.android.tools.r8.a.N(j10, 43200), 0L);
            case 8:
                return K(j$.com.android.tools.r8.a.N(j10, 86400), 0L);
            default:
                throw new j$.time.temporal.s("Unsupported unit: " + rVar);
        }
    }

    public final Instant K(long j10, long j11) {
        if ((j10 | j11) == 0) {
            return this;
        }
        return ofEpochSecond(j$.com.android.tools.r8.a.H(j$.com.android.tools.r8.a.H(this.f28664a, j10), j11 / 1000000000), ((long) this.f28665b) + (j11 % 1000000000));
    }

    public Instant minus(TemporalAmount temporalAmount) {
        return (Instant) temporalAmount.f(this);
    }

    @Override // j$.time.temporal.l
    public final j$.time.temporal.l t(long j10, ChronoUnit chronoUnit) {
        return j10 == Long.MIN_VALUE ? b(LongCompanionObject.MAX_VALUE, chronoUnit).b(1L, chronoUnit) : b(-j10, chronoUnit);
    }

    @Override // j$.time.temporal.m
    public final Object w(d dVar) {
        if (dVar == j$.time.temporal.q.f28935c) {
            return ChronoUnit.NANOS;
        }
        if (dVar == j$.time.temporal.q.f28934b || dVar == j$.time.temporal.q.f28933a || dVar == j$.time.temporal.q.f28937e || dVar == j$.time.temporal.q.f28936d || dVar == j$.time.temporal.q.f28938f || dVar == j$.time.temporal.q.f28939g) {
            return null;
        }
        return dVar.d(this);
    }

    @Override // j$.time.temporal.n
    public final j$.time.temporal.l j(j$.time.temporal.l lVar) {
        return lVar.a(this.f28664a, j$.time.temporal.a.INSTANT_SECONDS).a(this.f28665b, j$.time.temporal.a.NANO_OF_SECOND);
    }

    public OffsetDateTime atOffset(ZoneOffset zoneOffset) {
        return OffsetDateTime.I(this, zoneOffset);
    }

    public ZonedDateTime atZone(ZoneId zoneId) {
        return ZonedDateTime.ofInstant(this, zoneId);
    }

    public long toEpochMilli() {
        long j10 = this.f28664a;
        return (j10 >= 0 || this.f28665b <= 0) ? j$.com.android.tools.r8.a.H(j$.com.android.tools.r8.a.N(j10, 1000), this.f28665b / kotlin.time.g.NANOS_IN_MILLIS) : j$.com.android.tools.r8.a.H(j$.com.android.tools.r8.a.N(j10 + 1, 1000), (this.f28665b / kotlin.time.g.NANOS_IN_MILLIS) - 1000);
    }

    public boolean isAfter(Instant instant) {
        int iCompare = Long.compare(this.f28664a, instant.f28664a);
        if (iCompare == 0) {
            iCompare = this.f28665b - instant.f28665b;
        }
        return iCompare > 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Instant) {
            Instant instant = (Instant) obj;
            if (this.f28664a == instant.f28664a && this.f28665b == instant.f28665b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j10 = this.f28664a;
        return (this.f28665b * 51) + ((int) (j10 ^ (j10 >>> 32)));
    }

    public String toString() {
        return DateTimeFormatter.f28782g.a(this);
    }

    private Object writeReplace() {
        return new o((byte) 2, this);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override // j$.time.temporal.l
    /* JADX INFO: renamed from: f */
    public final j$.time.temporal.l s(LocalDate localDate) {
        return (Instant) j$.com.android.tools.r8.a.a(localDate, this);
    }
}
