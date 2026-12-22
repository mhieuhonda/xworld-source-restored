package androidx.compose.animation.core;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class k extends n {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f4434a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f4435b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4436c;

    public k(float f10, float f11) {
        super(null);
        this.f4434a = f10;
        this.f4435b = f11;
        this.f4436c = 2;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return kVar.f4434a == this.f4434a && kVar.f4435b == this.f4435b;
    }

    @Override // androidx.compose.animation.core.n
    public float get$animation_core_release(int i10) {
        if (i10 == 0) {
            return this.f4434a;
        }
        if (i10 != 1) {
            return 0.0f;
        }
        return this.f4435b;
    }

    @Override // androidx.compose.animation.core.n
    public int getSize$animation_core_release() {
        return this.f4436c;
    }

    public final float getV1() {
        return this.f4434a;
    }

    public final float getV2() {
        return this.f4435b;
    }

    public int hashCode() {
        return (Float.floatToIntBits(this.f4434a) * 31) + Float.floatToIntBits(this.f4435b);
    }

    @Override // androidx.compose.animation.core.n
    public void reset$animation_core_release() {
        this.f4434a = 0.0f;
        this.f4435b = 0.0f;
    }

    @Override // androidx.compose.animation.core.n
    public void set$animation_core_release(int i10, float f10) {
        if (i10 == 0) {
            this.f4434a = f10;
        } else {
            if (i10 != 1) {
                return;
            }
            this.f4435b = f10;
        }
    }

    public final void setV1$animation_core_release(float f10) {
        this.f4434a = f10;
    }

    public final void setV2$animation_core_release(float f10) {
        this.f4435b = f10;
    }

    @NotNull
    public String toString() {
        return "AnimationVector2D: v1 = " + this.f4434a + ", v2 = " + this.f4435b;
    }

    @Override // androidx.compose.animation.core.n
    @NotNull
    public k newVector$animation_core_release() {
        return new k(0.0f, 0.0f);
    }
}
