package androidx.compose.ui.focus;

import androidx.compose.ui.m;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class u extends m.c implements t {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public FocusRequester f8541n;

    public u(@NotNull FocusRequester focusRequester) {
        this.f8541n = focusRequester;
    }

    @NotNull
    public final FocusRequester getFocusRequester() {
        return this.f8541n;
    }

    @Override // androidx.compose.ui.m.c
    public void onAttach() {
        super.onAttach();
        this.f8541n.getFocusRequesterNodes$ui_release().add(this);
    }

    @Override // androidx.compose.ui.m.c
    public void onDetach() {
        this.f8541n.getFocusRequesterNodes$ui_release().remove(this);
        super.onDetach();
    }

    public final void setFocusRequester(@NotNull FocusRequester focusRequester) {
        this.f8541n = focusRequester;
    }
}
