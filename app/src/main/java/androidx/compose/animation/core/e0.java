package androidx.compose.animation.core;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface e0 extends f {
    long getDurationNanos(float f10, float f11, float f12);

    float getEndVelocity(float f10, float f11, float f12);

    float getValueFromNanos(long j10, float f10, float f11, float f12);

    float getVelocityFromNanos(long j10, float f10, float f11, float f12);

    @Override // androidx.compose.animation.core.f
    /* bridge */ /* synthetic */ g1 vectorize(d1 d1Var);

    @Override // androidx.compose.animation.core.f
    @NotNull
    <V extends n> n1 vectorize(@NotNull d1 d1Var);
}
