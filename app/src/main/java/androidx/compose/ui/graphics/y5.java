package androidx.compose.ui.graphics;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class y5 {
    @NotNull
    public static final x5 lerp(@NotNull x5 x5Var, @NotNull x5 x5Var2, float f10) {
        return new x5(d2.m2422lerpjxsXWHM(x5Var.m2810getColor0d7_KjU(), x5Var2.m2810getColor0d7_KjU(), f10), z3.g.m6870lerpWko1d7g(x5Var.m2811getOffsetF1C5BW0(), x5Var2.m2811getOffsetF1C5BW0(), f10), q4.b.lerp(x5Var.getBlurRadius(), x5Var2.getBlurRadius(), f10), null);
    }
}
