package androidx.compose.ui.graphics.colorspace;

import androidx.compose.ui.graphics.d2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class k extends c {

    @NotNull
    public static final a Companion = new a(null);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public k(@NotNull String str, int i10) {
        super(str, b.Companion.m2395getLabxdoWZVw(), i10, null);
    }

    @Override // androidx.compose.ui.graphics.colorspace.c
    @NotNull
    public float[] fromXyz(@NotNull float[] fArr) {
        float f10 = fArr[0];
        j jVar = j.INSTANCE;
        float f11 = f10 / jVar.getD50Xyz$ui_graphics_release()[0];
        float f12 = fArr[1] / jVar.getD50Xyz$ui_graphics_release()[1];
        float f13 = fArr[2] / jVar.getD50Xyz$ui_graphics_release()[2];
        float fPow = f11 > 0.008856452f ? (float) Math.pow(f11, 0.33333334f) : (f11 * 7.787037f) + 0.13793103f;
        float fPow2 = f12 > 0.008856452f ? (float) Math.pow(f12, 0.33333334f) : (f12 * 7.787037f) + 0.13793103f;
        float fPow3 = f13 > 0.008856452f ? (float) Math.pow(f13, 0.33333334f) : (f13 * 7.787037f) + 0.13793103f;
        fArr[0] = kotlin.ranges.f.coerceIn((116.0f * fPow2) - 16.0f, 0.0f, 100.0f);
        fArr[1] = kotlin.ranges.f.coerceIn((fPow - fPow2) * 500.0f, -128.0f, 128.0f);
        fArr[2] = kotlin.ranges.f.coerceIn((fPow2 - fPow3) * 200.0f, -128.0f, 128.0f);
        return fArr;
    }

    @Override // androidx.compose.ui.graphics.colorspace.c
    public float getMaxValue(int i10) {
        return i10 == 0 ? 100.0f : 128.0f;
    }

    @Override // androidx.compose.ui.graphics.colorspace.c
    public float getMinValue(int i10) {
        return i10 == 0 ? 0.0f : -128.0f;
    }

    @Override // androidx.compose.ui.graphics.colorspace.c
    public boolean isWideGamut() {
        return true;
    }

    @Override // androidx.compose.ui.graphics.colorspace.c
    public long toXy$ui_graphics_release(float f10, float f11, float f12) {
        float fCoerceIn = (kotlin.ranges.f.coerceIn(f10, 0.0f, 100.0f) + 16.0f) / 116.0f;
        float fCoerceIn2 = (kotlin.ranges.f.coerceIn(f11, -128.0f, 128.0f) * 0.002f) + fCoerceIn;
        float f13 = fCoerceIn2 > 0.20689656f ? fCoerceIn2 * fCoerceIn2 * fCoerceIn2 : (fCoerceIn2 - 0.13793103f) * 0.12841855f;
        float f14 = fCoerceIn > 0.20689656f ? fCoerceIn * fCoerceIn * fCoerceIn : (fCoerceIn - 0.13793103f) * 0.12841855f;
        j jVar = j.INSTANCE;
        float f15 = f13 * jVar.getD50Xyz$ui_graphics_release()[0];
        return (((long) Float.floatToRawIntBits(f14 * jVar.getD50Xyz$ui_graphics_release()[1])) & 4294967295L) | (((long) Float.floatToRawIntBits(f15)) << 32);
    }

    @Override // androidx.compose.ui.graphics.colorspace.c
    @NotNull
    public float[] toXyz(@NotNull float[] fArr) {
        fArr[0] = kotlin.ranges.f.coerceIn(fArr[0], 0.0f, 100.0f);
        fArr[1] = kotlin.ranges.f.coerceIn(fArr[1], -128.0f, 128.0f);
        float fCoerceIn = kotlin.ranges.f.coerceIn(fArr[2], -128.0f, 128.0f);
        fArr[2] = fCoerceIn;
        float f10 = (fArr[0] + 16.0f) / 116.0f;
        float f11 = (fArr[1] * 0.002f) + f10;
        float f12 = f10 - (fCoerceIn * 0.005f);
        float f13 = f11 > 0.20689656f ? f11 * f11 * f11 : (f11 - 0.13793103f) * 0.12841855f;
        float f14 = f10 > 0.20689656f ? f10 * f10 * f10 : (f10 - 0.13793103f) * 0.12841855f;
        float f15 = f12 > 0.20689656f ? f12 * f12 * f12 : (f12 - 0.13793103f) * 0.12841855f;
        j jVar = j.INSTANCE;
        fArr[0] = f13 * jVar.getD50Xyz$ui_graphics_release()[0];
        fArr[1] = f14 * jVar.getD50Xyz$ui_graphics_release()[1];
        fArr[2] = f15 * jVar.getD50Xyz$ui_graphics_release()[2];
        return fArr;
    }

    @Override // androidx.compose.ui.graphics.colorspace.c
    public float toZ$ui_graphics_release(float f10, float f11, float f12) {
        float fCoerceIn = ((kotlin.ranges.f.coerceIn(f10, 0.0f, 100.0f) + 16.0f) / 116.0f) - (kotlin.ranges.f.coerceIn(f12, -128.0f, 128.0f) * 0.005f);
        return (fCoerceIn > 0.20689656f ? fCoerceIn * fCoerceIn * fCoerceIn : 0.12841855f * (fCoerceIn - 0.13793103f)) * j.INSTANCE.getD50Xyz$ui_graphics_release()[2];
    }

    @Override // androidx.compose.ui.graphics.colorspace.c
    /* JADX INFO: renamed from: xyzaToColor-JlNiLsg$ui_graphics_release */
    public long mo2385xyzaToColorJlNiLsg$ui_graphics_release(float f10, float f11, float f12, float f13, @NotNull c cVar) {
        j jVar = j.INSTANCE;
        float f14 = f10 / jVar.getD50Xyz$ui_graphics_release()[0];
        float f15 = f11 / jVar.getD50Xyz$ui_graphics_release()[1];
        float f16 = f12 / jVar.getD50Xyz$ui_graphics_release()[2];
        float fPow = f14 > 0.008856452f ? (float) Math.pow(f14, 0.33333334f) : (f14 * 7.787037f) + 0.13793103f;
        float fPow2 = f15 > 0.008856452f ? (float) Math.pow(f15, 0.33333334f) : (f15 * 7.787037f) + 0.13793103f;
        return d2.Color(kotlin.ranges.f.coerceIn((116.0f * fPow2) - 16.0f, 0.0f, 100.0f), kotlin.ranges.f.coerceIn((fPow - fPow2) * 500.0f, -128.0f, 128.0f), kotlin.ranges.f.coerceIn((fPow2 - (f16 > 0.008856452f ? (float) Math.pow(f16, 0.33333334f) : (f16 * 7.787037f) + 0.13793103f)) * 200.0f, -128.0f, 128.0f), f13, cVar);
    }
}
