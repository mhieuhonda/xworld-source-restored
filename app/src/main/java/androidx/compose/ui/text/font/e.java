package androidx.compose.ui.text.font;

import androidx.compose.ui.text.font.b0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class e {
    @NotNull
    public static final b0 getAndroidBold(@NotNull b0.a aVar) {
        return aVar.getW600();
    }

    public static final int getAndroidTypefaceStyle(boolean z10, boolean z11) {
        if (z11 && z10) {
            return 3;
        }
        if (z10) {
            return 1;
        }
        return z11 ? 2 : 0;
    }

    /* JADX INFO: renamed from: getAndroidTypefaceStyle-FO1MlWM, reason: not valid java name */
    public static final int m3399getAndroidTypefaceStyleFO1MlWM(@NotNull b0 b0Var, int i10) {
        return getAndroidTypefaceStyle(b0Var.compareTo(getAndroidBold(b0.Companion)) >= 0, x.m3437equalsimpl0(i10, x.Companion.m3443getItalic_LCdwA()));
    }
}
