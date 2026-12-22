package androidx.compose.ui.text.platform;

import android.text.TextPaint;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class i {
    public static final void setAlpha(@NotNull TextPaint textPaint, float f10) {
        if (Float.isNaN(f10)) {
            return;
        }
        textPaint.setAlpha(vb.d.roundToInt(kotlin.ranges.f.coerceIn(f10, 0.0f, 1.0f) * 255));
    }
}
