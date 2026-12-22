package androidx.compose.animation.core;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface c {
    long getDurationNanos();

    Object getTargetValue();

    @NotNull
    d1 getTypeConverter();

    Object getValueFromNanos(long j10);

    @NotNull
    n getVelocityVectorFromNanos(long j10);

    boolean isFinishedFromNanos(long j10);

    boolean isInfinite();
}
