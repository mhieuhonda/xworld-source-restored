package androidx.compose.animation.core;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.LongCompanionObject;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class p1 implements g1 {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k1 f4469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RepeatMode f4470b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f4471c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f4472d;

    public /* synthetic */ p1(k1 k1Var, RepeatMode repeatMode, long j10, DefaultConstructorMarker defaultConstructorMarker) {
        this(k1Var, repeatMode, j10);
    }

    private final long a(long j10) {
        long j11 = this.f4472d;
        if (j10 + j11 <= 0) {
            return 0L;
        }
        long j12 = j10 + j11;
        long j13 = this.f4471c;
        long j14 = j12 / j13;
        if (this.f4470b != RepeatMode.Restart && j14 % ((long) 2) != 0) {
            return ((j14 + 1) * j13) - j12;
        }
        Long.signum(j14);
        return j12 - (j14 * j13);
    }

    private final n b(long j10, n nVar, n nVar2, n nVar3) {
        long j11 = this.f4472d;
        long j12 = j10 + j11;
        long j13 = this.f4471c;
        return j12 > j13 ? this.f4469a.getVelocityFromNanos(j13 - j11, nVar, nVar3, nVar2) : nVar2;
    }

    @Override // androidx.compose.animation.core.g1
    public long getDurationNanos(@NotNull n nVar, @NotNull n nVar2, @NotNull n nVar3) {
        return LongCompanionObject.MAX_VALUE;
    }

    public final long getDurationNanos$animation_core_release() {
        return this.f4471c;
    }

    @Override // androidx.compose.animation.core.g1
    @NotNull
    public /* bridge */ /* synthetic */ n getEndVelocity(@NotNull n nVar, @NotNull n nVar2, @NotNull n nVar3) {
        return f1.a(this, nVar, nVar2, nVar3);
    }

    @Override // androidx.compose.animation.core.g1
    @NotNull
    public n getValueFromNanos(long j10, @NotNull n nVar, @NotNull n nVar2, @NotNull n nVar3) {
        return this.f4469a.getValueFromNanos(a(j10), nVar, nVar2, b(j10, nVar, nVar3, nVar2));
    }

    @Override // androidx.compose.animation.core.g1
    @NotNull
    public n getVelocityFromNanos(long j10, @NotNull n nVar, @NotNull n nVar2, @NotNull n nVar3) {
        return this.f4469a.getVelocityFromNanos(a(j10), nVar, nVar2, b(j10, nVar, nVar3, nVar2));
    }

    @Override // androidx.compose.animation.core.g1
    public boolean isInfinite() {
        return true;
    }

    public p1(k1 k1Var, RepeatMode repeatMode, long j10) {
        this.f4469a = k1Var;
        this.f4470b = repeatMode;
        this.f4471c = ((long) (k1Var.getDelayMillis() + k1Var.getDurationMillis())) * 1000000;
        this.f4472d = j10 * 1000000;
    }

    public /* synthetic */ p1(k1 k1Var, RepeatMode repeatMode, long j10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(k1Var, (i10 & 2) != 0 ? RepeatMode.Restart : repeatMode, (i10 & 4) != 0 ? x0.m269constructorimpl$default(0, 0, 2, null) : j10, (DefaultConstructorMarker) null);
    }

    public /* synthetic */ p1(k1 k1Var, RepeatMode repeatMode, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(k1Var, (i10 & 2) != 0 ? RepeatMode.Restart : repeatMode);
    }

    public /* synthetic */ p1(k1 k1Var, RepeatMode repeatMode) {
        this(k1Var, repeatMode, x0.m269constructorimpl$default(0, 0, 2, null), (DefaultConstructorMarker) null);
    }
}
