package androidx.compose.foundation.layout;

import androidx.compose.foundation.layout.e;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class y0 implements androidx.compose.animation.core.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f5329a;

    public y0(@NotNull o4.e eVar) {
        this.f5329a = eVar.getDensity() * 386.0878f * 160.0f * 0.84f;
    }

    public final double a(float f10) {
        return e.INSTANCE.deceleration(f10, WindowInsetsConnection_androidKt.f5163a * this.f5329a);
    }

    public final float flingDistance(float f10) {
        return ((float) (((double) (WindowInsetsConnection_androidKt.f5163a * this.f5329a)) * Math.exp((WindowInsetsConnection_androidKt.f5164b / WindowInsetsConnection_androidKt.f5165c) * a(f10)))) * Math.signum(f10);
    }

    @Override // androidx.compose.animation.core.f0
    public float getAbsVelocityThreshold() {
        return 0.0f;
    }

    @Override // androidx.compose.animation.core.f0
    public long getDurationNanos(float f10, float f11) {
        return (long) (Math.exp(a(f11) / WindowInsetsConnection_androidKt.f5165c) * 1.0E9d);
    }

    @Override // androidx.compose.animation.core.f0
    public float getTargetValue(float f10, float f11) {
        return f10 + flingDistance(f11);
    }

    @Override // androidx.compose.animation.core.f0
    public float getValueFromNanos(long j10, float f10, float f11) {
        long durationNanos = getDurationNanos(0.0f, f11);
        return f10 + (flingDistance(f11) * e.a.m614getDistanceCoefficientimpl(e.INSTANCE.m609flingPositionLfoxSSI(durationNanos > 0 ? j10 / durationNanos : 1.0f)));
    }

    @Override // androidx.compose.animation.core.f0
    public float getVelocityFromNanos(long j10, float f10, float f11) {
        long durationNanos = getDurationNanos(0.0f, f11);
        return ((e.a.m615getVelocityCoefficientimpl(e.INSTANCE.m609flingPositionLfoxSSI(durationNanos > 0 ? j10 / durationNanos : 1.0f)) * flingDistance(f11)) / durationNanos) * 1.0E9f;
    }
}
