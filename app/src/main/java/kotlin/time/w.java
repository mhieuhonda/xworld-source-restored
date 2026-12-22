package kotlin.time;

import io.adjoe.utils.widget.bottomsheet.AdjoeBottomSheetConstant;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class w {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f32603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f32604b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f32605c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f32606d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f32607e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f32608f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f32609g;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final w fromInstant(@NotNull Instant instant) {
            long j10;
            long j11;
            Intrinsics.checkNotNullParameter(instant, "instant");
            long epochSeconds = instant.getEpochSeconds();
            long j12 = epochSeconds / 86400;
            if ((epochSeconds ^ 86400) < 0 && j12 * 86400 != epochSeconds) {
                j12--;
            }
            long j13 = epochSeconds % 86400;
            int i10 = (int) (j13 + (86400 & (((j13 ^ 86400) & ((-j13) | j13)) >> 63)));
            long j14 = (j12 + ((long) 719528)) - ((long) 60);
            if (j14 < 0) {
                j10 = -1;
                long j15 = 146097;
                long j16 = ((j14 + 1) / j15) - 1;
                j11 = ((long) 400) * j16;
                j14 += (-j16) * j15;
            } else {
                j10 = -1;
                j11 = 0;
            }
            long j17 = 400;
            long j18 = ((j17 * j14) + ((long) 591)) / ((long) 146097);
            long j19 = 365;
            long j20 = 4;
            long j21 = 100;
            long j22 = j14 - ((((j19 * j18) + (j18 / j20)) - (j18 / j21)) + (j18 / j17));
            if (j22 < 0) {
                j18 += j10;
                j22 = j14 - ((((j19 * j18) + (j18 / j20)) - (j18 / j21)) + (j18 / j17));
            }
            long j23 = j18 + j11;
            int i11 = (int) j22;
            int i12 = ((i11 * 5) + 2) / AdjoeBottomSheetConstant.WINDOW_BACKGROUND_ALPHA;
            int i13 = i10 / 3600;
            int i14 = i10 - (i13 * 3600);
            int i15 = i14 / 60;
            return new w((int) (j23 + ((long) (i12 / 10))), ((i12 + 2) % 12) + 1, (i11 - (((i12 * 306) + 5) / 10)) + 1, i13, i15, i14 - (i15 * 60), instant.getNanosecondsOfSecond());
        }

        public a() {
        }
    }

    public w(int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        this.f32603a = i10;
        this.f32604b = i11;
        this.f32605c = i12;
        this.f32606d = i13;
        this.f32607e = i14;
        this.f32608f = i15;
        this.f32609g = i16;
    }

    public final int getDay() {
        return this.f32605c;
    }

    public final int getHour() {
        return this.f32606d;
    }

    public final int getMinute() {
        return this.f32607e;
    }

    public final int getMonth() {
        return this.f32604b;
    }

    public final int getNanosecond() {
        return this.f32609g;
    }

    public final int getSecond() {
        return this.f32608f;
    }

    public final int getYear() {
        return this.f32603a;
    }

    public final <T> T toInstant(int i10, @NotNull Function2<? super Long, ? super Integer, ? extends T> buildInstant) {
        Intrinsics.checkNotNullParameter(buildInstant, "buildInstant");
        long year = getYear();
        long j10 = ((long) 365) * year;
        long month = (year >= 0 ? j10 + (((((long) 3) + year) / ((long) 4)) - ((((long) 99) + year) / ((long) 100))) + ((year + ((long) 399)) / ((long) 400)) : j10 - (((year / ((long) (-4))) - (year / ((long) (-100)))) + (year / ((long) (-400))))) + ((long) (((getMonth() * 367) - 362) / 12)) + ((long) (getDay() - 1));
        if (getMonth() > 2) {
            month = !q.isLeapYear(getYear()) ? month - 2 : (-1) + month;
        }
        return buildInstant.invoke(Long.valueOf((((month - ((long) 719528)) * ((long) 86400)) + ((long) (((getHour() * 3600) + (getMinute() * 60)) + getSecond()))) - ((long) i10)), Integer.valueOf(getNanosecond()));
    }

    @NotNull
    public String toString() {
        return "UnboundLocalDateTime(" + this.f32603a + '-' + this.f32604b + '-' + this.f32605c + org.apache.http.message.r.SP + this.f32606d + kotlinx.serialization.json.internal.b.COLON + this.f32607e + kotlinx.serialization.json.internal.b.COLON + this.f32608f + he.e.EXTENSION_SEPARATOR + this.f32609g + ')';
    }
}
