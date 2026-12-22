package androidx.compose.animation.core;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class d {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f4399a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AnimationEndReason f4400b;

    public d(@NotNull h hVar, @NotNull AnimationEndReason animationEndReason) {
        this.f4399a = hVar;
        this.f4400b = animationEndReason;
    }

    @NotNull
    public final AnimationEndReason getEndReason() {
        return this.f4400b;
    }

    @NotNull
    public final h getEndState() {
        return this.f4399a;
    }

    @NotNull
    public String toString() {
        return "AnimationResult(endReason=" + this.f4400b + ", endState=" + this.f4399a + ')';
    }
}
