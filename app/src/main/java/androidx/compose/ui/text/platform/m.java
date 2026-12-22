package androidx.compose.ui.text.platform;

import androidx.compose.runtime.r3;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class m implements n {

    @NotNull
    public static final m INSTANCE = new m();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static n f10642a = new k();
    public static final int $stable = 8;

    @Override // androidx.compose.ui.text.platform.n
    @NotNull
    public r3 getFontLoaded() {
        return f10642a.getFontLoaded();
    }

    public final void setDelegateForTesting$ui_text_release(n nVar) {
        if (nVar == null) {
            nVar = new k();
        }
        f10642a = nVar;
    }
}
