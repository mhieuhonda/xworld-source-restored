package androidx.compose.animation.core;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class s1 implements m1 {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4496a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k1 f4497b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RepeatMode f4498c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f4499d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f4500e;

    public /* synthetic */ s1(int i10, k1 k1Var, RepeatMode repeatMode, long j10, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, k1Var, repeatMode, j10);
    }

    public final long a(long j10) {
        long j11 = this.f4500e;
        if (j10 + j11 <= 0) {
            return 0L;
        }
        long j12 = j10 + j11;
        long jMin = Math.min(j12 / this.f4499d, ((long) this.f4496a) - 1);
        return (this.f4498c == RepeatMode.Restart || jMin % ((long) 2) == 0) ? j12 - (jMin * this.f4499d) : ((jMin + 1) * this.f4499d) - j12;
    }

    public final n b(long j10, n nVar, n nVar2, n nVar3) {
        long j11 = this.f4500e;
        long j12 = j10 + j11;
        long j13 = this.f4499d;
        return j12 > j13 ? getVelocityFromNanos(j13 - j11, nVar, nVar2, nVar3) : nVar2;
    }

    @Override // androidx.compose.animation.core.m1, androidx.compose.animation.core.g1
    public long getDurationNanos(@NotNull n nVar, @NotNull n nVar2, @NotNull n nVar3) {
        return (((long) this.f4496a) * this.f4499d) - this.f4500e;
    }

    public final long getDurationNanos$animation_core_release() {
        return this.f4499d;
    }

    @Override // androidx.compose.animation.core.m1, androidx.compose.animation.core.g1
    @NotNull
    public /* bridge */ /* synthetic */ n getEndVelocity(@NotNull n nVar, @NotNull n nVar2, @NotNull n nVar3) {
        return f1.a(this, nVar, nVar2, nVar3);
    }

    @Override // androidx.compose.animation.core.m1, androidx.compose.animation.core.g1
    @NotNull
    public n getValueFromNanos(long j10, @NotNull n nVar, @NotNull n nVar2, @NotNull n nVar3) {
        return this.f4497b.getValueFromNanos(a(j10), nVar, nVar2, b(j10, nVar, nVar3, nVar2));
    }

    @Override // androidx.compose.animation.core.m1, androidx.compose.animation.core.g1
    @NotNull
    public n getVelocityFromNanos(long j10, @NotNull n nVar, @NotNull n nVar2, @NotNull n nVar3) {
        return this.f4497b.getVelocityFromNanos(a(j10), nVar, nVar2, b(j10, nVar, nVar3, nVar2));
    }

    @Override // androidx.compose.animation.core.m1, androidx.compose.animation.core.g1
    public /* bridge */ /* synthetic */ boolean isInfinite() {
        return l1.b(this);
    }

    public s1(int i10, k1 k1Var, RepeatMode repeatMode, long j10) {
        this.f4496a = i10;
        this.f4497b = k1Var;
        this.f4498c = repeatMode;
        if (i10 < 1) {
            throw new IllegalArgumentException("Iterations count can't be less than 1");
        }
        this.f4499d = ((long) (k1Var.getDelayMillis() + k1Var.getDurationMillis())) * 1000000;
        this.f4500e = j10 * 1000000;
    }

    public /* synthetic */ s1(int i10, k1 k1Var, RepeatMode repeatMode, long j10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, k1Var, (i11 & 4) != 0 ? RepeatMode.Restart : repeatMode, (i11 & 8) != 0 ? x0.m269constructorimpl$default(0, 0, 2, null) : j10, (DefaultConstructorMarker) null);
    }

    public /* synthetic */ s1(int i10, k1 k1Var, RepeatMode repeatMode, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, k1Var, (i11 & 4) != 0 ? RepeatMode.Restart : repeatMode);
    }

    public /* synthetic */ s1(int i10, k1 k1Var, RepeatMode repeatMode) {
        this(i10, k1Var, repeatMode, x0.m269constructorimpl$default(0, 0, 2, null), (DefaultConstructorMarker) null);
    }
}
