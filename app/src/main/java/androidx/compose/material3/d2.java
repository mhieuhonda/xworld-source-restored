package androidx.compose.material3;

import androidx.compose.ui.window.SecureFlagPolicy;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class d2 {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SecureFlagPolicy f7399a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f7400b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f7401c;

    public d2(@NotNull SecureFlagPolicy secureFlagPolicy, boolean z10, boolean z11) {
        this.f7399a = secureFlagPolicy;
        this.f7400b = z10;
        this.f7401c = z11;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d2)) {
            return false;
        }
        d2 d2Var = (d2) obj;
        return this.f7399a == d2Var.f7399a && this.f7400b == d2Var.f7400b && this.f7401c == d2Var.f7401c;
    }

    @NotNull
    public final SecureFlagPolicy getSecurePolicy() {
        return this.f7399a;
    }

    public final boolean getShouldDismissOnBackPress() {
        return this.f7401c;
    }

    public int hashCode() {
        return (((this.f7399a.hashCode() * 31) + androidx.compose.animation.f.a(this.f7400b)) * 31) + androidx.compose.animation.f.a(this.f7401c);
    }

    public final boolean isFocusable() {
        return this.f7400b;
    }
}
