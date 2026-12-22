package androidx.compose.ui.input.pointer;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class c0 {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f9165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f9166b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f9167c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f9168d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f9169e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f9170f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f9171g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f9172h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f9173i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f9174j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f9175k;

    public /* synthetic */ c0(long j10, long j11, long j12, long j13, boolean z10, float f10, int i10, boolean z11, List list, long j14, long j15, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12, j13, z10, f10, i10, z11, list, j14, j15);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: copy-rc8HELY$default, reason: not valid java name */
    public static /* synthetic */ c0 m2837copyrc8HELY$default(c0 c0Var, long j10, long j11, long j12, long j13, boolean z10, float f10, int i10, boolean z11, List list, long j14, long j15, int i11, Object obj) {
        long j16;
        long j17;
        long j18;
        long j19;
        long j20 = (i11 & 1) != 0 ? c0Var.f9165a : j10;
        long j21 = (i11 & 2) != 0 ? c0Var.f9166b : j11;
        long j22 = (i11 & 4) != 0 ? c0Var.f9167c : j12;
        long j23 = (i11 & 8) != 0 ? c0Var.f9168d : j13;
        boolean z12 = (i11 & 16) != 0 ? c0Var.f9169e : z10;
        float f11 = (i11 & 32) != 0 ? c0Var.f9170f : f10;
        int i12 = (i11 & 64) != 0 ? c0Var.f9171g : i10;
        boolean z13 = (i11 & 128) != 0 ? c0Var.f9172h : z11;
        List list2 = (i11 & 256) != 0 ? c0Var.f9173i : list;
        if ((i11 & 512) != 0) {
            j16 = j20;
            j17 = c0Var.f9174j;
        } else {
            j16 = j20;
            j17 = j14;
        }
        if ((i11 & 1024) != 0) {
            j19 = j17;
            j18 = c0Var.f9175k;
        } else {
            j18 = j15;
            j19 = j17;
        }
        return c0Var.m2844copyrc8HELY(j16, j21, j22, j23, z12, f11, i12, z13, list2, j19, j18);
    }

    /* JADX INFO: renamed from: component1-J3iCeTQ, reason: not valid java name */
    public final long m2838component1J3iCeTQ() {
        return this.f9165a;
    }

    /* JADX INFO: renamed from: component10-F1C5BW0, reason: not valid java name */
    public final long m2839component10F1C5BW0() {
        return this.f9174j;
    }

    /* JADX INFO: renamed from: component11-F1C5BW0, reason: not valid java name */
    public final long m2840component11F1C5BW0() {
        return this.f9175k;
    }

    public final long component2() {
        return this.f9166b;
    }

    /* JADX INFO: renamed from: component3-F1C5BW0, reason: not valid java name */
    public final long m2841component3F1C5BW0() {
        return this.f9167c;
    }

    /* JADX INFO: renamed from: component4-F1C5BW0, reason: not valid java name */
    public final long m2842component4F1C5BW0() {
        return this.f9168d;
    }

    public final boolean component5() {
        return this.f9169e;
    }

    public final float component6() {
        return this.f9170f;
    }

    /* JADX INFO: renamed from: component7-T8wyACA, reason: not valid java name */
    public final int m2843component7T8wyACA() {
        return this.f9171g;
    }

    public final boolean component8() {
        return this.f9172h;
    }

    @NotNull
    public final List<g> component9() {
        return this.f9173i;
    }

    @NotNull
    /* JADX INFO: renamed from: copy-rc8HELY, reason: not valid java name */
    public final c0 m2844copyrc8HELY(long j10, long j11, long j12, long j13, boolean z10, float f10, int i10, boolean z11, @NotNull List<g> list, long j14, long j15) {
        return new c0(j10, j11, j12, j13, z10, f10, i10, z11, list, j14, j15, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        return y.m2944equalsimpl0(this.f9165a, c0Var.f9165a) && this.f9166b == c0Var.f9166b && z3.f.m6844equalsimpl0(this.f9167c, c0Var.f9167c) && z3.f.m6844equalsimpl0(this.f9168d, c0Var.f9168d) && this.f9169e == c0Var.f9169e && Float.compare(this.f9170f, c0Var.f9170f) == 0 && m0.m2870equalsimpl0(this.f9171g, c0Var.f9171g) && this.f9172h == c0Var.f9172h && Intrinsics.areEqual(this.f9173i, c0Var.f9173i) && z3.f.m6844equalsimpl0(this.f9174j, c0Var.f9174j) && z3.f.m6844equalsimpl0(this.f9175k, c0Var.f9175k);
    }

    public final boolean getDown() {
        return this.f9169e;
    }

    @NotNull
    public final List<g> getHistorical() {
        return this.f9173i;
    }

    /* JADX INFO: renamed from: getId-J3iCeTQ, reason: not valid java name */
    public final long m2845getIdJ3iCeTQ() {
        return this.f9165a;
    }

    public final boolean getIssuesEnterExit() {
        return this.f9172h;
    }

    /* JADX INFO: renamed from: getOriginalEventPosition-F1C5BW0, reason: not valid java name */
    public final long m2846getOriginalEventPositionF1C5BW0() {
        return this.f9175k;
    }

    /* JADX INFO: renamed from: getPosition-F1C5BW0, reason: not valid java name */
    public final long m2847getPositionF1C5BW0() {
        return this.f9168d;
    }

    /* JADX INFO: renamed from: getPositionOnScreen-F1C5BW0, reason: not valid java name */
    public final long m2848getPositionOnScreenF1C5BW0() {
        return this.f9167c;
    }

    public final float getPressure() {
        return this.f9170f;
    }

    /* JADX INFO: renamed from: getScrollDelta-F1C5BW0, reason: not valid java name */
    public final long m2849getScrollDeltaF1C5BW0() {
        return this.f9174j;
    }

    /* JADX INFO: renamed from: getType-T8wyACA, reason: not valid java name */
    public final int m2850getTypeT8wyACA() {
        return this.f9171g;
    }

    public final long getUptime() {
        return this.f9166b;
    }

    public int hashCode() {
        return (((((((((((((((((((y.m2945hashCodeimpl(this.f9165a) * 31) + a2.k.a(this.f9166b)) * 31) + z3.f.m6849hashCodeimpl(this.f9167c)) * 31) + z3.f.m6849hashCodeimpl(this.f9168d)) * 31) + androidx.compose.animation.f.a(this.f9169e)) * 31) + Float.floatToIntBits(this.f9170f)) * 31) + m0.m2871hashCodeimpl(this.f9171g)) * 31) + androidx.compose.animation.f.a(this.f9172h)) * 31) + this.f9173i.hashCode()) * 31) + z3.f.m6849hashCodeimpl(this.f9174j)) * 31) + z3.f.m6849hashCodeimpl(this.f9175k);
    }

    @NotNull
    public String toString() {
        return "PointerInputEventData(id=" + ((Object) y.m2946toStringimpl(this.f9165a)) + ", uptime=" + this.f9166b + ", positionOnScreen=" + ((Object) z3.f.m6855toStringimpl(this.f9167c)) + ", position=" + ((Object) z3.f.m6855toStringimpl(this.f9168d)) + ", down=" + this.f9169e + ", pressure=" + this.f9170f + ", type=" + ((Object) m0.m2872toStringimpl(this.f9171g)) + ", issuesEnterExit=" + this.f9172h + ", historical=" + this.f9173i + ", scrollDelta=" + ((Object) z3.f.m6855toStringimpl(this.f9174j)) + ", originalEventPosition=" + ((Object) z3.f.m6855toStringimpl(this.f9175k)) + ')';
    }

    public c0(long j10, long j11, long j12, long j13, boolean z10, float f10, int i10, boolean z11, List list, long j14, long j15) {
        this.f9165a = j10;
        this.f9166b = j11;
        this.f9167c = j12;
        this.f9168d = j13;
        this.f9169e = z10;
        this.f9170f = f10;
        this.f9171g = i10;
        this.f9172h = z11;
        this.f9173i = list;
        this.f9174j = j14;
        this.f9175k = j15;
    }

    public /* synthetic */ c0(long j10, long j11, long j12, long j13, boolean z10, float f10, int i10, boolean z11, List list, long j14, long j15, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12, j13, z10, f10, i10, (i11 & 128) != 0 ? false : z11, (i11 & 256) != 0 ? new ArrayList() : list, (i11 & 512) != 0 ? z3.f.Companion.m6863getZeroF1C5BW0() : j14, (i11 & 1024) != 0 ? z3.f.Companion.m6863getZeroF1C5BW0() : j15, null);
    }
}
