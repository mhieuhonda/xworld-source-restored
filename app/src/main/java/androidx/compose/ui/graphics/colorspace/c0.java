package androidx.compose.ui.graphics.colorspace;

import androidx.compose.ui.graphics.d2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class c0 extends c {
    public c0(@NotNull String str, int i10) {
        super(str, b.Companion.m2397getXyzxdoWZVw(), i10, null);
    }

    public final float a(float f10) {
        return kotlin.ranges.f.coerceIn(f10, -2.0f, 2.0f);
    }

    @Override // androidx.compose.ui.graphics.colorspace.c
    @NotNull
    public float[] fromXyz(@NotNull float[] fArr) {
        fArr[0] = a(fArr[0]);
        fArr[1] = a(fArr[1]);
        fArr[2] = a(fArr[2]);
        return fArr;
    }

    @Override // androidx.compose.ui.graphics.colorspace.c
    public float getMaxValue(int i10) {
        return 2.0f;
    }

    @Override // androidx.compose.ui.graphics.colorspace.c
    public float getMinValue(int i10) {
        return -2.0f;
    }

    @Override // androidx.compose.ui.graphics.colorspace.c
    public boolean isWideGamut() {
        return true;
    }

    @Override // androidx.compose.ui.graphics.colorspace.c
    public long toXy$ui_graphics_release(float f10, float f11, float f12) {
        float fA = a(f10);
        return (((long) Float.floatToRawIntBits(a(f11))) & 4294967295L) | (Float.floatToRawIntBits(fA) << 32);
    }

    @Override // androidx.compose.ui.graphics.colorspace.c
    @NotNull
    public float[] toXyz(@NotNull float[] fArr) {
        fArr[0] = a(fArr[0]);
        fArr[1] = a(fArr[1]);
        fArr[2] = a(fArr[2]);
        return fArr;
    }

    @Override // androidx.compose.ui.graphics.colorspace.c
    public float toZ$ui_graphics_release(float f10, float f11, float f12) {
        return a(f12);
    }

    @Override // androidx.compose.ui.graphics.colorspace.c
    /* JADX INFO: renamed from: xyzaToColor-JlNiLsg$ui_graphics_release */
    public long mo2385xyzaToColorJlNiLsg$ui_graphics_release(float f10, float f11, float f12, float f13, @NotNull c cVar) {
        return d2.Color(a(f10), a(f11), a(f12), f13, cVar);
    }
}
