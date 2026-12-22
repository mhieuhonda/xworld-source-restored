package j$.time;

import j$.time.chrono.Chronology;
import j$.time.format.DateTimeFormatterBuilder;
import j$.util.A;
import j$.util.C;
import j$.util.C1368z;
import j$.util.Objects;
import j$.util.StringJoiner;
import j$.util.function.BiConsumer$CC;
import j$.util.function.BiFunction$CC;
import j$.util.function.Function$CC;
import j$.util.stream.Collectors;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.IntFunction;
import java.util.function.Supplier;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d implements j$.time.temporal.n, Function, IntFunction, Supplier, BiConsumer, BinaryOperator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28759a;

    public /* synthetic */ d(int i10) {
        this.f28759a = i10;
    }

    @Override // java.util.function.BiConsumer
    public void accept(Object obj, Object obj2) {
        switch (this.f28759a) {
            case 18:
                ((List) obj).add(obj2);
                break;
            case 21:
                ((Set) obj).add(obj2);
                break;
            default:
                ((StringJoiner) obj).add((CharSequence) obj2);
                break;
        }
    }

    public /* synthetic */ BiConsumer andThen(BiConsumer biConsumer) {
        switch (this.f28759a) {
            case 18:
                break;
            case 21:
                break;
        }
        return BiConsumer$CC.$default$andThen(this, biConsumer);
    }

    public /* synthetic */ BiFunction andThen(Function function) {
        switch (this.f28759a) {
            case 23:
                break;
            case 26:
                break;
        }
        return BiFunction$CC.$default$andThen(this, function);
    }

    @Override // java.util.function.Function
    /* JADX INFO: renamed from: andThen, reason: collision with other method in class */
    public /* synthetic */ Function mo4908andThen(Function function) {
        switch (this.f28759a) {
            case 14:
                break;
            case 24:
                break;
        }
        return Function$CC.$default$andThen(this, function);
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        switch (this.f28759a) {
            case 24:
                Set set = Collectors.f29233a;
            case 14:
                return obj;
            default:
                return ((StringJoiner) obj).toString();
        }
    }

    public /* synthetic */ Function compose(Function function) {
        switch (this.f28759a) {
            case 14:
                break;
            case 24:
                break;
        }
        return Function$CC.$default$compose(this, function);
    }

    @Override // java.util.function.Supplier
    public Object get() {
        switch (this.f28759a) {
            case 16:
                return new C1368z();
            case 17:
                return new ArrayList();
            case 18:
            case 21:
            default:
                return new HashMap();
            case 19:
                return new A();
            case 20:
                return new HashSet();
            case 22:
                return new C();
        }
    }

    @Override // j$.time.temporal.n
    public j$.time.temporal.l j(j$.time.temporal.l lVar) {
        j$.time.temporal.a aVar = j$.time.temporal.a.DAY_OF_MONTH;
        return lVar.a(lVar.g(aVar).f28943d, aVar);
    }

    @Override // java.util.function.BiFunction
    public Object apply(Object obj, Object obj2) {
        switch (this.f28759a) {
            case 23:
                List list = (List) obj;
                Set set = Collectors.f29233a;
                list.addAll((List) obj2);
                return list;
            case 26:
                StringJoiner stringJoiner = (StringJoiner) obj;
                StringJoiner stringJoiner2 = (StringJoiner) obj2;
                stringJoiner.getClass();
                Objects.requireNonNull(stringJoiner2);
                if (stringJoiner2.f29030d == null) {
                    return stringJoiner;
                }
                stringJoiner2.a();
                return stringJoiner.add(stringJoiner2.f29030d[0]);
            default:
                Set set2 = (Set) obj;
                Set set3 = (Set) obj2;
                Set set4 = Collectors.f29233a;
                if (set2.size() < set3.size()) {
                    set3.addAll(set2);
                    return set3;
                }
                set2.addAll(set3);
                return set2;
        }
    }

    public Object d(j$.time.temporal.m mVar) {
        int i10 = this.f28759a;
        d dVar = j$.time.temporal.q.f28933a;
        switch (i10) {
            case 0:
                return Instant.J(mVar);
            case 1:
                return LocalDate.K(mVar);
            case 2:
                return LocalDateTime.J(mVar);
            case 3:
                int i11 = OffsetDateTime.f28684c;
                if (mVar instanceof OffsetDateTime) {
                    return (OffsetDateTime) mVar;
                }
                try {
                    ZoneOffset zoneOffsetO = ZoneOffset.O(mVar);
                    LocalDate localDate = (LocalDate) mVar.w(j$.time.temporal.q.f28938f);
                    LocalTime localTime = (LocalTime) mVar.w(j$.time.temporal.q.f28939g);
                    mVar = (localDate == null || localTime == null) ? OffsetDateTime.I(Instant.J(mVar), zoneOffsetO) : new OffsetDateTime(LocalDateTime.L(localDate, localTime), zoneOffsetO);
                    return mVar;
                } catch (b e10) {
                    throw new b("Unable to obtain OffsetDateTime from TemporalAccessor: " + mVar + " of type " + mVar.getClass().getName(), e10);
                }
            case 4:
                if (mVar instanceof ZonedDateTime) {
                    return (ZonedDateTime) mVar;
                }
                try {
                    ZoneId zoneIdI = ZoneId.I(mVar);
                    j$.time.temporal.a aVar = j$.time.temporal.a.INSTANT_SECONDS;
                    mVar = mVar.c(aVar) ? ZonedDateTime.j(mVar.x(aVar), mVar.e(j$.time.temporal.a.NANO_OF_SECOND), zoneIdI) : ZonedDateTime.I(LocalDateTime.L(LocalDate.K(mVar), LocalTime.K(mVar)), zoneIdI, null);
                    return mVar;
                } catch (b e11) {
                    throw new b("Unable to obtain ZonedDateTime from TemporalAccessor: " + mVar + " of type " + mVar.getClass().getName(), e11);
                }
            case 5:
                d dVar2 = DateTimeFormatterBuilder.f28788h;
                ZoneId zoneId = (ZoneId) mVar.w(dVar);
                if (zoneId == null || (zoneId instanceof ZoneOffset)) {
                    return null;
                }
                return zoneId;
            case 6:
            default:
                j$.time.temporal.a aVar2 = j$.time.temporal.a.NANO_OF_DAY;
                if (mVar.c(aVar2)) {
                    return LocalTime.N(mVar.x(aVar2));
                }
                return null;
            case 7:
                return (ZoneId) mVar.w(dVar);
            case 8:
                return (Chronology) mVar.w(j$.time.temporal.q.f28934b);
            case 9:
                return (j$.time.temporal.r) mVar.w(j$.time.temporal.q.f28935c);
            case 10:
                j$.time.temporal.a aVar3 = j$.time.temporal.a.OFFSET_SECONDS;
                if (mVar.c(aVar3)) {
                    return ZoneOffset.R(mVar.e(aVar3));
                }
                return null;
            case 11:
                ZoneId zoneId2 = (ZoneId) mVar.w(dVar);
                return zoneId2 != null ? zoneId2 : (ZoneId) mVar.w(j$.time.temporal.q.f28936d);
            case 12:
                j$.time.temporal.a aVar4 = j$.time.temporal.a.EPOCH_DAY;
                if (mVar.c(aVar4)) {
                    return LocalDate.Q(mVar.x(aVar4));
                }
                return null;
        }
    }

    public String toString() {
        switch (this.f28759a) {
            case 7:
                return "ZoneId";
            case 8:
                return "Chronology";
            case 9:
                return "Precision";
            case 10:
                return "ZoneOffset";
            case 11:
                return "Zone";
            case 12:
                return "LocalDate";
            case 13:
                return "LocalTime";
            default:
                return super.toString();
        }
    }

    @Override // java.util.function.IntFunction
    public Object apply(int i10) {
        return new Object[i10];
    }
}
