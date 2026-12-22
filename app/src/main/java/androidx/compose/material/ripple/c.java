package androidx.compose.material.ripple;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f6718a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f6719b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f6720c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f6721d;

    public c(float f10, float f11, float f12, float f13) {
        this.f6718a = f10;
        this.f6719b = f11;
        this.f6720c = f12;
        this.f6721d = f13;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f6718a == cVar.f6718a && this.f6719b == cVar.f6719b && this.f6720c == cVar.f6720c && this.f6721d == cVar.f6721d;
    }

    public final float getDraggedAlpha() {
        return this.f6718a;
    }

    public final float getFocusedAlpha() {
        return this.f6719b;
    }

    public final float getHoveredAlpha() {
        return this.f6720c;
    }

    public final float getPressedAlpha() {
        return this.f6721d;
    }

    public int hashCode() {
        return (((((Float.floatToIntBits(this.f6718a) * 31) + Float.floatToIntBits(this.f6719b)) * 31) + Float.floatToIntBits(this.f6720c)) * 31) + Float.floatToIntBits(this.f6721d);
    }

    @NotNull
    public String toString() {
        return "RippleAlpha(draggedAlpha=" + this.f6718a + ", focusedAlpha=" + this.f6719b + ", hoveredAlpha=" + this.f6720c + ", pressedAlpha=" + this.f6721d + ')';
    }
}
