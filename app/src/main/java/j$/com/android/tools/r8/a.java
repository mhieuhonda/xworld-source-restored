package j$.com.android.tools.r8;

import j$.time.Instant;
import j$.time.ZoneOffset;
import j$.time.c;
import j$.time.chrono.AbstractC1202a;
import j$.time.chrono.AbstractC1208g;
import j$.time.chrono.ChronoLocalDate;
import j$.time.chrono.ChronoLocalDateTime;
import j$.time.chrono.ChronoZonedDateTime;
import j$.time.chrono.j;
import j$.time.d;
import j$.time.temporal.ChronoUnit;
import j$.time.temporal.l;
import j$.time.temporal.p;
import j$.time.temporal.q;
import j$.time.temporal.s;
import j$.util.D;
import j$.util.G;
import j$.util.J;
import j$.util.Objects;
import j$.util.Spliterator;
import j$.util.concurrent.k;
import j$.util.n0;
import java.text.SimpleDateFormat;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.OptionalLong;
import java.util.TimeZone;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
import java.util.function.IntConsumer;
import java.util.function.LongConsumer;
import kotlinx.serialization.json.internal.b;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class a {
    public static /* synthetic */ int G(long j10) {
        int i10 = (int) j10;
        if (j10 == i10) {
            return i10;
        }
        throw new ArithmeticException();
    }

    public static /* synthetic */ long H(long j10, long j11) {
        long j12 = j10 + j11;
        if (((j11 ^ j10) < 0) || ((j10 ^ j12) >= 0)) {
            return j12;
        }
        throw new ArithmeticException();
    }

    public static /* synthetic */ List I(Object[] objArr) {
        ArrayList arrayList = new ArrayList(objArr.length);
        for (Object obj : objArr) {
            arrayList.add(Objects.requireNonNull(obj));
        }
        return Collections.unmodifiableList(arrayList);
    }

    public static /* synthetic */ Map.Entry J(Object obj, Object obj2) {
        return new AbstractMap.SimpleImmutableEntry(Objects.requireNonNull(obj), Objects.requireNonNull(obj2));
    }

    public static /* synthetic */ boolean K(Unsafe unsafe, Object obj, long j10, k kVar) {
        while (true) {
            Unsafe unsafe2 = unsafe;
            Object obj2 = obj;
            long j11 = j10;
            k kVar2 = kVar;
            if (unsafe2.compareAndSwapObject(obj2, j11, (Object) null, kVar2)) {
                return true;
            }
            if (unsafe2.getObject(obj2, j11) != null) {
                return false;
            }
            unsafe = unsafe2;
            obj = obj2;
            j10 = j11;
            kVar = kVar2;
        }
    }

    public static /* synthetic */ long L(long j10, long j11) {
        long j12 = j10 % j11;
        if (j12 == 0) {
            return 0L;
        }
        return (((j10 ^ j11) >> 63) | 1) > 0 ? j12 : j12 + j11;
    }

    public static /* synthetic */ long M(long j10, long j11) {
        long j12 = j10 / j11;
        return (j10 - (j11 * j12) != 0 && (((j10 ^ j11) >> 63) | 1) < 0) ? j12 - 1 : j12;
    }

    public static /* synthetic */ long N(long j10, long j11) {
        int iNumberOfLeadingZeros = Long.numberOfLeadingZeros(~j11) + Long.numberOfLeadingZeros(j11) + Long.numberOfLeadingZeros(~j10) + Long.numberOfLeadingZeros(j10);
        if (iNumberOfLeadingZeros > 65) {
            return j10 * j11;
        }
        if (iNumberOfLeadingZeros >= 64) {
            if ((j11 != Long.MIN_VALUE) | (j10 >= 0)) {
                long j12 = j10 * j11;
                if (j10 == 0 || j12 / j10 == j11) {
                    return j12;
                }
            }
        }
        throw new ArithmeticException();
    }

    public static /* synthetic */ long O(long j10, long j11) {
        long j12 = j10 - j11;
        if (((j11 ^ j10) >= 0) || ((j10 ^ j12) >= 0)) {
            return j12;
        }
        throw new ArithmeticException();
    }

    public static Optional C(j$.util.Optional optional) {
        if (optional == null) {
            return null;
        }
        if (optional.isPresent()) {
            return Optional.of(optional.get());
        }
        return Optional.empty();
    }

    public static j$.util.Optional y(Optional optional) {
        if (optional == null) {
            return null;
        }
        if (optional.isPresent()) {
            return j$.util.Optional.of(optional.get());
        }
        return j$.util.Optional.empty();
    }

    public static OptionalDouble D(j$.util.OptionalDouble optionalDouble) {
        if (optionalDouble == null) {
            return null;
        }
        if (optionalDouble.isPresent()) {
            return OptionalDouble.of(optionalDouble.getAsDouble());
        }
        return OptionalDouble.empty();
    }

    public static j$.util.OptionalDouble z(OptionalDouble optionalDouble) {
        if (optionalDouble == null) {
            return null;
        }
        if (optionalDouble.isPresent()) {
            return j$.util.OptionalDouble.of(optionalDouble.getAsDouble());
        }
        return j$.util.OptionalDouble.empty();
    }

    public static OptionalLong F(j$.util.OptionalLong optionalLong) {
        if (optionalLong == null) {
            return null;
        }
        if (optionalLong.isPresent()) {
            return OptionalLong.of(optionalLong.getAsLong());
        }
        return OptionalLong.empty();
    }

    public static j$.util.OptionalLong B(OptionalLong optionalLong) {
        if (optionalLong == null) {
            return null;
        }
        if (optionalLong.isPresent()) {
            return j$.util.OptionalLong.of(optionalLong.getAsLong());
        }
        return j$.util.OptionalLong.empty();
    }

    public static String x(long j10, String str, Locale locale) {
        TimeZone timeZone = TimeZone.getTimeZone("UTC");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str, locale);
        simpleDateFormat.setTimeZone(timeZone);
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeZone(timeZone);
        calendar.set(0, (int) j10, 0, 0, 0, 0);
        return simpleDateFormat.format(calendar.getTime());
    }

    public static OptionalInt E(j$.util.OptionalInt optionalInt) {
        if (optionalInt == null) {
            return null;
        }
        if (optionalInt.isPresent()) {
            return OptionalInt.of(optionalInt.getAsInt());
        }
        return OptionalInt.empty();
    }

    public static j$.util.OptionalInt A(OptionalInt optionalInt) {
        if (optionalInt == null) {
            return null;
        }
        if (optionalInt.isPresent()) {
            return j$.util.OptionalInt.of(optionalInt.getAsInt());
        }
        return j$.util.OptionalInt.empty();
    }

    public static String P(Object obj, Object obj2) {
        String string;
        String string2;
        String str = b.NULL;
        if (obj == null || (string = obj.toString()) == null) {
            string = b.NULL;
        }
        int length = string.length();
        if (obj2 != null && (string2 = obj2.toString()) != null) {
            str = string2;
        }
        int length2 = str.length();
        char[] cArr = new char[length + length2 + 1];
        string.getChars(0, length, cArr, 0);
        cArr[length] = '=';
        str.getChars(0, length2, cArr, length + 1);
        return new String(cArr);
    }

    public static String w(long j10, String str, Locale locale) {
        TimeZone timeZone = TimeZone.getTimeZone("UTC");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str, locale);
        simpleDateFormat.setTimeZone(timeZone);
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeZone(timeZone);
        calendar.set(2016, 1, (int) j10, 0, 0, 0);
        return simpleDateFormat.format(calendar.getTime());
    }

    public static boolean l(j jVar, p pVar) {
        return pVar instanceof j$.time.temporal.a ? pVar == j$.time.temporal.a.ERA : pVar != null && pVar.e(jVar);
    }

    public static int h(ChronoZonedDateTime chronoZonedDateTime, p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            int i10 = AbstractC1208g.f28719a[((j$.time.temporal.a) pVar).ordinal()];
            if (i10 == 1) {
                throw new s("Invalid field 'InstantSeconds' for get() method, use getLong() instead");
            }
            if (i10 != 2) {
                return chronoZonedDateTime.toLocalDateTime().e(pVar);
            }
            return chronoZonedDateTime.getOffset().f28692b;
        }
        return q.a(chronoZonedDateTime, pVar);
    }

    public static int i(j jVar, p pVar) {
        if (pVar == j$.time.temporal.a.ERA) {
            return jVar.getValue();
        }
        return q.a(jVar, pVar);
    }

    public static long j(j jVar, p pVar) {
        if (pVar == j$.time.temporal.a.ERA) {
            return jVar.getValue();
        }
        if (pVar instanceof j$.time.temporal.a) {
            throw new s(c.a("Unsupported field: ", pVar));
        }
        return pVar.j(jVar);
    }

    public static Object p(j jVar, d dVar) {
        if (dVar == q.f28935c) {
            return ChronoUnit.ERAS;
        }
        return q.c(jVar, dVar);
    }

    public static Object n(ChronoLocalDateTime chronoLocalDateTime, d dVar) {
        if (dVar == q.f28933a || dVar == q.f28937e || dVar == q.f28936d) {
            return null;
        }
        if (dVar == q.f28939g) {
            return chronoLocalDateTime.toLocalTime();
        }
        if (dVar == q.f28934b) {
            return chronoLocalDateTime.getChronology();
        }
        if (dVar == q.f28935c) {
            return ChronoUnit.NANOS;
        }
        return dVar.d(chronoLocalDateTime);
    }

    public static boolean k(ChronoLocalDate chronoLocalDate, p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) pVar).isDateBased();
        }
        return pVar != null && pVar.e(chronoLocalDate);
    }

    public static Instant s(ChronoLocalDateTime chronoLocalDateTime, ZoneOffset zoneOffset) {
        return Instant.ofEpochSecond(chronoLocalDateTime.toEpochSecond(zoneOffset), chronoLocalDateTime.toLocalTime().f28681d);
    }

    public static long q(ChronoLocalDateTime chronoLocalDateTime, ZoneOffset zoneOffset) {
        Objects.requireNonNull(zoneOffset, "offset");
        return ((chronoLocalDateTime.toLocalDate().y() * 86400) + ((long) chronoLocalDateTime.toLocalTime().V())) - ((long) zoneOffset.f28692b);
    }

    public static Object o(ChronoZonedDateTime chronoZonedDateTime, d dVar) {
        if (dVar == q.f28937e || dVar == q.f28933a) {
            return chronoZonedDateTime.getZone();
        }
        if (dVar == q.f28936d) {
            return chronoZonedDateTime.getOffset();
        }
        if (dVar == q.f28939g) {
            return chronoZonedDateTime.toLocalTime();
        }
        if (dVar == q.f28934b) {
            return chronoZonedDateTime.getChronology();
        }
        if (dVar == q.f28935c) {
            return ChronoUnit.NANOS;
        }
        return dVar.d(chronoZonedDateTime);
    }

    public static int c(ChronoLocalDateTime chronoLocalDateTime, ChronoLocalDateTime chronoLocalDateTime2) {
        int iG = chronoLocalDateTime.toLocalDate().compareTo(chronoLocalDateTime2.toLocalDate());
        return (iG == 0 && (iG = chronoLocalDateTime.toLocalTime().compareTo(chronoLocalDateTime2.toLocalTime())) == 0) ? chronoLocalDateTime.getChronology().compareTo(chronoLocalDateTime2.getChronology()) : iG;
    }

    public static Object m(ChronoLocalDate chronoLocalDate, d dVar) {
        if (dVar == q.f28933a || dVar == q.f28937e || dVar == q.f28936d || dVar == q.f28939g) {
            return null;
        }
        if (dVar == q.f28934b) {
            return chronoLocalDate.getChronology();
        }
        if (dVar == q.f28935c) {
            return ChronoUnit.DAYS;
        }
        return dVar.d(chronoLocalDate);
    }

    public static l a(ChronoLocalDate chronoLocalDate, l lVar) {
        return lVar.a(chronoLocalDate.y(), j$.time.temporal.a.EPOCH_DAY);
    }

    public static long r(ChronoZonedDateTime chronoZonedDateTime) {
        return ((chronoZonedDateTime.toLocalDate().y() * 86400) + ((long) chronoZonedDateTime.toLocalTime().V())) - ((long) chronoZonedDateTime.getOffset().f28692b);
    }

    public static int d(ChronoZonedDateTime chronoZonedDateTime, ChronoZonedDateTime chronoZonedDateTime2) {
        int iCompare = Long.compare(chronoZonedDateTime.toEpochSecond(), chronoZonedDateTime2.toEpochSecond());
        return (iCompare == 0 && (iCompare = chronoZonedDateTime.toLocalTime().f28681d - chronoZonedDateTime2.toLocalTime().f28681d) == 0 && (iCompare = chronoZonedDateTime.toLocalDateTime().compareTo(chronoZonedDateTime2.toLocalDateTime())) == 0 && (iCompare = chronoZonedDateTime.getZone().getId().compareTo(chronoZonedDateTime2.getZone().getId())) == 0) ? chronoZonedDateTime.getChronology().compareTo(chronoZonedDateTime2.getChronology()) : iCompare;
    }

    public static boolean u(Spliterator.OfInt ofInt, Consumer consumer) {
        if (consumer instanceof IntConsumer) {
            return ofInt.tryAdvance((IntConsumer) consumer);
        }
        if (n0.f29194a) {
            n0.a(ofInt.getClass(), "{0} calling Spliterator.OfInt.tryAdvance((IntConsumer) action::accept)");
            throw null;
        }
        Objects.requireNonNull(consumer);
        return ofInt.tryAdvance((IntConsumer) new G(consumer, 0));
    }

    public static void f(Spliterator.OfInt ofInt, Consumer consumer) {
        if (consumer instanceof IntConsumer) {
            ofInt.forEachRemaining((IntConsumer) consumer);
        } else {
            if (n0.f29194a) {
                n0.a(ofInt.getClass(), "{0} calling Spliterator.OfInt.forEachRemaining((IntConsumer) action::accept)");
                throw null;
            }
            Objects.requireNonNull(consumer);
            ofInt.forEachRemaining((IntConsumer) new G(consumer, 0));
        }
    }

    public static int b(ChronoLocalDate chronoLocalDate, ChronoLocalDate chronoLocalDate2) {
        int iCompare = Long.compare(chronoLocalDate.y(), chronoLocalDate2.y());
        if (iCompare != 0) {
            return iCompare;
        }
        return ((AbstractC1202a) chronoLocalDate.getChronology()).compareTo(chronoLocalDate2.getChronology());
    }

    public static boolean v(Spliterator.OfLong ofLong, Consumer consumer) {
        if (consumer instanceof LongConsumer) {
            return ofLong.tryAdvance((LongConsumer) consumer);
        }
        if (n0.f29194a) {
            n0.a(ofLong.getClass(), "{0} calling Spliterator.OfLong.tryAdvance((LongConsumer) action::accept)");
            throw null;
        }
        Objects.requireNonNull(consumer);
        return ofLong.tryAdvance((LongConsumer) new J(consumer, 0));
    }

    public static void g(Spliterator.OfLong ofLong, Consumer consumer) {
        if (consumer instanceof LongConsumer) {
            ofLong.forEachRemaining((LongConsumer) consumer);
        } else {
            if (n0.f29194a) {
                n0.a(ofLong.getClass(), "{0} calling Spliterator.OfLong.forEachRemaining((LongConsumer) action::accept)");
                throw null;
            }
            Objects.requireNonNull(consumer);
            ofLong.forEachRemaining((LongConsumer) new J(consumer, 0));
        }
    }

    public static boolean t(Spliterator.OfDouble ofDouble, Consumer consumer) {
        if (consumer instanceof DoubleConsumer) {
            return ofDouble.tryAdvance((DoubleConsumer) consumer);
        }
        if (n0.f29194a) {
            n0.a(ofDouble.getClass(), "{0} calling Spliterator.OfDouble.tryAdvance((DoubleConsumer) action::accept)");
            throw null;
        }
        Objects.requireNonNull(consumer);
        return ofDouble.tryAdvance((DoubleConsumer) new D(consumer, 0));
    }

    public static void e(Spliterator.OfDouble ofDouble, Consumer consumer) {
        if (consumer instanceof DoubleConsumer) {
            ofDouble.forEachRemaining((DoubleConsumer) consumer);
        } else {
            if (n0.f29194a) {
                n0.a(ofDouble.getClass(), "{0} calling Spliterator.OfDouble.forEachRemaining((DoubleConsumer) action::accept)");
                throw null;
            }
            Objects.requireNonNull(consumer);
            ofDouble.forEachRemaining((DoubleConsumer) new D(consumer, 0));
        }
    }

    public Spliterator trySplit() {
        return null;
    }

    public boolean tryAdvance(Object obj) {
        Objects.requireNonNull(obj);
        return false;
    }

    public void forEachRemaining(Object obj) {
        Objects.requireNonNull(obj);
    }

    public long estimateSize() {
        return 0L;
    }

    public int characteristics() {
        return 16448;
    }
}
