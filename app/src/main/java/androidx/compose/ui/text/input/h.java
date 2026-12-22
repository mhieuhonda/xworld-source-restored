package androidx.compose.ui.text.input;

import android.view.inputmethod.CursorAnchorInfo;
import androidx.compose.ui.graphics.l5;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class h {

    @NotNull
    public static final h INSTANCE = new h();

    @NotNull
    public static final CursorAnchorInfo.Builder setEditorBoundsInfo(@NotNull CursorAnchorInfo.Builder builder, @NotNull z3.h hVar) {
        return builder.setEditorBoundsInfo(g.a().setEditorBounds(l5.toAndroidRectF(hVar)).setHandwritingBounds(l5.toAndroidRectF(hVar)).build());
    }
}
