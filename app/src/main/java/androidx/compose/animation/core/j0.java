package androidx.compose.animation.core;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class j0 implements f {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y f4431a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RepeatMode f4432b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f4433c;

    public /* synthetic */ j0(y yVar, RepeatMode repeatMode, long j10, DefaultConstructorMarker defaultConstructorMarker) {
        this(yVar, repeatMode, j10);
    }

    public boolean equals(Object obj) {
        if (obj instanceof j0) {
            j0 j0Var = (j0) obj;
            if (Intrinsics.areEqual(j0Var.f4431a, this.f4431a) && j0Var.f4432b == this.f4432b && x0.m271equalsimpl0(j0Var.f4433c, this.f4433c)) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    public final y getAnimation() {
        return this.f4431a;
    }

    /* JADX INFO: renamed from: getInitialStartOffset-Rmkjzm4, reason: not valid java name */
    public final long m253getInitialStartOffsetRmkjzm4() {
        return this.f4433c;
    }

    @NotNull
    public final RepeatMode getRepeatMode() {
        return this.f4432b;
    }

    public int hashCode() {
        return (((this.f4431a.hashCode() * 31) + this.f4432b.hashCode()) * 31) + x0.m274hashCodeimpl(this.f4433c);
    }

    @Override // androidx.compose.animation.core.f
    @NotNull
    public <V extends n> g1 vectorize(@NotNull d1 d1Var) {
        return new p1(this.f4431a.vectorize(d1Var), this.f4432b, this.f4433c, (DefaultConstructorMarker) null);
    }

    public j0(y yVar, RepeatMode repeatMode, long j10) {
        this.f4431a = yVar;
        this.f4432b = repeatMode;
        this.f4433c = j10;
    }

    public /* synthetic */ j0(y yVar, RepeatMode repeatMode, long j10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(yVar, (i10 & 2) != 0 ? RepeatMode.Restart : repeatMode, (i10 & 4) != 0 ? x0.m269constructorimpl$default(0, 0, 2, null) : j10, (DefaultConstructorMarker) null);
    }

    public /* synthetic */ j0(y yVar, RepeatMode repeatMode, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(yVar, (i10 & 2) != 0 ? RepeatMode.Restart : repeatMode);
    }

    public /* synthetic */ j0(y yVar, RepeatMode repeatMode) {
        this(yVar, repeatMode, x0.m269constructorimpl$default(0, 0, 2, null), (DefaultConstructorMarker) null);
    }
}
