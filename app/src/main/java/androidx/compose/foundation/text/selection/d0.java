package androidx.compose.foundation.text.selection;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class d0 {
    public static final float getHorizontalPosition(@NotNull androidx.compose.ui.text.b0 b0Var, int i10, boolean z10, boolean z11) {
        return b0Var.getHorizontalPosition(i10, b0Var.getBidiRunDirection(((!z10 || z11) && (z10 || !z11)) ? Math.max(i10 + (-1), 0) : i10) == b0Var.getParagraphDirection(i10));
    }

    public static final long getSelectionHandleCoordinates(@NotNull androidx.compose.ui.text.b0 b0Var, int i10, boolean z10, boolean z11) {
        int lineForOffset = b0Var.getLineForOffset(i10);
        return lineForOffset >= b0Var.getLineCount() ? z3.f.Companion.m6862getUnspecifiedF1C5BW0() : z3.g.Offset(getHorizontalPosition(b0Var, i10, z10, z11), b0Var.getLineBottom(lineForOffset));
    }
}
