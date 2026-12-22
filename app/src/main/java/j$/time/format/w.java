package j$.time.format;

import j$.time.ZoneId;
import j$.time.chrono.ChronoLocalDate;
import j$.time.chrono.Chronology;
import j$.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j$.time.temporal.m f28865a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final DateTimeFormatter f28866b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f28867c;

    public w(j$.time.temporal.m mVar, DateTimeFormatter dateTimeFormatter) {
        Chronology chronology = dateTimeFormatter.f28787e;
        if (chronology != null) {
            Chronology chronology2 = (Chronology) mVar.w(j$.time.temporal.q.f28934b);
            ZoneId zoneId = (ZoneId) mVar.w(j$.time.temporal.q.f28933a);
            ChronoLocalDate chronoLocalDateU = null;
            chronology = Objects.equals(chronology, chronology2) ? null : chronology;
            Objects.equals(null, zoneId);
            if (chronology != null) {
                Chronology chronology3 = chronology != null ? chronology : chronology2;
                if (chronology != null) {
                    if (mVar.c(j$.time.temporal.a.EPOCH_DAY)) {
                        chronoLocalDateU = chronology3.u(mVar);
                    } else if (chronology != j$.time.chrono.p.f28741d || chronology2 != null) {
                        for (j$.time.temporal.a aVar : j$.time.temporal.a.values()) {
                            if (aVar.isDateBased() && mVar.c(aVar)) {
                                throw new j$.time.b("Unable to apply override chronology '" + chronology + "' because the temporal object being formatted contains date fields but does not represent a whole date: " + mVar);
                            }
                        }
                    }
                }
                mVar = new v(chronoLocalDateU, mVar, chronology3, zoneId);
            }
        }
        this.f28865a = mVar;
        this.f28866b = dateTimeFormatter;
    }

    public final Object b(j$.time.d dVar) {
        j$.time.temporal.m mVar = this.f28865a;
        Object objW = mVar.w(dVar);
        if (objW != null || this.f28867c != 0) {
            return objW;
        }
        throw new j$.time.b("Unable to extract " + dVar + " from temporal " + mVar);
    }

    public final Long a(j$.time.temporal.p pVar) {
        int i10 = this.f28867c;
        j$.time.temporal.m mVar = this.f28865a;
        if (i10 <= 0 || mVar.c(pVar)) {
            return Long.valueOf(mVar.x(pVar));
        }
        return null;
    }

    public final String toString() {
        return this.f28865a.toString();
    }
}
