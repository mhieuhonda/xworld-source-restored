package androidx.compose.ui.focus;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class s {
    @NotNull
    public static final androidx.compose.ui.m focusRequester(@NotNull androidx.compose.ui.m mVar, @NotNull FocusRequester focusRequester) {
        return mVar.then(new FocusRequesterElement(focusRequester));
    }
}
