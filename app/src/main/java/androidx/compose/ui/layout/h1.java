package androidx.compose.ui.layout;

import androidx.compose.ui.graphics.m4;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class h1 implements q0 {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9390b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f9391c = o4.v.IntSize(0, 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f9392d = PlaceableKt.f9355b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f9393e = o4.q.Companion.m5730getZeronOccac();

    public static abstract class a {
        public static final int $stable = 0;

        public static /* synthetic */ void place$default(a aVar, h1 h1Var, int i10, int i11, float f10, int i12, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: place");
            }
            if ((i12 & 4) != 0) {
                f10 = 0.0f;
            }
            aVar.place(h1Var, i10, i11, f10);
        }

        /* JADX INFO: renamed from: place-70tqf50$default, reason: not valid java name */
        public static /* synthetic */ void m3010place70tqf50$default(a aVar, h1 h1Var, long j10, float f10, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: place-70tqf50");
            }
            if ((i10 & 2) != 0) {
                f10 = 0.0f;
            }
            aVar.m3014place70tqf50(h1Var, j10, f10);
        }

        public static /* synthetic */ void placeRelative$default(a aVar, h1 h1Var, int i10, int i11, float f10, int i12, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeRelative");
            }
            if ((i12 & 4) != 0) {
                f10 = 0.0f;
            }
            aVar.placeRelative(h1Var, i10, i11, f10);
        }

        /* JADX INFO: renamed from: placeRelative-70tqf50$default, reason: not valid java name */
        public static /* synthetic */ void m3011placeRelative70tqf50$default(a aVar, h1 h1Var, long j10, float f10, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeRelative-70tqf50");
            }
            if ((i10 & 2) != 0) {
                f10 = 0.0f;
            }
            aVar.m3017placeRelative70tqf50(h1Var, j10, f10);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void placeRelativeWithLayer$default(a aVar, h1 h1Var, int i10, int i11, float f10, Function1 function1, int i12, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeRelativeWithLayer");
            }
            if ((i12 & 4) != 0) {
                f10 = 0.0f;
            }
            float f11 = f10;
            if ((i12 & 8) != 0) {
                function1 = PlaceableKt.f9354a;
            }
            aVar.placeRelativeWithLayer(h1Var, i10, i11, f11, function1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: placeRelativeWithLayer-aW-9-wM$default, reason: not valid java name */
        public static /* synthetic */ void m3012placeRelativeWithLayeraW9wM$default(a aVar, h1 h1Var, long j10, float f10, Function1 function1, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeRelativeWithLayer-aW-9-wM");
            }
            if ((i10 & 2) != 0) {
                f10 = 0.0f;
            }
            float f11 = f10;
            if ((i10 & 4) != 0) {
                function1 = PlaceableKt.f9354a;
            }
            aVar.m3018placeRelativeWithLayeraW9wM(h1Var, j10, f11, function1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void placeWithLayer$default(a aVar, h1 h1Var, int i10, int i11, float f10, Function1 function1, int i12, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeWithLayer");
            }
            if ((i12 & 4) != 0) {
                f10 = 0.0f;
            }
            float f11 = f10;
            if ((i12 & 8) != 0) {
                function1 = PlaceableKt.f9354a;
            }
            aVar.placeWithLayer(h1Var, i10, i11, f11, function1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: placeWithLayer-aW-9-wM$default, reason: not valid java name */
        public static /* synthetic */ void m3013placeWithLayeraW9wM$default(a aVar, h1 h1Var, long j10, float f10, Function1 function1, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeWithLayer-aW-9-wM");
            }
            if ((i10 & 2) != 0) {
                f10 = 0.0f;
            }
            float f11 = f10;
            if ((i10 & 4) != 0) {
                function1 = PlaceableKt.f9354a;
            }
            aVar.m3019placeWithLayeraW9wM(h1Var, j10, f11, function1);
        }

        public s getCoordinates() {
            return null;
        }

        @NotNull
        public abstract LayoutDirection getParentLayoutDirection();

        public abstract int getParentWidth();

        public final void place(@NotNull h1 h1Var, int i10, int i11, float f10) {
            long jIntOffset = o4.r.IntOffset(i10, i11);
            long j10 = h1Var.f9393e;
            h1Var.mo2970placeAtf8xVGno(o4.r.IntOffset(o4.q.m5720getXimpl(jIntOffset) + o4.q.m5720getXimpl(j10), o4.q.m5721getYimpl(jIntOffset) + o4.q.m5721getYimpl(j10)), f10, null);
        }

        /* JADX INFO: renamed from: place-70tqf50, reason: not valid java name */
        public final void m3014place70tqf50(@NotNull h1 h1Var, long j10, float f10) {
            long j11 = h1Var.f9393e;
            h1Var.mo2970placeAtf8xVGno(o4.r.IntOffset(o4.q.m5720getXimpl(j10) + o4.q.m5720getXimpl(j11), o4.q.m5721getYimpl(j10) + o4.q.m5721getYimpl(j11)), f10, null);
        }

        /* JADX INFO: renamed from: placeApparentToRealOffset-aW-9-wM$ui_release, reason: not valid java name */
        public final void m3015placeApparentToRealOffsetaW9wM$ui_release(@NotNull h1 h1Var, long j10, float f10, Function1<? super m4, Unit> function1) {
            long j11 = h1Var.f9393e;
            h1Var.mo2970placeAtf8xVGno(o4.r.IntOffset(o4.q.m5720getXimpl(j10) + o4.q.m5720getXimpl(j11), o4.q.m5721getYimpl(j10) + o4.q.m5721getYimpl(j11)), f10, function1);
        }

        /* JADX INFO: renamed from: placeAutoMirrored-aW-9-wM$ui_release, reason: not valid java name */
        public final void m3016placeAutoMirroredaW9wM$ui_release(@NotNull h1 h1Var, long j10, float f10, Function1<? super m4, Unit> function1) {
            if (getParentLayoutDirection() == LayoutDirection.Ltr || getParentWidth() == 0) {
                long j11 = h1Var.f9393e;
                h1Var.mo2970placeAtf8xVGno(o4.r.IntOffset(o4.q.m5720getXimpl(j10) + o4.q.m5720getXimpl(j11), o4.q.m5721getYimpl(j10) + o4.q.m5721getYimpl(j11)), f10, function1);
            } else {
                long jIntOffset = o4.r.IntOffset((getParentWidth() - h1Var.getWidth()) - o4.q.m5720getXimpl(j10), o4.q.m5721getYimpl(j10));
                long j12 = h1Var.f9393e;
                h1Var.mo2970placeAtf8xVGno(o4.r.IntOffset(o4.q.m5720getXimpl(jIntOffset) + o4.q.m5720getXimpl(j12), o4.q.m5721getYimpl(jIntOffset) + o4.q.m5721getYimpl(j12)), f10, function1);
            }
        }

        public final void placeRelative(@NotNull h1 h1Var, int i10, int i11, float f10) {
            long jIntOffset = o4.r.IntOffset(i10, i11);
            if (getParentLayoutDirection() == LayoutDirection.Ltr || getParentWidth() == 0) {
                long j10 = h1Var.f9393e;
                h1Var.mo2970placeAtf8xVGno(o4.r.IntOffset(o4.q.m5720getXimpl(jIntOffset) + o4.q.m5720getXimpl(j10), o4.q.m5721getYimpl(jIntOffset) + o4.q.m5721getYimpl(j10)), f10, null);
            } else {
                long jIntOffset2 = o4.r.IntOffset((getParentWidth() - h1Var.getWidth()) - o4.q.m5720getXimpl(jIntOffset), o4.q.m5721getYimpl(jIntOffset));
                long j11 = h1Var.f9393e;
                h1Var.mo2970placeAtf8xVGno(o4.r.IntOffset(o4.q.m5720getXimpl(jIntOffset2) + o4.q.m5720getXimpl(j11), o4.q.m5721getYimpl(jIntOffset2) + o4.q.m5721getYimpl(j11)), f10, null);
            }
        }

        /* JADX INFO: renamed from: placeRelative-70tqf50, reason: not valid java name */
        public final void m3017placeRelative70tqf50(@NotNull h1 h1Var, long j10, float f10) {
            if (getParentLayoutDirection() == LayoutDirection.Ltr || getParentWidth() == 0) {
                long j11 = h1Var.f9393e;
                h1Var.mo2970placeAtf8xVGno(o4.r.IntOffset(o4.q.m5720getXimpl(j10) + o4.q.m5720getXimpl(j11), o4.q.m5721getYimpl(j10) + o4.q.m5721getYimpl(j11)), f10, null);
            } else {
                long jIntOffset = o4.r.IntOffset((getParentWidth() - h1Var.getWidth()) - o4.q.m5720getXimpl(j10), o4.q.m5721getYimpl(j10));
                long j12 = h1Var.f9393e;
                h1Var.mo2970placeAtf8xVGno(o4.r.IntOffset(o4.q.m5720getXimpl(jIntOffset) + o4.q.m5720getXimpl(j12), o4.q.m5721getYimpl(jIntOffset) + o4.q.m5721getYimpl(j12)), f10, null);
            }
        }

        public final void placeRelativeWithLayer(@NotNull h1 h1Var, int i10, int i11, float f10, @NotNull Function1<? super m4, Unit> function1) {
            long jIntOffset = o4.r.IntOffset(i10, i11);
            if (getParentLayoutDirection() == LayoutDirection.Ltr || getParentWidth() == 0) {
                long j10 = h1Var.f9393e;
                h1Var.mo2970placeAtf8xVGno(o4.r.IntOffset(o4.q.m5720getXimpl(jIntOffset) + o4.q.m5720getXimpl(j10), o4.q.m5721getYimpl(jIntOffset) + o4.q.m5721getYimpl(j10)), f10, function1);
            } else {
                long jIntOffset2 = o4.r.IntOffset((getParentWidth() - h1Var.getWidth()) - o4.q.m5720getXimpl(jIntOffset), o4.q.m5721getYimpl(jIntOffset));
                long j11 = h1Var.f9393e;
                h1Var.mo2970placeAtf8xVGno(o4.r.IntOffset(o4.q.m5720getXimpl(jIntOffset2) + o4.q.m5720getXimpl(j11), o4.q.m5721getYimpl(jIntOffset2) + o4.q.m5721getYimpl(j11)), f10, function1);
            }
        }

        /* JADX INFO: renamed from: placeRelativeWithLayer-aW-9-wM, reason: not valid java name */
        public final void m3018placeRelativeWithLayeraW9wM(@NotNull h1 h1Var, long j10, float f10, @NotNull Function1<? super m4, Unit> function1) {
            if (getParentLayoutDirection() == LayoutDirection.Ltr || getParentWidth() == 0) {
                long j11 = h1Var.f9393e;
                h1Var.mo2970placeAtf8xVGno(o4.r.IntOffset(o4.q.m5720getXimpl(j10) + o4.q.m5720getXimpl(j11), o4.q.m5721getYimpl(j10) + o4.q.m5721getYimpl(j11)), f10, function1);
            } else {
                long jIntOffset = o4.r.IntOffset((getParentWidth() - h1Var.getWidth()) - o4.q.m5720getXimpl(j10), o4.q.m5721getYimpl(j10));
                long j12 = h1Var.f9393e;
                h1Var.mo2970placeAtf8xVGno(o4.r.IntOffset(o4.q.m5720getXimpl(jIntOffset) + o4.q.m5720getXimpl(j12), o4.q.m5721getYimpl(jIntOffset) + o4.q.m5721getYimpl(j12)), f10, function1);
            }
        }

        public final void placeWithLayer(@NotNull h1 h1Var, int i10, int i11, float f10, @NotNull Function1<? super m4, Unit> function1) {
            long jIntOffset = o4.r.IntOffset(i10, i11);
            long j10 = h1Var.f9393e;
            h1Var.mo2970placeAtf8xVGno(o4.r.IntOffset(o4.q.m5720getXimpl(jIntOffset) + o4.q.m5720getXimpl(j10), o4.q.m5721getYimpl(jIntOffset) + o4.q.m5721getYimpl(j10)), f10, function1);
        }

        /* JADX INFO: renamed from: placeWithLayer-aW-9-wM, reason: not valid java name */
        public final void m3019placeWithLayeraW9wM(@NotNull h1 h1Var, long j10, float f10, @NotNull Function1<? super m4, Unit> function1) {
            long j11 = h1Var.f9393e;
            h1Var.mo2970placeAtf8xVGno(o4.r.IntOffset(o4.q.m5720getXimpl(j10) + o4.q.m5720getXimpl(j11), o4.q.m5721getYimpl(j10) + o4.q.m5721getYimpl(j11)), f10, function1);
        }
    }

    public final void a() {
        this.f9389a = kotlin.ranges.f.coerceIn(o4.u.m5762getWidthimpl(this.f9391c), o4.b.m5584getMinWidthimpl(this.f9392d), o4.b.m5582getMaxWidthimpl(this.f9392d));
        this.f9390b = kotlin.ranges.f.coerceIn(o4.u.m5761getHeightimpl(this.f9391c), o4.b.m5583getMinHeightimpl(this.f9392d), o4.b.m5581getMaxHeightimpl(this.f9392d));
        this.f9393e = o4.r.IntOffset((this.f9389a - o4.u.m5762getWidthimpl(this.f9391c)) / 2, (this.f9390b - o4.u.m5761getHeightimpl(this.f9391c)) / 2);
    }

    @Override // androidx.compose.ui.layout.q0
    public abstract /* synthetic */ int get(@NotNull androidx.compose.ui.layout.a aVar);

    /* JADX INFO: renamed from: getApparentToRealOffset-nOcc-ac, reason: not valid java name */
    public final long m3005getApparentToRealOffsetnOccac() {
        return this.f9393e;
    }

    public final int getHeight() {
        return this.f9390b;
    }

    @Override // androidx.compose.ui.layout.q0
    public int getMeasuredHeight() {
        return o4.u.m5761getHeightimpl(this.f9391c);
    }

    /* JADX INFO: renamed from: getMeasuredSize-YbymL2g, reason: not valid java name */
    public final long m3006getMeasuredSizeYbymL2g() {
        return this.f9391c;
    }

    @Override // androidx.compose.ui.layout.q0
    public int getMeasuredWidth() {
        return o4.u.m5762getWidthimpl(this.f9391c);
    }

    /* JADX INFO: renamed from: getMeasurementConstraints-msEJaDk, reason: not valid java name */
    public final long m3007getMeasurementConstraintsmsEJaDk() {
        return this.f9392d;
    }

    @Override // androidx.compose.ui.layout.q0, androidx.compose.ui.layout.j0, androidx.compose.ui.layout.n
    public /* bridge */ /* synthetic */ Object getParentData() {
        return p0.a(this);
    }

    public final int getWidth() {
        return this.f9389a;
    }

    /* JADX INFO: renamed from: placeAt-f8xVGno */
    public abstract void mo2970placeAtf8xVGno(long j10, float f10, Function1<? super m4, Unit> function1);

    /* JADX INFO: renamed from: setMeasuredSize-ozmzZPI, reason: not valid java name */
    public final void m3008setMeasuredSizeozmzZPI(long j10) {
        if (o4.u.m5760equalsimpl0(this.f9391c, j10)) {
            return;
        }
        this.f9391c = j10;
        a();
    }

    /* JADX INFO: renamed from: setMeasurementConstraints-BRTryo0, reason: not valid java name */
    public final void m3009setMeasurementConstraintsBRTryo0(long j10) {
        if (o4.b.m5576equalsimpl0(this.f9392d, j10)) {
            return;
        }
        this.f9392d = j10;
        a();
    }
}
