package androidx.compose.ui.semantics;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class h {
    public static final int $stable = 0;

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final h f10169d = new h(0.0f, yb.m.rangeTo(0.0f, 0.0f), 0, 4, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f10170a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final yb.d f10171b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10172c;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final h getIndeterminate() {
            return h.f10169d;
        }

        public a() {
        }
    }

    public h(float f10, @NotNull yb.d dVar, int i10) {
        this.f10170a = f10;
        this.f10171b = dVar;
        this.f10172c = i10;
        if (Float.isNaN(f10)) {
            throw new IllegalArgumentException("current must not be NaN");
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f10170a == hVar.f10170a && Intrinsics.areEqual(this.f10171b, hVar.f10171b) && this.f10172c == hVar.f10172c;
    }

    public final float getCurrent() {
        return this.f10170a;
    }

    @NotNull
    public final yb.d getRange() {
        return this.f10171b;
    }

    public final int getSteps() {
        return this.f10172c;
    }

    public int hashCode() {
        return (((Float.floatToIntBits(this.f10170a) * 31) + this.f10171b.hashCode()) * 31) + this.f10172c;
    }

    @NotNull
    public String toString() {
        return "ProgressBarRangeInfo(current=" + this.f10170a + ", range=" + this.f10171b + ", steps=" + this.f10172c + ')';
    }

    public /* synthetic */ h(float f10, yb.d dVar, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, dVar, (i11 & 4) != 0 ? 0 : i10);
    }
}
