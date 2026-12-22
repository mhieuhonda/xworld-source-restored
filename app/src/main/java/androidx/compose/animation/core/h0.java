package androidx.compose.animation.core;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class h0 implements e0 {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f4420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f4421b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f4422c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final u0 f4423d;

    public h0() {
        this(0.0f, 0.0f, 0.0f, 7, null);
    }

    public final float getDampingRatio() {
        return this.f4420a;
    }

    @Override // androidx.compose.animation.core.e0
    public long getDurationNanos(float f10, float f11, float f12) {
        float stiffness = this.f4423d.getStiffness();
        float dampingRatio = this.f4423d.getDampingRatio();
        float f13 = f10 - f11;
        float f14 = this.f4422c;
        return t0.estimateAnimationDurationMillis(stiffness, dampingRatio, f12 / f14, f13 / f14, 1.0f) * 1000000;
    }

    @Override // androidx.compose.animation.core.e0
    public float getEndVelocity(float f10, float f11, float f12) {
        return 0.0f;
    }

    public final float getStiffness() {
        return this.f4421b;
    }

    @Override // androidx.compose.animation.core.e0
    public float getValueFromNanos(long j10, float f10, float f11, float f12) {
        this.f4423d.setFinalPosition(f11);
        return p0.m260getValueimpl(this.f4423d.m266updateValuesIJZedt4$animation_core_release(f10, f12, j10 / 1000000));
    }

    @Override // androidx.compose.animation.core.e0
    public float getVelocityFromNanos(long j10, float f10, float f11, float f12) {
        this.f4423d.setFinalPosition(f11);
        return p0.m261getVelocityimpl(this.f4423d.m266updateValuesIJZedt4$animation_core_release(f10, f12, j10 / 1000000));
    }

    @Override // androidx.compose.animation.core.e0, androidx.compose.animation.core.f
    public /* bridge */ /* synthetic */ g1 vectorize(d1 d1Var) {
        return vectorize(d1Var);
    }

    public h0(float f10, float f11, float f12) {
        this.f4420a = f10;
        this.f4421b = f11;
        this.f4422c = f12;
        u0 u0Var = new u0(1.0f);
        u0Var.setDampingRatio(f10);
        u0Var.setStiffness(f11);
        this.f4423d = u0Var;
    }

    @Override // androidx.compose.animation.core.e0, androidx.compose.animation.core.f
    @NotNull
    public /* bridge */ /* synthetic */ n1 vectorize(@NotNull d1 d1Var) {
        return d0.c(this, d1Var);
    }

    public /* synthetic */ h0(float f10, float f11, float f12, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 1.0f : f10, (i10 & 2) != 0 ? 1500.0f : f11, (i10 & 4) != 0 ? 0.01f : f12);
    }
}
