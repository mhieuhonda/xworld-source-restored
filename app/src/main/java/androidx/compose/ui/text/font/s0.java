package androidx.compose.ui.text.font;

import android.graphics.Typeface;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class s0 {
    public static final int $stable = 0;

    @NotNull
    public static final s0 INSTANCE = new s0();

    @NotNull
    public final Typeface create(@NotNull Typeface typeface, int i10, boolean z10) {
        return Typeface.create(typeface, i10, z10);
    }
}
