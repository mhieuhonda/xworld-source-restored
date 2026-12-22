package androidx.compose.animation.core;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class m extends n {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f4444a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f4445b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f4446c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f4447d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f4448e;

    public m(float f10, float f11, float f12, float f13) {
        super(null);
        this.f4444a = f10;
        this.f4445b = f11;
        this.f4446c = f12;
        this.f4447d = f13;
        this.f4448e = 4;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return mVar.f4444a == this.f4444a && mVar.f4445b == this.f4445b && mVar.f4446c == this.f4446c && mVar.f4447d == this.f4447d;
    }

    @Override // androidx.compose.animation.core.n
    public float get$animation_core_release(int i10) {
        if (i10 == 0) {
            return this.f4444a;
        }
        if (i10 == 1) {
            return this.f4445b;
        }
        if (i10 == 2) {
            return this.f4446c;
        }
        if (i10 != 3) {
            return 0.0f;
        }
        return this.f4447d;
    }

    @Override // androidx.compose.animation.core.n
    public int getSize$animation_core_release() {
        return this.f4448e;
    }

    public final float getV1() {
        return this.f4444a;
    }

    public final float getV2() {
        return this.f4445b;
    }

    public final float getV3() {
        return this.f4446c;
    }

    public final float getV4() {
        return this.f4447d;
    }

    public int hashCode() {
        return (((((Float.floatToIntBits(this.f4444a) * 31) + Float.floatToIntBits(this.f4445b)) * 31) + Float.floatToIntBits(this.f4446c)) * 31) + Float.floatToIntBits(this.f4447d);
    }

    @Override // androidx.compose.animation.core.n
    public void reset$animation_core_release() {
        this.f4444a = 0.0f;
        this.f4445b = 0.0f;
        this.f4446c = 0.0f;
        this.f4447d = 0.0f;
    }

    @Override // androidx.compose.animation.core.n
    public void set$animation_core_release(int i10, float f10) {
        if (i10 == 0) {
            this.f4444a = f10;
            return;
        }
        if (i10 == 1) {
            this.f4445b = f10;
        } else if (i10 == 2) {
            this.f4446c = f10;
        } else {
            if (i10 != 3) {
                return;
            }
            this.f4447d = f10;
        }
    }

    public final void setV1$animation_core_release(float f10) {
        this.f4444a = f10;
    }

    public final void setV2$animation_core_release(float f10) {
        this.f4445b = f10;
    }

    public final void setV3$animation_core_release(float f10) {
        this.f4446c = f10;
    }

    public final void setV4$animation_core_release(float f10) {
        this.f4447d = f10;
    }

    @NotNull
    public String toString() {
        return "AnimationVector4D: v1 = " + this.f4444a + ", v2 = " + this.f4445b + ", v3 = " + this.f4446c + ", v4 = " + this.f4447d;
    }

    @Override // androidx.compose.animation.core.n
    @NotNull
    public m newVector$animation_core_release() {
        return new m(0.0f, 0.0f, 0.0f, 0.0f);
    }
}
