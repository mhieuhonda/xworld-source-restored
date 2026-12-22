package androidx.compose.animation.core;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class t1 implements k1 {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4505a;

    public t1() {
        this(0, 1, null);
    }

    @Override // androidx.compose.animation.core.k1
    public int getDelayMillis() {
        return this.f4505a;
    }

    @Override // androidx.compose.animation.core.k1
    public int getDurationMillis() {
        return 0;
    }

    @Override // androidx.compose.animation.core.k1, androidx.compose.animation.core.m1, androidx.compose.animation.core.g1
    public /* bridge */ /* synthetic */ long getDurationNanos(@NotNull n nVar, @NotNull n nVar2, @NotNull n nVar3) {
        return j1.a(this, nVar, nVar2, nVar3);
    }

    @Override // androidx.compose.animation.core.k1, androidx.compose.animation.core.m1, androidx.compose.animation.core.g1
    @NotNull
    public /* bridge */ /* synthetic */ n getEndVelocity(@NotNull n nVar, @NotNull n nVar2, @NotNull n nVar3) {
        return f1.a(this, nVar, nVar2, nVar3);
    }

    @Override // androidx.compose.animation.core.k1, androidx.compose.animation.core.m1, androidx.compose.animation.core.g1
    @NotNull
    public n getValueFromNanos(long j10, @NotNull n nVar, @NotNull n nVar2, @NotNull n nVar3) {
        return j10 < ((long) getDelayMillis()) * 1000000 ? nVar : nVar2;
    }

    @Override // androidx.compose.animation.core.k1, androidx.compose.animation.core.m1, androidx.compose.animation.core.g1
    @NotNull
    public n getVelocityFromNanos(long j10, @NotNull n nVar, @NotNull n nVar2, @NotNull n nVar3) {
        return nVar3;
    }

    @Override // androidx.compose.animation.core.k1, androidx.compose.animation.core.m1, androidx.compose.animation.core.g1
    public /* bridge */ /* synthetic */ boolean isInfinite() {
        return l1.b(this);
    }

    public t1(int i10) {
        this.f4505a = i10;
    }

    public /* synthetic */ t1(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 0 : i10);
    }
}
