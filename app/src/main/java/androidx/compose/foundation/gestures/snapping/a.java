package androidx.compose.foundation.gestures.snapping;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f5001a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.compose.animation.core.h f5002b;

    public a(Object obj, @NotNull androidx.compose.animation.core.h hVar) {
        this.f5001a = obj;
        this.f5002b = hVar;
    }

    public final Object component1() {
        return this.f5001a;
    }

    @NotNull
    public final androidx.compose.animation.core.h component2() {
        return this.f5002b;
    }

    @NotNull
    public final androidx.compose.animation.core.h getCurrentAnimationState() {
        return this.f5002b;
    }

    public final Object getRemainingOffset() {
        return this.f5001a;
    }
}
