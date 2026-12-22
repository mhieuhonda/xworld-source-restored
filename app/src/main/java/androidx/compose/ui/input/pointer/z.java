package androidx.compose.ui.input.pointer;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class z {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f9255a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f9256b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f9257c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f9258d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f9259e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f9260f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f9261g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f9262h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f9263i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f9264j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public List f9265k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f9266l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public f f9267m;

    public /* synthetic */ z(long j10, long j11, long j12, boolean z10, float f10, long j13, long j14, boolean z11, boolean z12, int i10, long j15, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12, z10, f10, j13, j14, z11, z12, i10, j15);
    }

    /* JADX INFO: renamed from: copy-0GkPj7c$default, reason: not valid java name */
    public static /* synthetic */ z m2948copy0GkPj7c$default(z zVar, long j10, long j11, long j12, boolean z10, long j13, long j14, boolean z11, f fVar, int i10, long j15, int i11, Object obj) {
        long j16;
        long j17 = (i11 & 1) != 0 ? zVar.f9255a : j10;
        long j18 = (i11 & 2) != 0 ? zVar.f9256b : j11;
        long j19 = (i11 & 4) != 0 ? zVar.f9257c : j12;
        boolean z12 = (i11 & 8) != 0 ? zVar.f9258d : z10;
        long j20 = (i11 & 16) != 0 ? zVar.f9260f : j13;
        long j21 = (i11 & 32) != 0 ? zVar.f9261g : j14;
        boolean z13 = (i11 & 64) != 0 ? zVar.f9262h : z11;
        int i12 = (i11 & 256) != 0 ? zVar.f9263i : i10;
        if ((i11 & 512) != 0) {
            j16 = zVar.f9264j;
            j17 = j17;
        } else {
            j16 = j15;
        }
        return zVar.m2954copy0GkPj7c(j17, j18, j19, z12, j20, j21, z13, fVar, i12, j16);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: copy-8H9lfAM$default, reason: not valid java name */
    public static /* synthetic */ z m2949copy8H9lfAM$default(z zVar, long j10, long j11, long j12, long j13, boolean z10, float f10, long j14, long j15, boolean z11, int i10, List list, long j16, int i11, Object obj) {
        long j17;
        List list2;
        long j18 = (i11 & 1) != 0 ? zVar.f9255a : j10;
        long j19 = (i11 & 2) != 0 ? zVar.f9256b : j11;
        long j20 = (i11 & 4) != 0 ? zVar.f9257c : j12;
        long j21 = (i11 & 8) != 0 ? zVar.f9266l : j13;
        boolean z12 = (i11 & 16) != 0 ? zVar.f9258d : z10;
        float f11 = (i11 & 32) != 0 ? zVar.f9259e : f10;
        long j22 = (i11 & 64) != 0 ? zVar.f9260f : j14;
        long j23 = (i11 & 128) != 0 ? zVar.f9261g : j15;
        long j24 = j18;
        boolean z13 = (i11 & 256) != 0 ? zVar.f9262h : z11;
        int i12 = (i11 & 512) != 0 ? zVar.f9263i : i10;
        boolean z14 = z13;
        List historical = (i11 & 1024) != 0 ? zVar.getHistorical() : list;
        if ((i11 & 2048) != 0) {
            list2 = historical;
            j17 = zVar.f9264j;
        } else {
            j17 = j16;
            list2 = historical;
        }
        return zVar.m2955copy8H9lfAM(j24, j19, j20, j21, z12, f11, j22, j23, z14, i12, list2, j17);
    }

    /* JADX INFO: renamed from: copy-JKmWfYY$default, reason: not valid java name */
    public static /* synthetic */ z m2951copyJKmWfYY$default(z zVar, long j10, long j11, long j12, boolean z10, long j13, long j14, boolean z11, int i10, long j15, int i11, Object obj) {
        long j16;
        long j17;
        long j18 = (i11 & 1) != 0 ? zVar.f9255a : j10;
        long j19 = (i11 & 2) != 0 ? zVar.f9256b : j11;
        long j20 = (i11 & 4) != 0 ? zVar.f9257c : j12;
        boolean z12 = (i11 & 8) != 0 ? zVar.f9258d : z10;
        long j21 = (i11 & 16) != 0 ? zVar.f9260f : j13;
        long j22 = (i11 & 32) != 0 ? zVar.f9261g : j14;
        boolean z13 = (i11 & 64) != 0 ? zVar.f9262h : z11;
        int i12 = (i11 & 128) != 0 ? zVar.f9263i : i10;
        if ((i11 & 256) != 0) {
            j16 = zVar.f9264j;
            j17 = j18;
        } else {
            j16 = j15;
            j17 = j18;
        }
        return zVar.m2957copyJKmWfYY(j17, j19, j20, z12, j21, j22, z13, i12, j16);
    }

    /* JADX INFO: renamed from: copy-OHpmEuE$default, reason: not valid java name */
    public static /* synthetic */ z m2952copyOHpmEuE$default(z zVar, long j10, long j11, long j12, boolean z10, long j13, long j14, boolean z11, int i10, List list, long j15, int i11, Object obj) {
        long j16;
        long j17 = (i11 & 1) != 0 ? zVar.f9255a : j10;
        long j18 = (i11 & 2) != 0 ? zVar.f9256b : j11;
        long j19 = (i11 & 4) != 0 ? zVar.f9257c : j12;
        boolean z12 = (i11 & 8) != 0 ? zVar.f9258d : z10;
        long j20 = (i11 & 16) != 0 ? zVar.f9260f : j13;
        long j21 = (i11 & 32) != 0 ? zVar.f9261g : j14;
        boolean z13 = (i11 & 64) != 0 ? zVar.f9262h : z11;
        int i12 = (i11 & 128) != 0 ? zVar.f9263i : i10;
        if ((i11 & 512) != 0) {
            j16 = zVar.f9264j;
            j17 = j17;
        } else {
            j16 = j15;
        }
        return zVar.m2958copyOHpmEuE(j17, j18, j19, z12, j20, j21, z13, i12, list, j16);
    }

    /* JADX INFO: renamed from: copy-Tn9QgHE$default, reason: not valid java name */
    public static /* synthetic */ z m2953copyTn9QgHE$default(z zVar, long j10, long j11, long j12, boolean z10, float f10, long j13, long j14, boolean z11, int i10, long j15, int i11, Object obj) {
        long j16;
        long j17;
        long j18 = (i11 & 1) != 0 ? zVar.f9255a : j10;
        long j19 = (i11 & 2) != 0 ? zVar.f9256b : j11;
        long j20 = (i11 & 4) != 0 ? zVar.f9257c : j12;
        boolean z12 = (i11 & 8) != 0 ? zVar.f9258d : z10;
        float f11 = (i11 & 16) != 0 ? zVar.f9259e : f10;
        long j21 = (i11 & 32) != 0 ? zVar.f9260f : j13;
        long j22 = (i11 & 64) != 0 ? zVar.f9261g : j14;
        boolean z13 = (i11 & 128) != 0 ? zVar.f9262h : z11;
        int i12 = (i11 & 256) != 0 ? zVar.f9263i : i10;
        if ((i11 & 512) != 0) {
            j16 = zVar.f9264j;
            j17 = j18;
        } else {
            j16 = j15;
            j17 = j18;
        }
        return zVar.m2959copyTn9QgHE(j17, j19, j20, z12, f11, j21, j22, z13, i12, j16);
    }

    public static /* synthetic */ void getConsumed$annotations() {
    }

    public static /* synthetic */ void getHistorical$annotations() {
    }

    public static /* synthetic */ void isConsumed$annotations() {
    }

    public final void consume() {
        this.f9267m.setDownChange(true);
        this.f9267m.setPositionChange(true);
    }

    @NotNull
    /* JADX INFO: renamed from: copy-0GkPj7c, reason: not valid java name */
    public final z m2954copy0GkPj7c(long j10, long j11, long j12, boolean z10, long j13, long j14, boolean z11, @NotNull f fVar, int i10, long j15) {
        z zVar = new z(j10, j11, j12, z10, this.f9259e, j13, j14, z11, fVar.getDownChange() || fVar.getPositionChange(), i10, getHistorical(), j15, this.f9266l, null);
        this.f9267m = fVar;
        return zVar;
    }

    @NotNull
    /* JADX INFO: renamed from: copy-8H9lfAM, reason: not valid java name */
    public final z m2955copy8H9lfAM(long j10, long j11, long j12, long j13, boolean z10, float f10, long j14, long j15, boolean z11, int i10, @NotNull List<g> list, long j16) {
        z zVar = new z(j10, j11, j12, z10, f10, j14, j15, z11, false, i10, list, j16, j13, null);
        zVar.f9267m = this.f9267m;
        return zVar;
    }

    /* JADX INFO: renamed from: copy-Ezr-O64, reason: not valid java name */
    public final /* synthetic */ z m2956copyEzrO64(long j10, long j11, long j12, boolean z10, long j13, long j14, boolean z11, f fVar, int i10) {
        z zVar = new z(j10, j11, j12, z10, this.f9259e, j13, j14, z11, fVar.getDownChange() || fVar.getPositionChange(), i10, getHistorical(), this.f9264j, this.f9266l, null);
        this.f9267m = fVar;
        return zVar;
    }

    @NotNull
    /* JADX INFO: renamed from: copy-JKmWfYY, reason: not valid java name */
    public final z m2957copyJKmWfYY(long j10, long j11, long j12, boolean z10, long j13, long j14, boolean z11, int i10, long j15) {
        return m2949copy8H9lfAM$default(this, j10, j11, j12, 0L, z10, this.f9259e, j13, j14, z11, i10, getHistorical(), j15, 8, null);
    }

    @NotNull
    /* JADX INFO: renamed from: copy-OHpmEuE, reason: not valid java name */
    public final z m2958copyOHpmEuE(long j10, long j11, long j12, boolean z10, long j13, long j14, boolean z11, int i10, @NotNull List<g> list, long j15) {
        return m2949copy8H9lfAM$default(this, j10, j11, j12, 0L, z10, this.f9259e, j13, j14, z11, i10, list, j15, 8, null);
    }

    @NotNull
    /* JADX INFO: renamed from: copy-Tn9QgHE, reason: not valid java name */
    public final z m2959copyTn9QgHE(long j10, long j11, long j12, boolean z10, float f10, long j13, long j14, boolean z11, int i10, long j15) {
        z zVar = new z(j10, j11, j12, z10, f10, j13, j14, z11, false, i10, getHistorical(), j15, this.f9266l, null);
        zVar.f9267m = this.f9267m;
        return zVar;
    }

    @NotNull
    public final f getConsumed() {
        return this.f9267m;
    }

    @NotNull
    public final List<g> getHistorical() {
        List<g> list = this.f9265k;
        return list == null ? kotlin.collections.f0.emptyList() : list;
    }

    /* JADX INFO: renamed from: getId-J3iCeTQ, reason: not valid java name */
    public final long m2960getIdJ3iCeTQ() {
        return this.f9255a;
    }

    /* JADX INFO: renamed from: getOriginalEventPosition-F1C5BW0$ui_release, reason: not valid java name */
    public final long m2961getOriginalEventPositionF1C5BW0$ui_release() {
        return this.f9266l;
    }

    /* JADX INFO: renamed from: getPosition-F1C5BW0, reason: not valid java name */
    public final long m2962getPositionF1C5BW0() {
        return this.f9257c;
    }

    public final boolean getPressed() {
        return this.f9258d;
    }

    public final float getPressure() {
        return this.f9259e;
    }

    /* JADX INFO: renamed from: getPreviousPosition-F1C5BW0, reason: not valid java name */
    public final long m2963getPreviousPositionF1C5BW0() {
        return this.f9261g;
    }

    public final boolean getPreviousPressed() {
        return this.f9262h;
    }

    public final long getPreviousUptimeMillis() {
        return this.f9260f;
    }

    /* JADX INFO: renamed from: getScrollDelta-F1C5BW0, reason: not valid java name */
    public final long m2964getScrollDeltaF1C5BW0() {
        return this.f9264j;
    }

    /* JADX INFO: renamed from: getType-T8wyACA, reason: not valid java name */
    public final int m2965getTypeT8wyACA() {
        return this.f9263i;
    }

    public final long getUptimeMillis() {
        return this.f9256b;
    }

    public final boolean isConsumed() {
        return this.f9267m.getDownChange() || this.f9267m.getPositionChange();
    }

    /* JADX INFO: renamed from: setOriginalEventPosition-k-4lQ0M$ui_release, reason: not valid java name */
    public final void m2966setOriginalEventPositionk4lQ0M$ui_release(long j10) {
        this.f9266l = j10;
    }

    @NotNull
    public String toString() {
        return "PointerInputChange(id=" + ((Object) y.m2946toStringimpl(this.f9255a)) + ", uptimeMillis=" + this.f9256b + ", position=" + ((Object) z3.f.m6855toStringimpl(this.f9257c)) + ", pressed=" + this.f9258d + ", pressure=" + this.f9259e + ", previousUptimeMillis=" + this.f9260f + ", previousPosition=" + ((Object) z3.f.m6855toStringimpl(this.f9261g)) + ", previousPressed=" + this.f9262h + ", isConsumed=" + isConsumed() + ", type=" + ((Object) m0.m2872toStringimpl(this.f9263i)) + ", historical=" + getHistorical() + ",scrollDelta=" + ((Object) z3.f.m6855toStringimpl(this.f9264j)) + ')';
    }

    public /* synthetic */ z(long j10, long j11, long j12, boolean z10, float f10, long j13, long j14, boolean z11, boolean z12, int i10, List list, long j15, long j16, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12, z10, f10, j13, j14, z11, z12, i10, list, j15, j16);
    }

    public /* synthetic */ z(long j10, long j11, long j12, boolean z10, long j13, long j14, boolean z11, f fVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12, z10, j13, j14, z11, fVar, i10);
    }

    public /* synthetic */ z(long j10, long j11, long j12, boolean z10, long j13, long j14, boolean z11, boolean z12, int i10, long j15, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12, z10, j13, j14, z11, z12, i10, j15);
    }

    public z(long j10, long j11, long j12, boolean z10, float f10, long j13, long j14, boolean z11, boolean z12, int i10, long j15) {
        this.f9255a = j10;
        this.f9256b = j11;
        this.f9257c = j12;
        this.f9258d = z10;
        this.f9259e = f10;
        this.f9260f = j13;
        this.f9261g = j14;
        this.f9262h = z11;
        this.f9263i = i10;
        this.f9264j = j15;
        this.f9266l = z3.f.Companion.m6863getZeroF1C5BW0();
        this.f9267m = new f(z12, z12);
    }

    public /* synthetic */ z(long j10, long j11, long j12, boolean z10, float f10, long j13, long j14, boolean z11, boolean z12, int i10, long j15, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12, z10, f10, j13, j14, z11, z12, (i11 & 512) != 0 ? m0.Companion.m2877getTouchT8wyACA() : i10, (i11 & 1024) != 0 ? z3.f.Companion.m6863getZeroF1C5BW0() : j15, (DefaultConstructorMarker) null);
    }

    public /* synthetic */ z(long j10, long j11, long j12, boolean z10, long j13, long j14, boolean z11, boolean z12, int i10, long j15, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12, z10, j13, j14, z11, z12, (i11 & 256) != 0 ? m0.Companion.m2877getTouchT8wyACA() : i10, (i11 & 512) != 0 ? z3.f.Companion.m6863getZeroF1C5BW0() : j15, (DefaultConstructorMarker) null);
    }

    public z(long j10, long j11, long j12, boolean z10, long j13, long j14, boolean z11, boolean z12, int i10, long j15) {
        this(j10, j11, j12, z10, 1.0f, j13, j14, z11, z12, i10, j15, (DefaultConstructorMarker) null);
    }

    public /* synthetic */ z(long j10, long j11, long j12, boolean z10, long j13, long j14, boolean z11, f fVar, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12, z10, j13, j14, z11, fVar, (i11 & 256) != 0 ? m0.Companion.m2877getTouchT8wyACA() : i10, (DefaultConstructorMarker) null);
    }

    public z(long j10, long j11, long j12, boolean z10, long j13, long j14, boolean z11, f fVar, int i10) {
        this(j10, j11, j12, z10, 1.0f, j13, j14, z11, fVar.getDownChange() || fVar.getPositionChange(), i10, z3.f.Companion.m6863getZeroF1C5BW0(), (DefaultConstructorMarker) null);
    }

    public z(long j10, long j11, long j12, boolean z10, float f10, long j13, long j14, boolean z11, boolean z12, int i10, List list, long j15, long j16) {
        this(j10, j11, j12, z10, f10, j13, j14, z11, z12, i10, j15, (DefaultConstructorMarker) null);
        this.f9265k = list;
        this.f9266l = j16;
    }
}
