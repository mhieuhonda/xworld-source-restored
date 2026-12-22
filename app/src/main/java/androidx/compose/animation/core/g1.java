package androidx.compose.animation.core;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface g1 {
    long getDurationNanos(@NotNull n nVar, @NotNull n nVar2, @NotNull n nVar3);

    @NotNull
    n getEndVelocity(@NotNull n nVar, @NotNull n nVar2, @NotNull n nVar3);

    @NotNull
    n getValueFromNanos(long j10, @NotNull n nVar, @NotNull n nVar2, @NotNull n nVar3);

    @NotNull
    n getVelocityFromNanos(long j10, @NotNull n nVar, @NotNull n nVar2, @NotNull n nVar3);

    boolean isInfinite();
}
