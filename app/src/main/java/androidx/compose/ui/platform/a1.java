package androidx.compose.ui.platform;

import android.content.Context;
import android.graphics.Typeface;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class a1 {

    @NotNull
    public static final a1 INSTANCE = new a1();

    @NotNull
    public final Typeface create(@NotNull Context context, int i10) {
        return context.getResources().getFont(i10);
    }
}
