package yb;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public class m {
    public static final void checkStepIsPositive(boolean z10, @NotNull Number step) {
        Intrinsics.checkNotNullParameter(step, "step");
        if (z10) {
            return;
        }
        throw new IllegalArgumentException("Step must be positive, was: " + step + he.e.EXTENSION_SEPARATOR);
    }

    @NotNull
    public static final <T extends Comparable<? super T>> e rangeTo(@NotNull T t10, @NotNull T that) {
        Intrinsics.checkNotNullParameter(t10, "<this>");
        Intrinsics.checkNotNullParameter(that, "that");
        return new g(t10, that);
    }

    @NotNull
    public static final <T extends Comparable<? super T>> l rangeUntil(@NotNull T t10, @NotNull T that) {
        Intrinsics.checkNotNullParameter(t10, "<this>");
        Intrinsics.checkNotNullParameter(that, "that");
        return new f(t10, that);
    }

    @NotNull
    public static final d rangeTo(double d10, double d11) {
        return new b(d10, d11);
    }

    @NotNull
    public static final l rangeUntil(double d10, double d11) {
        return new j(d10, d11);
    }

    @NotNull
    public static d rangeTo(float f10, float f11) {
        return new c(f10, f11);
    }

    @NotNull
    public static final l rangeUntil(float f10, float f11) {
        return new k(f10, f11);
    }
}
