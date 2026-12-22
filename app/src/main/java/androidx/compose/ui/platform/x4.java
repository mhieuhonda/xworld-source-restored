package androidx.compose.ui.platform;

import android.view.RenderNode;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class x4 {

    @NotNull
    public static final x4 INSTANCE = new x4();

    public final void discardDisplayList(@NotNull RenderNode renderNode) {
        renderNode.discardDisplayList();
    }
}
