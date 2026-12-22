package androidx.compose.ui.text.font;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c0 {
    @NotNull
    public static final b0 lerp(@NotNull b0 b0Var, @NotNull b0 b0Var2, float f10) {
        return new b0(kotlin.ranges.f.coerceIn(q4.b.lerp(b0Var.getWeight(), b0Var2.getWeight(), f10), 1, 1000));
    }
}
