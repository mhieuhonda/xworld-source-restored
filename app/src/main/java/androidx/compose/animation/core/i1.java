package androidx.compose.animation.core;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface i1 {
    float getAbsVelocityThreshold();

    long getDurationNanos(@NotNull n nVar, @NotNull n nVar2);

    @NotNull
    n getTargetValue(@NotNull n nVar, @NotNull n nVar2);

    @NotNull
    n getValueFromNanos(long j10, @NotNull n nVar, @NotNull n nVar2);

    @NotNull
    n getVelocityFromNanos(long j10, @NotNull n nVar, @NotNull n nVar2);
}
