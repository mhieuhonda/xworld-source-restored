package androidx.compose.runtime;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f7941a;

    public c(int i10) {
        this.f7941a = i10;
    }

    public final int getLocation$runtime_release() {
        return this.f7941a;
    }

    public final boolean getValid() {
        return this.f7941a != Integer.MIN_VALUE;
    }

    public final void setLocation$runtime_release(int i10) {
        this.f7941a = i10;
    }

    public final int toIndexFor(@NotNull w2 w2Var) {
        return w2Var.anchorIndex(this);
    }

    @NotNull
    public String toString() {
        return super.toString() + "{ location = " + this.f7941a + " }";
    }

    public final int toIndexFor(@NotNull z2 z2Var) {
        return z2Var.anchorIndex(this);
    }
}
