package androidx.compose.ui.graphics.colorspace;

import androidx.compose.ui.graphics.d2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    @NotNull
    public static final a Companion = new a(null);
    public static final int MaxId = 63;
    public static final int MinId = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8650a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f8651b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8652c;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public /* synthetic */ c(String str, long j10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j10, i10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        if (this.f8652c == cVar.f8652c && Intrinsics.areEqual(this.f8650a, cVar.f8650a)) {
            return b.m2389equalsimpl0(this.f8651b, cVar.f8651b);
        }
        return false;
    }

    @NotNull
    public final float[] fromXyz(float f10, float f11, float f12) {
        float[] fArr = new float[b.m2390getComponentCountimpl(this.f8651b)];
        fArr[0] = f10;
        fArr[1] = f11;
        fArr[2] = f12;
        return fromXyz(fArr);
    }

    @NotNull
    public abstract float[] fromXyz(@NotNull float[] fArr);

    public final int getComponentCount() {
        return b.m2390getComponentCountimpl(this.f8651b);
    }

    public final int getId$ui_graphics_release() {
        return this.f8652c;
    }

    public abstract float getMaxValue(int i10);

    public abstract float getMinValue(int i10);

    /* JADX INFO: renamed from: getModel-xdoWZVw, reason: not valid java name */
    public final long m2398getModelxdoWZVw() {
        return this.f8651b;
    }

    @NotNull
    public final String getName() {
        return this.f8650a;
    }

    public int hashCode() {
        return (((this.f8650a.hashCode() * 31) + b.m2391hashCodeimpl(this.f8651b)) * 31) + this.f8652c;
    }

    public boolean isSrgb() {
        return false;
    }

    public abstract boolean isWideGamut();

    @NotNull
    public String toString() {
        return this.f8650a + " (id=" + this.f8652c + ", model=" + ((Object) b.m2392toStringimpl(this.f8651b)) + ')';
    }

    public long toXy$ui_graphics_release(float f10, float f11, float f12) {
        float[] xyz = toXyz(f10, f11, f12);
        float f13 = xyz[0];
        float f14 = xyz[1];
        return (((long) Float.floatToRawIntBits(f13)) << 32) | (((long) Float.floatToRawIntBits(f14)) & 4294967295L);
    }

    @NotNull
    public final float[] toXyz(float f10, float f11, float f12) {
        return toXyz(new float[]{f10, f11, f12});
    }

    @NotNull
    public abstract float[] toXyz(@NotNull float[] fArr);

    public float toZ$ui_graphics_release(float f10, float f11, float f12) {
        return toXyz(f10, f11, f12)[2];
    }

    /* JADX INFO: renamed from: xyzaToColor-JlNiLsg$ui_graphics_release */
    public long mo2385xyzaToColorJlNiLsg$ui_graphics_release(float f10, float f11, float f12, float f13, @NotNull c cVar) {
        float[] fArrFromXyz = fromXyz(f10, f11, f12);
        return d2.Color(fArrFromXyz[0], fArrFromXyz[1], fArrFromXyz[2], f13, cVar);
    }

    public /* synthetic */ c(String str, long j10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j10);
    }

    public c(String str, long j10, int i10) {
        this.f8650a = str;
        this.f8651b = j10;
        this.f8652c = i10;
        if (str.length() == 0) {
            throw new IllegalArgumentException("The name of a color space cannot be null and must contain at least 1 character");
        }
        if (i10 < -1 || i10 > 63) {
            throw new IllegalArgumentException("The id must be between -1 and 63");
        }
    }

    public c(String str, long j10) {
        this(str, j10, -1, null);
    }
}
