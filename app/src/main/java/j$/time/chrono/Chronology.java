package j$.time.chrono;

import j$.time.Instant;
import j$.time.LocalDateTime;
import j$.time.ZoneId;
import j$.util.Objects;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.ServiceLoader;

/* JADX INFO: loaded from: classes2.dex */
public interface Chronology extends Comparable<Chronology> {
    ChronoLocalDate B(int i10, int i11, int i12);

    ChronoLocalDate D(Map map, j$.time.format.B b10);

    ChronoZonedDateTime E(Instant instant, ZoneId zoneId);

    boolean H(long j10);

    ChronoLocalDate d(long j10);

    boolean equals(Object obj);

    String getId();

    String h();

    int hashCode();

    ChronoLocalDate i(int i10, int i11);

    j$.time.temporal.t l(j$.time.temporal.a aVar);

    List n();

    j o(int i10);

    /* JADX INFO: renamed from: p */
    int compareTo(Chronology chronology);

    int q(j jVar, int i10);

    String toString();

    ChronoLocalDate u(j$.time.temporal.m mVar);

    ChronoLocalDateTime v(LocalDateTime localDateTime);

    /* JADX INFO: renamed from: j$.time.chrono.Chronology$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static Chronology a(j$.time.temporal.m mVar) {
            Objects.requireNonNull(mVar, "temporal");
            Object objRequireNonNull = (Chronology) mVar.w(j$.time.temporal.q.f28934b);
            p pVar = p.f28741d;
            if (objRequireNonNull == null) {
                objRequireNonNull = Objects.requireNonNull(pVar, "defaultObj");
            }
            return (Chronology) objRequireNonNull;
        }

        public static Chronology ofLocale(Locale locale) {
            ConcurrentHashMap concurrentHashMap = AbstractC1202a.f28707a;
            Objects.requireNonNull(locale, "locale");
            String unicodeLocaleType = locale.getUnicodeLocaleType("ca");
            if (unicodeLocaleType == null) {
                unicodeLocaleType = locale.equals(AbstractC1202a.f28709c) ? "japanese" : null;
            }
            if (unicodeLocaleType == null || "iso".equals(unicodeLocaleType) || "iso8601".equals(unicodeLocaleType)) {
                return p.f28741d;
            }
            do {
                Chronology chronology = (Chronology) AbstractC1202a.f28708b.get(unicodeLocaleType);
                if (chronology != null) {
                    return chronology;
                }
            } while (AbstractC1202a.g());
            for (Chronology chronology2 : ServiceLoader.load(Chronology.class)) {
                if (unicodeLocaleType.equals(chronology2.h())) {
                    return chronology2;
                }
            }
            throw new j$.time.b("Unknown calendar system: ".concat(unicodeLocaleType));
        }

        public static Chronology b(String str) {
            ConcurrentHashMap concurrentHashMap = AbstractC1202a.f28707a;
            Objects.requireNonNull(str, "id");
            do {
                Chronology chronology = (Chronology) AbstractC1202a.f28707a.get(str);
                if (chronology == null) {
                    chronology = (Chronology) AbstractC1202a.f28708b.get(str);
                }
                if (chronology != null) {
                    return chronology;
                }
            } while (AbstractC1202a.g());
            for (Chronology chronology2 : ServiceLoader.load(Chronology.class)) {
                if (str.equals(chronology2.getId()) || str.equals(chronology2.h())) {
                    return chronology2;
                }
            }
            throw new j$.time.b("Unknown chronology: " + str);
        }
    }
}
