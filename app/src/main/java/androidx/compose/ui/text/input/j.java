package androidx.compose.ui.text.input;

import android.view.inputmethod.CursorAnchorInfo;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class j {

    @NotNull
    public static final j INSTANCE = new j();

    @NotNull
    public static final CursorAnchorInfo.Builder addVisibleLineBounds(@NotNull CursorAnchorInfo.Builder builder, @NotNull androidx.compose.ui.text.b0 b0Var, @NotNull z3.h hVar) {
        int lineForVerticalPosition;
        int lineForVerticalPosition2;
        if (!hVar.isEmpty() && (lineForVerticalPosition = b0Var.getLineForVerticalPosition(hVar.getTop())) <= (lineForVerticalPosition2 = b0Var.getLineForVerticalPosition(hVar.getBottom()))) {
            while (true) {
                builder.addVisibleLineBounds(b0Var.getLineLeft(lineForVerticalPosition), b0Var.getLineTop(lineForVerticalPosition), b0Var.getLineRight(lineForVerticalPosition), b0Var.getLineBottom(lineForVerticalPosition));
                if (lineForVerticalPosition == lineForVerticalPosition2) {
                    break;
                }
                lineForVerticalPosition++;
            }
        }
        return builder;
    }
}
