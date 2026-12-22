package f4;

import a2.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f24664a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f24665b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f24666c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f24667d;

    public c(float f10, float f11, long j10, int i10) {
        this.f24664a = f10;
        this.f24665b = f11;
        this.f24666c = j10;
        this.f24667d = i10;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return cVar.f24664a == this.f24664a && cVar.f24665b == this.f24665b && cVar.f24666c == this.f24666c && cVar.f24667d == this.f24667d;
    }

    public final float getHorizontalScrollPixels() {
        return this.f24665b;
    }

    public final int getInputDeviceId() {
        return this.f24667d;
    }

    public final long getUptimeMillis() {
        return this.f24666c;
    }

    public final float getVerticalScrollPixels() {
        return this.f24664a;
    }

    public int hashCode() {
        return (((((Float.floatToIntBits(this.f24664a) * 31) + Float.floatToIntBits(this.f24665b)) * 31) + k.a(this.f24666c)) * 31) + this.f24667d;
    }

    @NotNull
    public String toString() {
        return "RotaryScrollEvent(verticalScrollPixels=" + this.f24664a + ",horizontalScrollPixels=" + this.f24665b + ",uptimeMillis=" + this.f24666c + ",deviceId=" + this.f24667d + ')';
    }
}
