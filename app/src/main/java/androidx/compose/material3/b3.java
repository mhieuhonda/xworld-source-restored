package androidx.compose.material3;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class b3 {
    public static final int $stable = 0;

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f7339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f7340b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f7341c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f7342d;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final b3 calculateRangeInfo(@NotNull b0 b0Var, @NotNull w wVar, @NotNull w wVar2) {
            if (wVar.getUtcTimeMillis() > b0Var.getEndUtcTimeMillis() || wVar2.getUtcTimeMillis() < b0Var.getStartUtcTimeMillis()) {
                return null;
            }
            boolean z10 = wVar.getUtcTimeMillis() >= b0Var.getStartUtcTimeMillis();
            boolean z11 = wVar2.getUtcTimeMillis() <= b0Var.getEndUtcTimeMillis();
            int daysFromStartOfWeekToFirstOfMonth = z10 ? (b0Var.getDaysFromStartOfWeekToFirstOfMonth() + wVar.getDayOfMonth()) - 1 : b0Var.getDaysFromStartOfWeekToFirstOfMonth();
            int daysFromStartOfWeekToFirstOfMonth2 = z11 ? (b0Var.getDaysFromStartOfWeekToFirstOfMonth() + wVar2.getDayOfMonth()) - 1 : (b0Var.getDaysFromStartOfWeekToFirstOfMonth() + b0Var.getNumberOfDays()) - 1;
            return new b3(o4.r.IntOffset(daysFromStartOfWeekToFirstOfMonth % 7, daysFromStartOfWeekToFirstOfMonth / 7), o4.r.IntOffset(daysFromStartOfWeekToFirstOfMonth2 % 7, daysFromStartOfWeekToFirstOfMonth2 / 7), z10, z11, null);
        }

        public a() {
        }
    }

    public /* synthetic */ b3(long j10, long j11, boolean z10, boolean z11, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, z10, z11);
    }

    public final boolean getFirstIsSelectionStart() {
        return this.f7341c;
    }

    /* JADX INFO: renamed from: getGridEndCoordinates-nOcc-ac, reason: not valid java name */
    public final long m1555getGridEndCoordinatesnOccac() {
        return this.f7340b;
    }

    /* JADX INFO: renamed from: getGridStartCoordinates-nOcc-ac, reason: not valid java name */
    public final long m1556getGridStartCoordinatesnOccac() {
        return this.f7339a;
    }

    public final boolean getLastIsSelectionEnd() {
        return this.f7342d;
    }

    public b3(long j10, long j11, boolean z10, boolean z11) {
        this.f7339a = j10;
        this.f7340b = j11;
        this.f7341c = z10;
        this.f7342d = z11;
    }
}
