package androidx.compose.runtime;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RecomposeScopeImpl f8369a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8370b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f8371c;

    public x0(@NotNull RecomposeScopeImpl recomposeScopeImpl, int i10, Object obj) {
        this.f8369a = recomposeScopeImpl;
        this.f8370b = i10;
        this.f8371c = obj;
    }

    public final Object getInstances() {
        return this.f8371c;
    }

    public final int getLocation() {
        return this.f8370b;
    }

    @NotNull
    public final RecomposeScopeImpl getScope() {
        return this.f8369a;
    }

    public final boolean isInvalid() {
        return this.f8369a.isInvalidFor(this.f8371c);
    }

    public final void setInstances(Object obj) {
        this.f8371c = obj;
    }
}
