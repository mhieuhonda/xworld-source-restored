package androidx.compose.animation.core;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class u1 implements m1 {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f4522a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f4523b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ n1 f4524c;

    public u1(float f10, float f11, p pVar) {
        this.f4522a = f10;
        this.f4523b = f11;
        this.f4524c = new n1(pVar);
    }

    public final float getDampingRatio() {
        return this.f4522a;
    }

    @Override // androidx.compose.animation.core.m1, androidx.compose.animation.core.g1
    public long getDurationNanos(@NotNull n nVar, @NotNull n nVar2, @NotNull n nVar3) {
        return this.f4524c.getDurationNanos(nVar, nVar2, nVar3);
    }

    @Override // androidx.compose.animation.core.m1, androidx.compose.animation.core.g1
    @NotNull
    public n getEndVelocity(@NotNull n nVar, @NotNull n nVar2, @NotNull n nVar3) {
        return this.f4524c.getEndVelocity(nVar, nVar2, nVar3);
    }

    public final float getStiffness() {
        return this.f4523b;
    }

    @Override // androidx.compose.animation.core.m1, androidx.compose.animation.core.g1
    @NotNull
    public n getValueFromNanos(long j10, @NotNull n nVar, @NotNull n nVar2, @NotNull n nVar3) {
        return this.f4524c.getValueFromNanos(j10, nVar, nVar2, nVar3);
    }

    @Override // androidx.compose.animation.core.m1, androidx.compose.animation.core.g1
    @NotNull
    public n getVelocityFromNanos(long j10, @NotNull n nVar, @NotNull n nVar2, @NotNull n nVar3) {
        return this.f4524c.getVelocityFromNanos(j10, nVar, nVar2, nVar3);
    }

    @Override // androidx.compose.animation.core.m1, androidx.compose.animation.core.g1
    public boolean isInfinite() {
        return this.f4524c.isInfinite();
    }

    public /* synthetic */ u1(float f10, float f11, n nVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 1.0f : f10, (i10 & 2) != 0 ? 1500.0f : f11, (i10 & 4) != 0 ? null : nVar);
    }

    public u1(float f10, float f11, n nVar) {
        this(f10, f11, h1.a(nVar, f10, f11));
    }
}
