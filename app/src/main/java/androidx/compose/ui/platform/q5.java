package androidx.compose.ui.platform;

import android.view.View;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class q5 {

    @NotNull
    public static final q5 INSTANCE = new q5();

    public final void setOutlineAmbientShadowColor(@NotNull View view, int i10) {
        view.setOutlineAmbientShadowColor(i10);
    }

    public final void setOutlineSpotShadowColor(@NotNull View view, int i10) {
        view.setOutlineSpotShadowColor(i10);
    }
}
