package androidx.compose.ui.graphics.colorspace;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f8648a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f8649b;

    public b0(float f10, float f11) {
        this.f8648a = f10;
        this.f8649b = f11;
    }

    public static /* synthetic */ b0 copy$default(b0 b0Var, float f10, float f11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = b0Var.f8648a;
        }
        if ((i10 & 2) != 0) {
            f11 = b0Var.f8649b;
        }
        return b0Var.copy(f10, f11);
    }

    public final float component1() {
        return this.f8648a;
    }

    public final float component2() {
        return this.f8649b;
    }

    @NotNull
    public final b0 copy(float f10, float f11) {
        return new b0(f10, f11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        return Float.compare(this.f8648a, b0Var.f8648a) == 0 && Float.compare(this.f8649b, b0Var.f8649b) == 0;
    }

    public final float getX() {
        return this.f8648a;
    }

    public final float getY() {
        return this.f8649b;
    }

    public int hashCode() {
        return (Float.floatToIntBits(this.f8648a) * 31) + Float.floatToIntBits(this.f8649b);
    }

    @NotNull
    public String toString() {
        return "WhitePoint(x=" + this.f8648a + ", y=" + this.f8649b + ')';
    }

    @NotNull
    public final float[] toXyz$ui_graphics_release() {
        float f10 = this.f8648a;
        float f11 = this.f8649b;
        return new float[]{f10 / f11, 1.0f, ((1.0f - f10) - f11) / f11};
    }

    public b0(float f10, float f11, float f12) {
        this(f10, f11, f12, f10 + f11 + f12);
    }

    public b0(float f10, float f11, float f12, float f13) {
        this(f10 / f13, f11 / f13);
    }
}
