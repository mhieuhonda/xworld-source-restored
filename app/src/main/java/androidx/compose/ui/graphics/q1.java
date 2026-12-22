package androidx.compose.ui.graphics;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class q1 {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f8844a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: horizontalGradient-8A-3gB4$default, reason: not valid java name */
        public static /* synthetic */ q1 m2672horizontalGradient8A3gB4$default(a aVar, List list, float f10, float f11, int i10, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                f10 = 0.0f;
            }
            if ((i11 & 4) != 0) {
                f11 = Float.POSITIVE_INFINITY;
            }
            if ((i11 & 8) != 0) {
                i10 = f6.Companion.m2480getClamp3opZhB0();
            }
            return aVar.m2682horizontalGradient8A3gB4((List<b2>) list, f10, f11, i10);
        }

        /* JADX INFO: renamed from: linearGradient-mHitzGk$default, reason: not valid java name */
        public static /* synthetic */ q1 m2675linearGradientmHitzGk$default(a aVar, Pair[] pairArr, long j10, long j11, int i10, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                j10 = z3.f.Companion.m6863getZeroF1C5BW0();
            }
            long j12 = j10;
            if ((i11 & 4) != 0) {
                j11 = z3.f.Companion.m6861getInfiniteF1C5BW0();
            }
            long j13 = j11;
            if ((i11 & 8) != 0) {
                i10 = f6.Companion.m2480getClamp3opZhB0();
            }
            return aVar.m2685linearGradientmHitzGk((Pair<Float, b2>[]) pairArr, j12, j13, i10);
        }

        /* JADX INFO: renamed from: radialGradient-P_Vx-Ks$default, reason: not valid java name */
        public static /* synthetic */ q1 m2677radialGradientP_VxKs$default(a aVar, Pair[] pairArr, long j10, float f10, int i10, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                j10 = z3.f.Companion.m6862getUnspecifiedF1C5BW0();
            }
            long j11 = j10;
            if ((i11 & 4) != 0) {
                f10 = Float.POSITIVE_INFINITY;
            }
            float f11 = f10;
            if ((i11 & 8) != 0) {
                i10 = f6.Companion.m2480getClamp3opZhB0();
            }
            return aVar.m2687radialGradientP_VxKs((Pair<Float, b2>[]) pairArr, j11, f11, i10);
        }

        /* JADX INFO: renamed from: sweepGradient-Uv8p0NA$default, reason: not valid java name */
        public static /* synthetic */ q1 m2679sweepGradientUv8p0NA$default(a aVar, Pair[] pairArr, long j10, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                j10 = z3.f.Companion.m6862getUnspecifiedF1C5BW0();
            }
            return aVar.m2689sweepGradientUv8p0NA((Pair<Float, b2>[]) pairArr, j10);
        }

        /* JADX INFO: renamed from: verticalGradient-8A-3gB4$default, reason: not valid java name */
        public static /* synthetic */ q1 m2680verticalGradient8A3gB4$default(a aVar, List list, float f10, float f11, int i10, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                f10 = 0.0f;
            }
            if ((i11 & 4) != 0) {
                f11 = Float.POSITIVE_INFINITY;
            }
            if ((i11 & 8) != 0) {
                i10 = f6.Companion.m2480getClamp3opZhB0();
            }
            return aVar.m2690verticalGradient8A3gB4((List<b2>) list, f10, f11, i10);
        }

        @NotNull
        /* JADX INFO: renamed from: horizontalGradient-8A-3gB4, reason: not valid java name */
        public final q1 m2682horizontalGradient8A3gB4(@NotNull List<b2> list, float f10, float f11, int i10) {
            return m2684linearGradientmHitzGk(list, z3.g.Offset(f10, 0.0f), z3.g.Offset(f11, 0.0f), i10);
        }

        @NotNull
        /* JADX INFO: renamed from: linearGradient-mHitzGk, reason: not valid java name */
        public final q1 m2685linearGradientmHitzGk(@NotNull Pair<Float, b2>[] pairArr, long j10, long j11, int i10) {
            ArrayList arrayList = new ArrayList(pairArr.length);
            for (Pair<Float, b2> pair : pairArr) {
                arrayList.add(b2.m2303boximpl(pair.getSecond().m2323unboximpl()));
            }
            ArrayList arrayList2 = new ArrayList(pairArr.length);
            for (Pair<Float, b2> pair2 : pairArr) {
                arrayList2.add(Float.valueOf(pair2.getFirst().floatValue()));
            }
            return new t4(arrayList, arrayList2, j10, j11, i10, null);
        }

        @NotNull
        /* JADX INFO: renamed from: radialGradient-P_Vx-Ks, reason: not valid java name */
        public final q1 m2687radialGradientP_VxKs(@NotNull Pair<Float, b2>[] pairArr, long j10, float f10, int i10) {
            ArrayList arrayList = new ArrayList(pairArr.length);
            for (Pair<Float, b2> pair : pairArr) {
                arrayList.add(b2.m2303boximpl(pair.getSecond().m2323unboximpl()));
            }
            ArrayList arrayList2 = new ArrayList(pairArr.length);
            for (Pair<Float, b2> pair2 : pairArr) {
                arrayList2.add(Float.valueOf(pair2.getFirst().floatValue()));
            }
            return new k5(arrayList, arrayList2, j10, f10, i10, null);
        }

        @NotNull
        /* JADX INFO: renamed from: sweepGradient-Uv8p0NA, reason: not valid java name */
        public final q1 m2689sweepGradientUv8p0NA(@NotNull Pair<Float, b2>[] pairArr, long j10) {
            ArrayList arrayList = new ArrayList(pairArr.length);
            for (Pair<Float, b2> pair : pairArr) {
                arrayList.add(b2.m2303boximpl(pair.getSecond().m2323unboximpl()));
            }
            ArrayList arrayList2 = new ArrayList(pairArr.length);
            for (Pair<Float, b2> pair2 : pairArr) {
                arrayList2.add(Float.valueOf(pair2.getFirst().floatValue()));
            }
            return new e6(j10, arrayList, arrayList2, null);
        }

        @NotNull
        /* JADX INFO: renamed from: verticalGradient-8A-3gB4, reason: not valid java name */
        public final q1 m2690verticalGradient8A3gB4(@NotNull List<b2> list, float f10, float f11, int i10) {
            return m2684linearGradientmHitzGk(list, z3.g.Offset(0.0f, f10), z3.g.Offset(0.0f, f11), i10);
        }

        public a() {
        }

        @NotNull
        /* JADX INFO: renamed from: horizontalGradient-8A-3gB4, reason: not valid java name */
        public final q1 m2683horizontalGradient8A3gB4(@NotNull Pair<Float, b2>[] pairArr, float f10, float f11, int i10) {
            return m2685linearGradientmHitzGk((Pair<Float, b2>[]) Arrays.copyOf(pairArr, pairArr.length), z3.g.Offset(f10, 0.0f), z3.g.Offset(f11, 0.0f), i10);
        }

        @NotNull
        /* JADX INFO: renamed from: verticalGradient-8A-3gB4, reason: not valid java name */
        public final q1 m2691verticalGradient8A3gB4(@NotNull Pair<Float, b2>[] pairArr, float f10, float f11, int i10) {
            return m2685linearGradientmHitzGk((Pair<Float, b2>[]) Arrays.copyOf(pairArr, pairArr.length), z3.g.Offset(0.0f, f10), z3.g.Offset(0.0f, f11), i10);
        }

        /* JADX INFO: renamed from: horizontalGradient-8A-3gB4$default, reason: not valid java name */
        public static /* synthetic */ q1 m2673horizontalGradient8A3gB4$default(a aVar, Pair[] pairArr, float f10, float f11, int i10, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                f10 = 0.0f;
            }
            if ((i11 & 4) != 0) {
                f11 = Float.POSITIVE_INFINITY;
            }
            if ((i11 & 8) != 0) {
                i10 = f6.Companion.m2480getClamp3opZhB0();
            }
            return aVar.m2683horizontalGradient8A3gB4((Pair<Float, b2>[]) pairArr, f10, f11, i10);
        }

        /* JADX INFO: renamed from: sweepGradient-Uv8p0NA$default, reason: not valid java name */
        public static /* synthetic */ q1 m2678sweepGradientUv8p0NA$default(a aVar, List list, long j10, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                j10 = z3.f.Companion.m6862getUnspecifiedF1C5BW0();
            }
            return aVar.m2688sweepGradientUv8p0NA((List<b2>) list, j10);
        }

        /* JADX INFO: renamed from: verticalGradient-8A-3gB4$default, reason: not valid java name */
        public static /* synthetic */ q1 m2681verticalGradient8A3gB4$default(a aVar, Pair[] pairArr, float f10, float f11, int i10, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                f10 = 0.0f;
            }
            if ((i11 & 4) != 0) {
                f11 = Float.POSITIVE_INFINITY;
            }
            if ((i11 & 8) != 0) {
                i10 = f6.Companion.m2480getClamp3opZhB0();
            }
            return aVar.m2691verticalGradient8A3gB4((Pair<Float, b2>[]) pairArr, f10, f11, i10);
        }

        /* JADX INFO: renamed from: radialGradient-P_Vx-Ks$default, reason: not valid java name */
        public static /* synthetic */ q1 m2676radialGradientP_VxKs$default(a aVar, List list, long j10, float f10, int i10, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                j10 = z3.f.Companion.m6862getUnspecifiedF1C5BW0();
            }
            long j11 = j10;
            if ((i11 & 4) != 0) {
                f10 = Float.POSITIVE_INFINITY;
            }
            float f11 = f10;
            if ((i11 & 8) != 0) {
                i10 = f6.Companion.m2480getClamp3opZhB0();
            }
            return aVar.m2686radialGradientP_VxKs((List<b2>) list, j11, f11, i10);
        }

        @NotNull
        /* JADX INFO: renamed from: linearGradient-mHitzGk, reason: not valid java name */
        public final q1 m2684linearGradientmHitzGk(@NotNull List<b2> list, long j10, long j11, int i10) {
            return new t4(list, null, j10, j11, i10, null);
        }

        @NotNull
        /* JADX INFO: renamed from: radialGradient-P_Vx-Ks, reason: not valid java name */
        public final q1 m2686radialGradientP_VxKs(@NotNull List<b2> list, long j10, float f10, int i10) {
            return new k5(list, null, j10, f10, i10, null);
        }

        @NotNull
        /* JADX INFO: renamed from: sweepGradient-Uv8p0NA, reason: not valid java name */
        public final q1 m2688sweepGradientUv8p0NA(@NotNull List<b2> list, long j10) {
            return new e6(j10, list, null, null);
        }

        /* JADX INFO: renamed from: linearGradient-mHitzGk$default, reason: not valid java name */
        public static /* synthetic */ q1 m2674linearGradientmHitzGk$default(a aVar, List list, long j10, long j11, int i10, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                j10 = z3.f.Companion.m6863getZeroF1C5BW0();
            }
            long j12 = j10;
            if ((i11 & 4) != 0) {
                j11 = z3.f.Companion.m6861getInfiniteF1C5BW0();
            }
            long j13 = j11;
            if ((i11 & 8) != 0) {
                i10 = f6.Companion.m2480getClamp3opZhB0();
            }
            return aVar.m2684linearGradientmHitzGk((List<b2>) list, j12, j13, i10);
        }
    }

    public /* synthetic */ q1(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: renamed from: applyTo-Pq9zytI */
    public abstract void mo2297applyToPq9zytI(long j10, @NotNull z4 z4Var, float f10);

    /* JADX INFO: renamed from: getIntrinsicSize-NH-jbRc */
    public long mo2647getIntrinsicSizeNHjbRc() {
        return this.f8844a;
    }

    public q1() {
        this.f8844a = z3.l.Companion.m6924getUnspecifiedNHjbRc();
    }
}
