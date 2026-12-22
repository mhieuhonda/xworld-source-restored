package androidx.compose.ui.platform;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class m1 implements c5 {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.text.input.y0 f10031a;

    public m1(@NotNull androidx.compose.ui.text.input.y0 y0Var) {
        this.f10031a = y0Var;
    }

    @NotNull
    public final androidx.compose.ui.text.input.y0 getTextInputService() {
        return this.f10031a;
    }

    @Override // androidx.compose.ui.platform.c5
    public void hide() {
        this.f10031a.hideSoftwareKeyboard();
    }

    @Override // androidx.compose.ui.platform.c5
    public void show() {
        this.f10031a.showSoftwareKeyboard();
    }
}
