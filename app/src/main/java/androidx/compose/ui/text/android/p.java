package androidx.compose.ui.text.android;

import android.graphics.Paint;
import android.graphics.Rect;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class p {

    @NotNull
    public static final p INSTANCE = new p();

    public static final void getTextBounds(@NotNull Paint paint, @NotNull CharSequence charSequence, int i10, int i11, @NotNull Rect rect) {
        paint.getTextBounds(charSequence, i10, i11, rect);
    }
}
