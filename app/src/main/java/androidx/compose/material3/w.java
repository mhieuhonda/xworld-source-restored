package androidx.compose.material3;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class w implements Comparable {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7747a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7748b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f7749c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f7750d;

    public w(int i10, int i11, int i12, long j10) {
        this.f7747a = i10;
        this.f7748b = i11;
        this.f7749c = i12;
        this.f7750d = j10;
    }

    public static /* synthetic */ w copy$default(w wVar, int i10, int i11, int i12, long j10, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i10 = wVar.f7747a;
        }
        if ((i13 & 2) != 0) {
            i11 = wVar.f7748b;
        }
        if ((i13 & 4) != 0) {
            i12 = wVar.f7749c;
        }
        if ((i13 & 8) != 0) {
            j10 = wVar.f7750d;
        }
        int i14 = i12;
        return wVar.copy(i10, i11, i14, j10);
    }

    public final int component1() {
        return this.f7747a;
    }

    public final int component2() {
        return this.f7748b;
    }

    public final int component3() {
        return this.f7749c;
    }

    public final long component4() {
        return this.f7750d;
    }

    @NotNull
    public final w copy(int i10, int i11, int i12, long j10) {
        return new w(i10, i11, i12, j10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return this.f7747a == wVar.f7747a && this.f7748b == wVar.f7748b && this.f7749c == wVar.f7749c && this.f7750d == wVar.f7750d;
    }

    @NotNull
    public final String format(@NotNull x xVar, @NotNull String str) {
        return xVar.formatWithSkeleton(this, str, xVar.getLocale());
    }

    public final int getDayOfMonth() {
        return this.f7749c;
    }

    public final int getMonth() {
        return this.f7748b;
    }

    public final long getUtcTimeMillis() {
        return this.f7750d;
    }

    public final int getYear() {
        return this.f7747a;
    }

    public int hashCode() {
        return (((((this.f7747a * 31) + this.f7748b) * 31) + this.f7749c) * 31) + a2.k.a(this.f7750d);
    }

    @NotNull
    public String toString() {
        return "CalendarDate(year=" + this.f7747a + ", month=" + this.f7748b + ", dayOfMonth=" + this.f7749c + ", utcTimeMillis=" + this.f7750d + ')';
    }

    @Override // java.lang.Comparable
    public int compareTo(@NotNull w wVar) {
        return Intrinsics.compare(this.f7750d, wVar.f7750d);
    }
}
