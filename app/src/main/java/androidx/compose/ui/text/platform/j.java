package androidx.compose.ui.text.platform;

import android.graphics.Typeface;
import android.text.style.TypefaceSpan;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class j {

    @NotNull
    public static final j INSTANCE = new j();

    @NotNull
    public final TypefaceSpan createTypefaceSpan(@NotNull Typeface typeface) {
        return new TypefaceSpan(typeface);
    }
}
