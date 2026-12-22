package androidx.compose.ui.layout;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class c0 {
    @NotNull
    public static final androidx.compose.ui.m layout(@NotNull androidx.compose.ui.m mVar, @NotNull ub.n nVar) {
        return mVar.then(new LayoutElement(nVar));
    }
}
