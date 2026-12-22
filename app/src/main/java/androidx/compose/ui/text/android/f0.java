package androidx.compose.ui.text.android;

import android.text.StaticLayout;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public interface f0 {
    @NotNull
    StaticLayout create(@NotNull g0 g0Var);

    boolean isFallbackLineSpacingEnabled(@NotNull StaticLayout staticLayout, boolean z10);
}
