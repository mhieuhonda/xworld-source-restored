package androidx.compose.animation.core;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class g0 implements f0 {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f4412a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f4413b;

    /* JADX WARN: Illegal instructions before constructor call */
    public g0() {
        float f10 = 0.0f;
        this(f10, f10, 3, null);
    }

    @Override // androidx.compose.animation.core.f0
    public float getAbsVelocityThreshold() {
        return this.f4412a;
    }

    @Override // androidx.compose.animation.core.f0
    public long getDurationNanos(float f10, float f11) {
        return ((long) ((((float) Math.log(getAbsVelocityThreshold() / Math.abs(f11))) * 1000.0f) / this.f4413b)) * 1000000;
    }

    @Override // androidx.compose.animation.core.f0
    public float getTargetValue(float f10, float f11) {
        if (Math.abs(f11) <= getAbsVelocityThreshold()) {
            return f10;
        }
        double dLog = Math.log(Math.abs(getAbsVelocityThreshold() / f11));
        float f12 = this.f4413b;
        return (f10 - (f11 / f12)) + ((f11 / f12) * ((float) Math.exp((((double) f12) * ((dLog / ((double) f12)) * ((double) 1000))) / ((double) 1000.0f))));
    }

    @Override // androidx.compose.animation.core.f0
    public float getValueFromNanos(long j10, float f10, float f11) {
        float f12 = this.f4413b;
        return (f10 - (f11 / f12)) + ((f11 / f12) * ((float) Math.exp((f12 * (j10 / 1000000)) / 1000.0f)));
    }

    @Override // androidx.compose.animation.core.f0
    public float getVelocityFromNanos(long j10, float f10, float f11) {
        return f11 * ((float) Math.exp(((j10 / 1000000) / 1000.0f) * this.f4413b));
    }

    public g0(float f10, float f11) {
        this.f4412a = Math.max(1.0E-7f, Math.abs(f11));
        this.f4413b = Math.max(1.0E-4f, f10) * (-4.2f);
    }

    public /* synthetic */ g0(float f10, float f11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 1.0f : f10, (i10 & 2) != 0 ? 0.1f : f11);
    }
}
