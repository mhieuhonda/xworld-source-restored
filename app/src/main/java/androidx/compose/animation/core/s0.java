package androidx.compose.animation.core;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class s0 implements y {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4495a;

    public s0() {
        this(0, 1, null);
    }

    public boolean equals(Object obj) {
        return (obj instanceof s0) && ((s0) obj).f4495a == this.f4495a;
    }

    public final int getDelay() {
        return this.f4495a;
    }

    public int hashCode() {
        return this.f4495a;
    }

    public s0(int i10) {
        this.f4495a = i10;
    }

    @Override // androidx.compose.animation.core.y, androidx.compose.animation.core.c0, androidx.compose.animation.core.f
    @NotNull
    public <V extends n> k1 vectorize(@NotNull d1 d1Var) {
        return new t1(this.f4495a);
    }

    public /* synthetic */ s0(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 0 : i10);
    }
}
