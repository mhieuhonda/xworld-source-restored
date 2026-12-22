package androidx.compose.ui.draw;

import androidx.compose.ui.graphics.k4;
import androidx.compose.ui.graphics.z5;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {
    @NotNull
    public static final androidx.compose.ui.m clip(@NotNull androidx.compose.ui.m mVar, @NotNull z5 z5Var) {
        return k4.m2642graphicsLayerAp8cVGQ$default(mVar, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, z5Var, true, null, 0L, 0L, 0, 124927, null);
    }

    @NotNull
    public static final androidx.compose.ui.m clipToBounds(@NotNull androidx.compose.ui.m mVar) {
        return k4.m2642graphicsLayerAp8cVGQ$default(mVar, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, true, null, 0L, 0L, 0, 126975, null);
    }
}
