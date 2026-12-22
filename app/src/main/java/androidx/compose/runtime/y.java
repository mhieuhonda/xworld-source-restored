package androidx.compose.runtime;

import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class y implements o2 {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CoroutineScope f8375a;

    public y(@NotNull CoroutineScope coroutineScope) {
        this.f8375a = coroutineScope;
    }

    @NotNull
    public final CoroutineScope getCoroutineScope() {
        return this.f8375a;
    }

    @Override // androidx.compose.runtime.o2
    public void onAbandoned() {
        CoroutineScopeKt.cancel(this.f8375a, new LeftCompositionCancellationException());
    }

    @Override // androidx.compose.runtime.o2
    public void onForgotten() {
        CoroutineScopeKt.cancel(this.f8375a, new LeftCompositionCancellationException());
    }

    @Override // androidx.compose.runtime.o2
    public void onRemembered() {
    }
}
