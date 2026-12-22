package androidx.compose.animation.core;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class r0 implements c0 {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4482a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final y f4483b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RepeatMode f4484c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f4485d;

    public /* synthetic */ r0(int i10, y yVar, RepeatMode repeatMode, long j10, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, yVar, repeatMode, j10);
    }

    public boolean equals(Object obj) {
        if (obj instanceof r0) {
            r0 r0Var = (r0) obj;
            if (r0Var.f4482a == this.f4482a && Intrinsics.areEqual(r0Var.f4483b, this.f4483b) && r0Var.f4484c == this.f4484c && x0.m271equalsimpl0(r0Var.f4485d, this.f4485d)) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    public final y getAnimation() {
        return this.f4483b;
    }

    /* JADX INFO: renamed from: getInitialStartOffset-Rmkjzm4, reason: not valid java name */
    public final long m265getInitialStartOffsetRmkjzm4() {
        return this.f4485d;
    }

    public final int getIterations() {
        return this.f4482a;
    }

    @NotNull
    public final RepeatMode getRepeatMode() {
        return this.f4484c;
    }

    public int hashCode() {
        return (((((this.f4482a * 31) + this.f4483b.hashCode()) * 31) + this.f4484c.hashCode()) * 31) + x0.m274hashCodeimpl(this.f4485d);
    }

    public r0(int i10, y yVar, RepeatMode repeatMode, long j10) {
        this.f4482a = i10;
        this.f4483b = yVar;
        this.f4484c = repeatMode;
        this.f4485d = j10;
    }

    @Override // androidx.compose.animation.core.c0, androidx.compose.animation.core.f
    @NotNull
    public <V extends n> m1 vectorize(@NotNull d1 d1Var) {
        return new s1(this.f4482a, this.f4483b.vectorize(d1Var), this.f4484c, this.f4485d, (DefaultConstructorMarker) null);
    }

    public /* synthetic */ r0(int i10, y yVar, RepeatMode repeatMode, long j10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, yVar, (i11 & 4) != 0 ? RepeatMode.Restart : repeatMode, (i11 & 8) != 0 ? x0.m269constructorimpl$default(0, 0, 2, null) : j10, (DefaultConstructorMarker) null);
    }

    public /* synthetic */ r0(int i10, y yVar, RepeatMode repeatMode, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, yVar, (i11 & 4) != 0 ? RepeatMode.Restart : repeatMode);
    }

    public /* synthetic */ r0(int i10, y yVar, RepeatMode repeatMode) {
        this(i10, yVar, repeatMode, x0.m269constructorimpl$default(0, 0, 2, null), (DefaultConstructorMarker) null);
    }
}
