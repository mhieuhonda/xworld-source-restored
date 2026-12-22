package androidx.compose.ui.platform;

import android.graphics.RenderNode;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class u4 {

    @NotNull
    public static final u4 INSTANCE = new u4();

    public final void setRenderEffect(@NotNull RenderNode renderNode, androidx.compose.ui.graphics.n5 n5Var) {
        renderNode.setRenderEffect(n5Var != null ? n5Var.asAndroidRenderEffect() : null);
    }
}
