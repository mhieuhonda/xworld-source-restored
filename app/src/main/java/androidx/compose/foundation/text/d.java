package androidx.compose.foundation.text;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class d {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.text.s f6069a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ub.n f6070b;

    public d(@NotNull androidx.compose.ui.text.s sVar, @NotNull ub.n nVar) {
        this.f6069a = sVar;
        this.f6070b = nVar;
    }

    @NotNull
    public final ub.n getChildren() {
        return this.f6070b;
    }

    @NotNull
    public final androidx.compose.ui.text.s getPlaceholder() {
        return this.f6069a;
    }
}
