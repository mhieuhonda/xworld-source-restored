package androidx.compose.animation;

import androidx.compose.animation.core.f0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class c0 implements f0 {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f4282a;

    public c0(@NotNull o4.e eVar) {
        this.f4282a = new q(d0.getPlatformFlingScrollFriction(), eVar);
    }

    private final float a(float f10) {
        return this.f4282a.flingDistance(f10) * Math.signum(f10);
    }

    @Override // androidx.compose.animation.core.f0
    public float getAbsVelocityThreshold() {
        return 0.0f;
    }

    @Override // androidx.compose.animation.core.f0
    public long getDurationNanos(float f10, float f11) {
        return this.f4282a.flingDuration(f11) * 1000000;
    }

    @Override // androidx.compose.animation.core.f0
    public float getTargetValue(float f10, float f11) {
        return f10 + a(f11);
    }

    @Override // androidx.compose.animation.core.f0
    public float getValueFromNanos(long j10, float f10, float f11) {
        return f10 + this.f4282a.flingInfo(f11).position(j10 / 1000000);
    }

    @Override // androidx.compose.animation.core.f0
    public float getVelocityFromNanos(long j10, float f10, float f11) {
        return this.f4282a.flingInfo(f11).velocity(j10 / 1000000);
    }
}
