package androidx.compose.animation.core;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class j extends n {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f4429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4430b;

    public j(float f10) {
        super(null);
        this.f4429a = f10;
        this.f4430b = 1;
    }

    public boolean equals(Object obj) {
        return (obj instanceof j) && ((j) obj).f4429a == this.f4429a;
    }

    @Override // androidx.compose.animation.core.n
    public float get$animation_core_release(int i10) {
        if (i10 == 0) {
            return this.f4429a;
        }
        return 0.0f;
    }

    @Override // androidx.compose.animation.core.n
    public int getSize$animation_core_release() {
        return this.f4430b;
    }

    public final float getValue() {
        return this.f4429a;
    }

    public int hashCode() {
        return Float.floatToIntBits(this.f4429a);
    }

    @Override // androidx.compose.animation.core.n
    public void reset$animation_core_release() {
        this.f4429a = 0.0f;
    }

    @Override // androidx.compose.animation.core.n
    public void set$animation_core_release(int i10, float f10) {
        if (i10 == 0) {
            this.f4429a = f10;
        }
    }

    public final void setValue$animation_core_release(float f10) {
        this.f4429a = f10;
    }

    @NotNull
    public String toString() {
        return "AnimationVector1D: value = " + this.f4429a;
    }

    @Override // androidx.compose.animation.core.n
    @NotNull
    public j newVector$animation_core_release() {
        return new j(0.0f);
    }
}
