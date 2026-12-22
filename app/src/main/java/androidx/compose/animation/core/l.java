package androidx.compose.animation.core;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class l extends n {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f4439a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f4440b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f4441c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4442d;

    public l(float f10, float f11, float f12) {
        super(null);
        this.f4439a = f10;
        this.f4440b = f11;
        this.f4441c = f12;
        this.f4442d = 3;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return lVar.f4439a == this.f4439a && lVar.f4440b == this.f4440b && lVar.f4441c == this.f4441c;
    }

    @Override // androidx.compose.animation.core.n
    public float get$animation_core_release(int i10) {
        if (i10 == 0) {
            return this.f4439a;
        }
        if (i10 == 1) {
            return this.f4440b;
        }
        if (i10 != 2) {
            return 0.0f;
        }
        return this.f4441c;
    }

    @Override // androidx.compose.animation.core.n
    public int getSize$animation_core_release() {
        return this.f4442d;
    }

    public final float getV1() {
        return this.f4439a;
    }

    public final float getV2() {
        return this.f4440b;
    }

    public final float getV3() {
        return this.f4441c;
    }

    public int hashCode() {
        return (((Float.floatToIntBits(this.f4439a) * 31) + Float.floatToIntBits(this.f4440b)) * 31) + Float.floatToIntBits(this.f4441c);
    }

    @Override // androidx.compose.animation.core.n
    public void reset$animation_core_release() {
        this.f4439a = 0.0f;
        this.f4440b = 0.0f;
        this.f4441c = 0.0f;
    }

    @Override // androidx.compose.animation.core.n
    public void set$animation_core_release(int i10, float f10) {
        if (i10 == 0) {
            this.f4439a = f10;
        } else if (i10 == 1) {
            this.f4440b = f10;
        } else {
            if (i10 != 2) {
                return;
            }
            this.f4441c = f10;
        }
    }

    public final void setV1$animation_core_release(float f10) {
        this.f4439a = f10;
    }

    public final void setV2$animation_core_release(float f10) {
        this.f4440b = f10;
    }

    public final void setV3$animation_core_release(float f10) {
        this.f4441c = f10;
    }

    @NotNull
    public String toString() {
        return "AnimationVector3D: v1 = " + this.f4439a + ", v2 = " + this.f4440b + ", v3 = " + this.f4441c;
    }

    @Override // androidx.compose.animation.core.n
    @NotNull
    public l newVector$animation_core_release() {
        return new l(0.0f, 0.0f, 0.0f);
    }
}
