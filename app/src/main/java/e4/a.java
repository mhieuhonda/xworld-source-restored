package e4;

import a2.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f24318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f24319b;

    public a(long j10, float f10) {
        this.f24318a = j10;
        this.f24319b = f10;
    }

    public static /* synthetic */ a copy$default(a aVar, long j10, float f10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = aVar.f24318a;
        }
        if ((i10 & 2) != 0) {
            f10 = aVar.f24319b;
        }
        return aVar.copy(j10, f10);
    }

    public final long component1() {
        return this.f24318a;
    }

    public final float component2() {
        return this.f24319b;
    }

    @NotNull
    public final a copy(long j10, float f10) {
        return new a(j10, f10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f24318a == aVar.f24318a && Float.compare(this.f24319b, aVar.f24319b) == 0;
    }

    public final float getDataPoint() {
        return this.f24319b;
    }

    public final long getTime() {
        return this.f24318a;
    }

    public int hashCode() {
        return (k.a(this.f24318a) * 31) + Float.floatToIntBits(this.f24319b);
    }

    public final void setDataPoint(float f10) {
        this.f24319b = f10;
    }

    public final void setTime(long j10) {
        this.f24318a = j10;
    }

    @NotNull
    public String toString() {
        return "DataPointAtTime(time=" + this.f24318a + ", dataPoint=" + this.f24319b + ')';
    }
}
