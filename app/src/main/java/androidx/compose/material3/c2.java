package androidx.compose.material3;

import androidx.compose.ui.window.SecureFlagPolicy;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class c2 {
    public static final int $stable = 0;

    @NotNull
    public static final c2 INSTANCE = new c2();

    public static /* synthetic */ d2 properties$default(c2 c2Var, SecureFlagPolicy secureFlagPolicy, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            secureFlagPolicy = SecureFlagPolicy.Inherit;
        }
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        if ((i10 & 4) != 0) {
            z11 = true;
        }
        return c2Var.properties(secureFlagPolicy, z10, z11);
    }

    @NotNull
    public final d2 properties(@NotNull SecureFlagPolicy secureFlagPolicy, boolean z10, boolean z11) {
        return new d2(secureFlagPolicy, z10, z11);
    }
}
