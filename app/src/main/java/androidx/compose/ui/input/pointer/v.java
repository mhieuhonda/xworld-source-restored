package androidx.compose.ui.input.pointer;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class v {
    @NotNull
    public static final androidx.compose.ui.m pointerHoverIcon(@NotNull androidx.compose.ui.m mVar, @NotNull u uVar, boolean z10) {
        return mVar.then(new PointerHoverIconModifierElement(uVar, z10));
    }

    public static /* synthetic */ androidx.compose.ui.m pointerHoverIcon$default(androidx.compose.ui.m mVar, u uVar, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return pointerHoverIcon(mVar, uVar, z10);
    }
}
