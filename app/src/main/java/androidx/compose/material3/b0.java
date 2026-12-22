package androidx.compose.material3;

import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class b0 {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7333a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7334b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f7335c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f7336d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f7337e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f7338f;

    public b0(int i10, int i11, int i12, int i13, long j10) {
        this.f7333a = i10;
        this.f7334b = i11;
        this.f7335c = i12;
        this.f7336d = i13;
        this.f7337e = j10;
        this.f7338f = (j10 + (((long) i12) * 86400000)) - 1;
    }

    public static /* synthetic */ b0 copy$default(b0 b0Var, int i10, int i11, int i12, int i13, long j10, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            i10 = b0Var.f7333a;
        }
        if ((i14 & 2) != 0) {
            i11 = b0Var.f7334b;
        }
        if ((i14 & 4) != 0) {
            i12 = b0Var.f7335c;
        }
        if ((i14 & 8) != 0) {
            i13 = b0Var.f7336d;
        }
        if ((i14 & 16) != 0) {
            j10 = b0Var.f7337e;
        }
        long j11 = j10;
        return b0Var.copy(i10, i11, i12, i13, j11);
    }

    public final int component1() {
        return this.f7333a;
    }

    public final int component2() {
        return this.f7334b;
    }

    public final int component3() {
        return this.f7335c;
    }

    public final int component4() {
        return this.f7336d;
    }

    public final long component5() {
        return this.f7337e;
    }

    @NotNull
    public final b0 copy(int i10, int i11, int i12, int i13, long j10) {
        return new b0(i10, i11, i12, i13, j10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        return this.f7333a == b0Var.f7333a && this.f7334b == b0Var.f7334b && this.f7335c == b0Var.f7335c && this.f7336d == b0Var.f7336d && this.f7337e == b0Var.f7337e;
    }

    @NotNull
    public final String format(@NotNull x xVar, @NotNull String str) {
        return xVar.formatWithSkeleton(this, str, xVar.getLocale());
    }

    public final int getDaysFromStartOfWeekToFirstOfMonth() {
        return this.f7336d;
    }

    public final long getEndUtcTimeMillis() {
        return this.f7338f;
    }

    public final int getMonth() {
        return this.f7334b;
    }

    public final int getNumberOfDays() {
        return this.f7335c;
    }

    public final long getStartUtcTimeMillis() {
        return this.f7337e;
    }

    public final int getYear() {
        return this.f7333a;
    }

    public int hashCode() {
        return (((((((this.f7333a * 31) + this.f7334b) * 31) + this.f7335c) * 31) + this.f7336d) * 31) + a2.k.a(this.f7337e);
    }

    public final int indexIn(@NotNull IntRange intRange) {
        return (((this.f7333a - intRange.getFirst()) * 12) + this.f7334b) - 1;
    }

    @NotNull
    public String toString() {
        return "CalendarMonth(year=" + this.f7333a + ", month=" + this.f7334b + ", numberOfDays=" + this.f7335c + ", daysFromStartOfWeekToFirstOfMonth=" + this.f7336d + ", startUtcTimeMillis=" + this.f7337e + ')';
    }
}
