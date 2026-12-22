package androidx.compose.foundation;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class b0 {
    @NotNull
    public static final androidx.compose.ui.m hoverable(@NotNull androidx.compose.ui.m mVar, @NotNull androidx.compose.foundation.interaction.i iVar, boolean z10) {
        return mVar.then(z10 ? new HoverableElement(iVar) : androidx.compose.ui.m.Companion);
    }

    public static /* synthetic */ androidx.compose.ui.m hoverable$default(androidx.compose.ui.m mVar, androidx.compose.foundation.interaction.i iVar, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return hoverable(mVar, iVar, z10);
    }
}
