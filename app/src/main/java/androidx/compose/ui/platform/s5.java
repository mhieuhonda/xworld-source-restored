package androidx.compose.ui.platform;

import android.view.View;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class s5 {

    @NotNull
    public static final s5 INSTANCE = new s5();

    public final void setRenderEffect(@NotNull View view, androidx.compose.ui.graphics.n5 n5Var) {
        view.setRenderEffect(n5Var != null ? n5Var.asAndroidRenderEffect() : null);
    }
}
