package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.animation.core.c0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class m implements l {
    public static final int $stable = 0;

    @NotNull
    public static final m INSTANCE = new m();

    @Override // androidx.compose.foundation.lazy.staggeredgrid.l
    @NotNull
    public androidx.compose.ui.m animateItemPlacement(@NotNull androidx.compose.ui.m mVar, @NotNull c0 c0Var) {
        return mVar.then(new AnimateItemElement(c0Var));
    }
}
