package androidx.compose.animation.core;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class h1 {

    public static final class a implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List f4424a;

        public a(n nVar, float f10, float f11) {
            IntRange intRangeUntil = kotlin.ranges.f.until(0, nVar.getSize$animation_core_release());
            ArrayList arrayList = new ArrayList(kotlin.collections.g0.collectionSizeOrDefault(intRangeUntil, 10));
            Iterator<Integer> it = intRangeUntil.iterator();
            while (it.hasNext()) {
                arrayList.add(new h0(f10, f11, nVar.get$animation_core_release(((kotlin.collections.w0) it).nextInt())));
            }
            this.f4424a = arrayList;
        }

        @Override // androidx.compose.animation.core.p
        @NotNull
        public h0 get(int i10) {
            return (h0) this.f4424a.get(i10);
        }
    }

    public static final class b implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final h0 f4425a;

        public b(float f10, float f11) {
            this.f4425a = new h0(f10, f11, 0.0f, 4, null);
        }

        @Override // androidx.compose.animation.core.p
        @NotNull
        public h0 get(int i10) {
            return this.f4425a;
        }
    }

    public static final p a(n nVar, float f10, float f11) {
        return nVar != null ? new a(nVar, f10, f11) : new b(f10, f11);
    }

    public static final long clampPlayTime(@NotNull k1 k1Var, long j10) {
        return kotlin.ranges.f.coerceIn(j10 - ((long) k1Var.getDelayMillis()), 0L, k1Var.getDurationMillis());
    }

    public static final <V extends n> long getDurationMillis(@NotNull g1 g1Var, @NotNull V v10, @NotNull V v11, @NotNull V v12) {
        return g1Var.getDurationNanos(v10, v11, v12) / 1000000;
    }

    @NotNull
    public static final <V extends n> V getValueFromMillis(@NotNull g1 g1Var, long j10, @NotNull V v10, @NotNull V v11, @NotNull V v12) {
        return (V) g1Var.getValueFromNanos(j10 * 1000000, v10, v11, v12);
    }
}
