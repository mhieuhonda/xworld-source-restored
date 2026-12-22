package androidx.compose.ui.platform;

import android.view.View;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class l0 {

    @NotNull
    public static final l0 INSTANCE = new l0();

    public final void disallowForceDark(@NotNull View view) {
        view.setForceDarkAllowed(false);
    }
}
