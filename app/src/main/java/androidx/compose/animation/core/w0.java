package androidx.compose.animation.core;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class w0 implements c0 {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f4531a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f4532b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f4533c;

    public w0() {
        this(0.0f, 0.0f, null, 7, null);
    }

    public boolean equals(Object obj) {
        if (obj instanceof w0) {
            w0 w0Var = (w0) obj;
            if (w0Var.f4531a == this.f4531a && w0Var.f4532b == this.f4532b && Intrinsics.areEqual(w0Var.f4533c, this.f4533c)) {
                return true;
            }
        }
        return false;
    }

    public final float getDampingRatio() {
        return this.f4531a;
    }

    public final float getStiffness() {
        return this.f4532b;
    }

    public final Object getVisibilityThreshold() {
        return this.f4533c;
    }

    public int hashCode() {
        Object obj = this.f4533c;
        return ((((obj != null ? obj.hashCode() : 0) * 31) + Float.floatToIntBits(this.f4531a)) * 31) + Float.floatToIntBits(this.f4532b);
    }

    public w0(float f10, float f11, Object obj) {
        this.f4531a = f10;
        this.f4532b = f11;
        this.f4533c = obj;
    }

    @Override // androidx.compose.animation.core.c0, androidx.compose.animation.core.f
    @NotNull
    public <V extends n> u1 vectorize(@NotNull d1 d1Var) {
        return new u1(this.f4531a, this.f4532b, g.a(d1Var, this.f4533c));
    }

    public /* synthetic */ w0(float f10, float f11, Object obj, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 1.0f : f10, (i10 & 2) != 0 ? 1500.0f : f11, (i10 & 4) != 0 ? null : obj);
    }
}
