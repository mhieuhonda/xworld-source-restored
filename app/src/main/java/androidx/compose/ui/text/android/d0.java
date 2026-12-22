package androidx.compose.ui.text.android;

import android.text.StaticLayout;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class d0 {

    @NotNull
    public static final d0 INSTANCE = new d0();

    public static final boolean isFallbackLineSpacingEnabled(@NotNull StaticLayout staticLayout) {
        return staticLayout.isFallbackLineSpacingEnabled();
    }

    public static final void setLineBreakConfig(@NotNull StaticLayout.Builder builder, int i10, int i11) {
        builder.setLineBreakConfig(c0.a().setLineBreakStyle(i10).setLineBreakWordStyle(i11).build());
    }
}
