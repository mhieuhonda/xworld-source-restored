package androidx.compose.foundation;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class m0 {
    @NotNull
    public static final androidx.compose.ui.m overscroll(@NotNull androidx.compose.ui.m mVar, @NotNull l0 l0Var) {
        return mVar.then(l0Var.getEffectModifier());
    }
}
