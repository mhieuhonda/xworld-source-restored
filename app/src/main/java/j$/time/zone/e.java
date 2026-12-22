package j$.time.zone;

import com.google.common.base.Ascii;
import j$.time.DayOfWeek;
import j$.time.LocalTime;
import j$.time.Month;
import j$.time.ZoneOffset;
import j$.util.Objects;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import org.apache.http.message.r;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements Serializable {
    private static final long serialVersionUID = 6889046316657758795L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Month f28963a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte f28964b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final DayOfWeek f28965c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LocalTime f28966d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f28967e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d f28968f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ZoneOffset f28969g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ZoneOffset f28970h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ZoneOffset f28971i;

    public e(Month month, int i10, DayOfWeek dayOfWeek, LocalTime localTime, boolean z10, d dVar, ZoneOffset zoneOffset, ZoneOffset zoneOffset2, ZoneOffset zoneOffset3) {
        this.f28963a = month;
        this.f28964b = (byte) i10;
        this.f28965c = dayOfWeek;
        this.f28966d = localTime;
        this.f28967e = z10;
        this.f28968f = dVar;
        this.f28969g = zoneOffset;
        this.f28970h = zoneOffset2;
        this.f28971i = zoneOffset3;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new a((byte) 3, this);
    }

    public final void b(DataOutput dataOutput) {
        int iV = this.f28967e ? 86400 : this.f28966d.V();
        int i10 = this.f28969g.f28692b;
        int i11 = this.f28970h.f28692b - i10;
        int i12 = this.f28971i.f28692b - i10;
        byte b10 = iV % 3600 == 0 ? this.f28967e ? Ascii.CAN : this.f28966d.f28678a : (byte) 31;
        int i13 = i10 % 900 == 0 ? (i10 / 900) + 128 : 255;
        int i14 = (i11 == 0 || i11 == 1800 || i11 == 3600) ? i11 / 1800 : 3;
        int i15 = (i12 == 0 || i12 == 1800 || i12 == 3600) ? i12 / 1800 : 3;
        DayOfWeek dayOfWeek = this.f28965c;
        dataOutput.writeInt((this.f28963a.getValue() << 28) + ((this.f28964b + 32) << 22) + ((dayOfWeek == null ? 0 : dayOfWeek.getValue()) << 19) + (b10 << Ascii.SO) + (this.f28968f.ordinal() << 12) + (i13 << 4) + (i14 << 2) + i15);
        if (b10 == 31) {
            dataOutput.writeInt(iV);
        }
        if (i13 == 255) {
            dataOutput.writeInt(i10);
        }
        if (i14 == 3) {
            dataOutput.writeInt(this.f28970h.f28692b);
        }
        if (i15 == 3) {
            dataOutput.writeInt(this.f28971i.f28692b);
        }
    }

    public static e a(DataInput dataInput) {
        d dVar;
        LocalTime localTimeJ;
        int i10;
        int i11;
        int i12 = dataInput.readInt();
        Month monthL = Month.L(i12 >>> 28);
        int i13 = ((264241152 & i12) >>> 22) - 32;
        int i14 = (3670016 & i12) >>> 19;
        DayOfWeek dayOfWeekI = i14 == 0 ? null : DayOfWeek.I(i14);
        int i15 = (507904 & i12) >>> 14;
        d dVar2 = d.values()[(i12 & 12288) >>> 12];
        int i16 = (i12 & 4080) >>> 4;
        int i17 = (i12 & 12) >>> 2;
        int i18 = i12 & 3;
        if (i15 == 31) {
            long j10 = dataInput.readInt();
            LocalTime localTime = LocalTime.f28675e;
            j$.time.temporal.a.SECOND_OF_DAY.w(j10);
            int i19 = (int) (j10 / 3600);
            long j11 = j10 - ((long) (i19 * 3600));
            int i20 = (int) (j11 / 60);
            dVar = dVar2;
            localTimeJ = LocalTime.J(i19, i20, (int) (j11 - ((long) (i20 * 60))), 0);
        } else {
            dVar = dVar2;
            int i21 = i15 % 24;
            LocalTime localTime2 = LocalTime.f28675e;
            j$.time.temporal.a.HOUR_OF_DAY.w(i21);
            localTimeJ = LocalTime.f28677g[i21];
        }
        ZoneOffset zoneOffsetR = ZoneOffset.R(i16 == 255 ? dataInput.readInt() : (i16 - 128) * 900);
        if (i17 == 3) {
            i10 = dataInput.readInt();
        } else {
            i10 = (i17 * 1800) + zoneOffsetR.f28692b;
        }
        ZoneOffset zoneOffsetR2 = ZoneOffset.R(i10);
        if (i18 == 3) {
            i11 = dataInput.readInt();
        } else {
            i11 = (i18 * 1800) + zoneOffsetR.f28692b;
        }
        ZoneOffset zoneOffsetR3 = ZoneOffset.R(i11);
        boolean z10 = i15 == 24;
        Objects.requireNonNull(monthL, "month");
        Objects.requireNonNull(localTimeJ, "time");
        d dVar3 = dVar;
        Objects.requireNonNull(dVar3, "timeDefnition");
        Objects.requireNonNull(zoneOffsetR, "standardOffset");
        Objects.requireNonNull(zoneOffsetR2, "offsetBefore");
        Objects.requireNonNull(zoneOffsetR3, "offsetAfter");
        if (i13 < -28 || i13 > 31 || i13 == 0) {
            throw new IllegalArgumentException("Day of month indicator must be between -28 and 31 inclusive excluding zero");
        }
        if (z10 && !localTimeJ.equals(LocalTime.MIDNIGHT)) {
            throw new IllegalArgumentException("Time must be midnight when end of day flag is true");
        }
        if (localTimeJ.f28681d != 0) {
            throw new IllegalArgumentException("Time's nano-of-second must be zero");
        }
        return new e(monthL, i13, dayOfWeekI, localTimeJ, z10, dVar3, zoneOffsetR, zoneOffsetR2, zoneOffsetR3);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof e) {
            e eVar = (e) obj;
            if (this.f28963a == eVar.f28963a && this.f28964b == eVar.f28964b && this.f28965c == eVar.f28965c && this.f28968f == eVar.f28968f && this.f28966d.equals(eVar.f28966d) && this.f28967e == eVar.f28967e && this.f28969g.equals(eVar.f28969g) && this.f28970h.equals(eVar.f28970h) && this.f28971i.equals(eVar.f28971i)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iV = ((this.f28966d.V() + (this.f28967e ? 1 : 0)) << 15) + (this.f28963a.ordinal() << 11) + ((this.f28964b + 32) << 5);
        DayOfWeek dayOfWeek = this.f28965c;
        return ((this.f28969g.f28692b ^ (this.f28968f.ordinal() + (iV + ((dayOfWeek == null ? 7 : dayOfWeek.ordinal()) << 2)))) ^ this.f28970h.f28692b) ^ this.f28971i.f28692b;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TransitionRule[");
        sb2.append(this.f28971i.f28692b - this.f28970h.f28692b > 0 ? "Gap " : "Overlap ");
        sb2.append(this.f28970h);
        sb2.append(" to ");
        sb2.append(this.f28971i);
        sb2.append(", ");
        DayOfWeek dayOfWeek = this.f28965c;
        if (dayOfWeek != null) {
            byte b10 = this.f28964b;
            if (b10 == -1) {
                sb2.append(dayOfWeek.name());
                sb2.append(" on or before last day of ");
                sb2.append(this.f28963a.name());
            } else if (b10 < 0) {
                sb2.append(dayOfWeek.name());
                sb2.append(" on or before last day minus ");
                sb2.append((-this.f28964b) - 1);
                sb2.append(" of ");
                sb2.append(this.f28963a.name());
            } else {
                sb2.append(dayOfWeek.name());
                sb2.append(" on or after ");
                sb2.append(this.f28963a.name());
                sb2.append(r.SP);
                sb2.append((int) this.f28964b);
            }
        } else {
            sb2.append(this.f28963a.name());
            sb2.append(r.SP);
            sb2.append((int) this.f28964b);
        }
        sb2.append(" at ");
        sb2.append(this.f28967e ? "24:00" : this.f28966d.toString());
        sb2.append(" ");
        sb2.append(this.f28968f);
        sb2.append(", standard offset ");
        sb2.append(this.f28969g);
        sb2.append(kotlinx.serialization.json.internal.b.END_LIST);
        return sb2.toString();
    }
}
