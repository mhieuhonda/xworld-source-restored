package androidx.compose.foundation.text;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    @NotNull
    public static final androidx.compose.ui.m textPointerHoverIcon(@NotNull androidx.compose.ui.m mVar, androidx.compose.foundation.text.selection.x xVar) {
        return xVar == null ? mVar : androidx.compose.ui.input.pointer.v.pointerHoverIcon$default(mVar, z.getTextPointerIcon(), false, 2, null);
    }
}
