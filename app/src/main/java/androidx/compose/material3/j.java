package androidx.compose.material3;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f7507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.compose.animation.core.h f7508b;

    public j(Object obj, @NotNull androidx.compose.animation.core.h hVar) {
        this.f7507a = obj;
        this.f7508b = hVar;
    }

    public final Object component1() {
        return this.f7507a;
    }

    @NotNull
    public final androidx.compose.animation.core.h component2() {
        return this.f7508b;
    }

    @NotNull
    public final androidx.compose.animation.core.h getCurrentAnimationState() {
        return this.f7508b;
    }

    public final Object getRemainingOffset() {
        return this.f7507a;
    }
}
