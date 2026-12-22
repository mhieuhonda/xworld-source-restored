package j$.time.zone;

import j$.time.DayOfWeek;
import j$.time.Instant;
import j$.time.LocalDate;
import j$.time.LocalDateTime;
import j$.time.LocalTime;
import j$.time.Month;
import j$.time.ZoneOffset;
import j$.time.chrono.p;
import j$.time.temporal.o;
import j$.util.Objects;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes2.dex */
public final class f implements Serializable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final long[] f28972i = new long[0];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final e[] f28973j = new e[0];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final LocalDateTime[] f28974k = new LocalDateTime[0];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final b[] f28975l = new b[0];
    private static final long serialVersionUID = 3044319355680032515L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long[] f28976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ZoneOffset[] f28977b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long[] f28978c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LocalDateTime[] f28979d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ZoneOffset[] f28980e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e[] f28981f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TimeZone f28982g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final transient ConcurrentHashMap f28983h = new ConcurrentHashMap();

    public static Object a(LocalDateTime localDateTime, b bVar) {
        LocalDateTime localDateTime2 = bVar.f28958b;
        if (bVar.e()) {
            if (localDateTime.K(localDateTime2)) {
                return bVar.f28959c;
            }
            if (!localDateTime.K(bVar.f28958b.O(bVar.f28960d.f28692b - bVar.f28959c.f28692b))) {
                return bVar.f28960d;
            }
        } else {
            if (!localDateTime.K(localDateTime2)) {
                return bVar.f28960d;
            }
            if (localDateTime.K(bVar.f28958b.O(bVar.f28960d.f28692b - bVar.f28959c.f28692b))) {
                return bVar.f28959c;
            }
        }
        return bVar;
    }

    public f(long[] jArr, ZoneOffset[] zoneOffsetArr, long[] jArr2, ZoneOffset[] zoneOffsetArr2, e[] eVarArr) {
        this.f28976a = jArr;
        this.f28977b = zoneOffsetArr;
        this.f28978c = jArr2;
        this.f28980e = zoneOffsetArr2;
        this.f28981f = eVarArr;
        if (jArr2.length == 0) {
            this.f28979d = f28974k;
        } else {
            ArrayList arrayList = new ArrayList();
            int i10 = 0;
            while (i10 < jArr2.length) {
                int i11 = i10 + 1;
                b bVar = new b(jArr2[i10], zoneOffsetArr2[i10], zoneOffsetArr2[i11]);
                if (bVar.e()) {
                    arrayList.add(bVar.f28958b);
                    arrayList.add(bVar.f28958b.O(bVar.f28960d.f28692b - bVar.f28959c.f28692b));
                } else {
                    arrayList.add(bVar.f28958b.O(bVar.f28960d.f28692b - bVar.f28959c.f28692b));
                    arrayList.add(bVar.f28958b);
                }
                i10 = i11;
            }
            this.f28979d = (LocalDateTime[]) arrayList.toArray(new LocalDateTime[arrayList.size()]);
        }
        this.f28982g = null;
    }

    public f(ZoneOffset zoneOffset) {
        ZoneOffset[] zoneOffsetArr = {zoneOffset};
        this.f28977b = zoneOffsetArr;
        long[] jArr = f28972i;
        this.f28976a = jArr;
        this.f28978c = jArr;
        this.f28979d = f28974k;
        this.f28980e = zoneOffsetArr;
        this.f28981f = f28973j;
        this.f28982g = null;
    }

    public f(TimeZone timeZone) {
        ZoneOffset[] zoneOffsetArr = {h(timeZone.getRawOffset())};
        this.f28977b = zoneOffsetArr;
        long[] jArr = f28972i;
        this.f28976a = jArr;
        this.f28978c = jArr;
        this.f28979d = f28974k;
        this.f28980e = zoneOffsetArr;
        this.f28981f = f28973j;
        this.f28982g = timeZone;
    }

    public static ZoneOffset h(int i10) {
        return ZoneOffset.R(i10 / 1000);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new a(this.f28982g != null ? (byte) 100 : (byte) 1, this);
    }

    public static int c(long j10, ZoneOffset zoneOffset) {
        return LocalDate.Q(j$.com.android.tools.r8.a.M(j10 + ((long) zoneOffset.f28692b), 86400)).getYear();
    }

    public final ZoneOffset d(Instant instant) {
        TimeZone timeZone = this.f28982g;
        if (timeZone != null) {
            return h(timeZone.getOffset(instant.toEpochMilli()));
        }
        if (this.f28978c.length == 0) {
            return this.f28977b[0];
        }
        long epochSecond = instant.getEpochSecond();
        if (this.f28981f.length > 0) {
            if (epochSecond > this.f28978c[r7.length - 1]) {
                b[] bVarArrB = b(c(epochSecond, this.f28980e[r7.length - 1]));
                b bVar = null;
                for (int i10 = 0; i10 < bVarArrB.length; i10++) {
                    bVar = bVarArrB[i10];
                    if (epochSecond < bVar.f28957a) {
                        return bVar.f28959c;
                    }
                }
                return bVar.f28960d;
            }
        }
        int iBinarySearch = Arrays.binarySearch(this.f28978c, epochSecond);
        if (iBinarySearch < 0) {
            iBinarySearch = (-iBinarySearch) - 2;
        }
        return this.f28980e[iBinarySearch + 1];
    }

    public final List f(LocalDateTime localDateTime) {
        Object objE = e(localDateTime);
        if (!(objE instanceof b)) {
            return Collections.singletonList((ZoneOffset) objE);
        }
        b bVar = (b) objE;
        return bVar.e() ? Collections.EMPTY_LIST : j$.com.android.tools.r8.a.I(new Object[]{bVar.f28959c, bVar.f28960d});
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0064, code lost:
    
        if (r8.I(r0) > 0) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0087, code lost:
    
        if (r8.f28674b.U() <= r0.f28674b.U()) goto L44;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(j$.time.LocalDateTime r8) {
        /*
            Method dump skipped, instruction units count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j$.time.zone.f.e(j$.time.LocalDateTime):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final b[] b(int i10) {
        LocalDate localDateJ;
        b[] bVarArr = f28975l;
        Integer numValueOf = Integer.valueOf(i10);
        b[] bVarArr2 = (b[]) this.f28983h.get(numValueOf);
        if (bVarArr2 != null) {
            return bVarArr2;
        }
        long j10 = 1;
        int i11 = 0;
        int i12 = 1;
        if (this.f28982g != null) {
            if (i10 < 1800) {
                return bVarArr;
            }
            LocalDateTime localDateTime = LocalDateTime.f28671c;
            LocalDate localDateOf = LocalDate.of(i10 - 1, 12, 31);
            j$.time.temporal.a.HOUR_OF_DAY.w(0);
            long jQ = j$.com.android.tools.r8.a.q(new LocalDateTime(localDateOf, LocalTime.f28677g[0]), this.f28977b[0]);
            long j11 = 1000;
            int offset = this.f28982g.getOffset(jQ * 1000);
            long j12 = 31968000 + jQ;
            while (jQ < j12) {
                long j13 = jQ + 7776000;
                long j14 = j11;
                if (offset != this.f28982g.getOffset(j13 * j14)) {
                    while (j13 - jQ > j10) {
                        long jM = j$.com.android.tools.r8.a.M(j13 + jQ, 2L);
                        if (this.f28982g.getOffset(jM * j14) == offset) {
                            jQ = jM;
                        } else {
                            j13 = jM;
                        }
                        j10 = 1;
                    }
                    if (this.f28982g.getOffset(jQ * j14) == offset) {
                        jQ = j13;
                    }
                    ZoneOffset zoneOffsetH = h(offset);
                    int offset2 = this.f28982g.getOffset(jQ * j14);
                    ZoneOffset zoneOffsetH2 = h(offset2);
                    if (c(jQ, zoneOffsetH2) == i10) {
                        bVarArr = (b[]) Arrays.copyOf(bVarArr, bVarArr.length + 1);
                        bVarArr[bVarArr.length - 1] = new b(jQ, zoneOffsetH, zoneOffsetH2);
                    }
                    offset = offset2;
                } else {
                    jQ = j13;
                }
                j11 = j14;
                j10 = 1;
            }
            if (1916 <= i10 && i10 < 2100) {
                this.f28983h.putIfAbsent(numValueOf, bVarArr);
            }
            return bVarArr;
        }
        e[] eVarArr = this.f28981f;
        b[] bVarArr3 = new b[eVarArr.length];
        int i13 = 0;
        while (i13 < eVarArr.length) {
            e eVar = eVarArr[i13];
            byte b10 = eVar.f28964b;
            if (b10 < 0) {
                Month month = eVar.f28963a;
                long j15 = i10;
                int iJ = month.J(p.f28741d.H(j15)) + 1 + eVar.f28964b;
                LocalDate localDate = LocalDate.f28666d;
                j$.time.temporal.a.YEAR.w(j15);
                Objects.requireNonNull(month, "month");
                j$.time.temporal.a.DAY_OF_MONTH.w(iJ);
                localDateJ = LocalDate.J(i10, month.getValue(), iJ);
                DayOfWeek dayOfWeek = eVar.f28965c;
                if (dayOfWeek != null) {
                    localDateJ = localDateJ.f(new o(dayOfWeek.getValue(), i12));
                }
            } else {
                Month month2 = eVar.f28963a;
                LocalDate localDate2 = LocalDate.f28666d;
                j$.time.temporal.a.YEAR.w(i10);
                Objects.requireNonNull(month2, "month");
                j$.time.temporal.a.DAY_OF_MONTH.w(b10);
                localDateJ = LocalDate.J(i10, month2.getValue(), b10);
                DayOfWeek dayOfWeek2 = eVar.f28965c;
                if (dayOfWeek2 != null) {
                    localDateJ = localDateJ.f(new o(dayOfWeek2.getValue(), i11));
                }
            }
            if (eVar.f28967e) {
                localDateJ = localDateJ.T(1L);
            }
            LocalDateTime localDateTimeL = LocalDateTime.L(localDateJ, eVar.f28966d);
            d dVar = eVar.f28968f;
            ZoneOffset zoneOffset = eVar.f28969g;
            ZoneOffset zoneOffset2 = eVar.f28970h;
            dVar.getClass();
            int i14 = c.f28961a[dVar.ordinal()];
            if (i14 == 1) {
                localDateTimeL = localDateTimeL.O(zoneOffset2.f28692b - ZoneOffset.UTC.f28692b);
            } else if (i14 == 2) {
                localDateTimeL = localDateTimeL.O(zoneOffset2.f28692b - zoneOffset.f28692b);
            }
            bVarArr3[i13] = new b(localDateTimeL, eVar.f28970h, eVar.f28971i);
            i13++;
            i11 = 0;
        }
        if (i10 < 2100) {
            this.f28983h.putIfAbsent(numValueOf, bVarArr3);
        }
        return bVarArr3;
    }

    public final boolean g(Instant instant) {
        ZoneOffset zoneOffsetH;
        TimeZone timeZone = this.f28982g;
        if (timeZone != null) {
            zoneOffsetH = h(timeZone.getRawOffset());
        } else if (this.f28978c.length == 0) {
            zoneOffsetH = this.f28977b[0];
        } else {
            int iBinarySearch = Arrays.binarySearch(this.f28976a, instant.getEpochSecond());
            if (iBinarySearch < 0) {
                iBinarySearch = (-iBinarySearch) - 2;
            }
            zoneOffsetH = this.f28977b[iBinarySearch + 1];
        }
        return !zoneOffsetH.equals(d(instant));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (Objects.equals(this.f28982g, fVar.f28982g) && Arrays.equals(this.f28976a, fVar.f28976a) && Arrays.equals(this.f28977b, fVar.f28977b) && Arrays.equals(this.f28978c, fVar.f28978c) && Arrays.equals(this.f28980e, fVar.f28980e) && Arrays.equals(this.f28981f, fVar.f28981f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((Objects.hashCode(this.f28982g) ^ Arrays.hashCode(this.f28976a)) ^ Arrays.hashCode(this.f28977b)) ^ Arrays.hashCode(this.f28978c)) ^ Arrays.hashCode(this.f28980e)) ^ Arrays.hashCode(this.f28981f);
    }

    public final String toString() {
        TimeZone timeZone = this.f28982g;
        if (timeZone != null) {
            return "ZoneRules[timeZone=" + timeZone.getID() + "]";
        }
        return "ZoneRules[currentStandardOffset=" + this.f28977b[r0.length - 1] + "]";
    }
}
