package androidx.compose.animation.core;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface k1 extends m1 {
    int getDelayMillis();

    int getDurationMillis();

    @Override // androidx.compose.animation.core.m1, androidx.compose.animation.core.g1
    long getDurationNanos(@NotNull n nVar, @NotNull n nVar2, @NotNull n nVar3);

    @Override // androidx.compose.animation.core.m1, androidx.compose.animation.core.g1
    @NotNull
    /* bridge */ /* synthetic */ n getEndVelocity(@NotNull n nVar, @NotNull n nVar2, @NotNull n nVar3);

    @Override // androidx.compose.animation.core.m1, androidx.compose.animation.core.g1
    @NotNull
    /* synthetic */ n getValueFromNanos(long j10, @NotNull n nVar, @NotNull n nVar2, @NotNull n nVar3);

    @Override // androidx.compose.animation.core.m1, androidx.compose.animation.core.g1
    @NotNull
    /* synthetic */ n getVelocityFromNanos(long j10, @NotNull n nVar, @NotNull n nVar2, @NotNull n nVar3);

    @Override // androidx.compose.animation.core.m1, androidx.compose.animation.core.g1
    /* bridge */ /* synthetic */ boolean isInfinite();
}
