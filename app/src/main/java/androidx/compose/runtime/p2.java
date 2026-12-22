package androidx.compose.runtime;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class p2 {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public o2 f8125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c f8126b;

    public p2(@NotNull o2 o2Var, c cVar) {
        this.f8125a = o2Var;
        this.f8126b = cVar;
    }

    public final c getAfter() {
        return this.f8126b;
    }

    @NotNull
    public final o2 getWrapped() {
        return this.f8125a;
    }

    public final void setAfter(c cVar) {
        this.f8126b = cVar;
    }

    public final void setWrapped(@NotNull o2 o2Var) {
        this.f8125a = o2Var;
    }
}
