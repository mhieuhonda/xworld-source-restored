package x3;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f47709a;

    public b() {
        this(0, 1, null);
    }

    public static /* synthetic */ b copy$default(b bVar, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = bVar.f47709a;
        }
        return bVar.copy(i10);
    }

    public final int component1() {
        return this.f47709a;
    }

    @NotNull
    public final b copy(int i10) {
        return new b(i10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && this.f47709a == ((b) obj).f47709a;
    }

    public final int getCount() {
        return this.f47709a;
    }

    public int hashCode() {
        return this.f47709a;
    }

    public final void plusAssign(int i10) {
        this.f47709a += i10;
    }

    public final void setCount(int i10) {
        this.f47709a = i10;
    }

    @NotNull
    public String toString() {
        return "DeltaCounter(count=" + this.f47709a + ')';
    }

    public b(int i10) {
        this.f47709a = i10;
    }

    public /* synthetic */ b(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 0 : i10);
    }
}
