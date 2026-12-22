package androidx.compose.ui.graphics.colorspace;

import androidx.compose.ui.graphics.d2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class l extends c {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float[] f8698d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float[] f8699e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final float[] f8700f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final float[] f8701g;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    static {
        float[] transform$ui_graphics_release = androidx.compose.ui.graphics.colorspace.a.Companion.getBradford().getTransform$ui_graphics_release();
        j jVar = j.INSTANCE;
        float[] fArrMul3x3 = d.mul3x3(new float[]{0.818933f, 0.032984544f, 0.0482003f, 0.36186674f, 0.9293119f, 0.26436627f, -0.12885971f, 0.03614564f, 0.6338517f}, d.chromaticAdaptation(transform$ui_graphics_release, jVar.getD50().toXyz$ui_graphics_release(), jVar.getD65().toXyz$ui_graphics_release()));
        f8698d = fArrMul3x3;
        float[] fArr = {0.21045426f, 1.9779985f, 0.025904037f, 0.7936178f, -2.4285922f, 0.78277177f, -0.004072047f, 0.4505937f, -0.80867577f};
        f8699e = fArr;
        f8700f = d.inverse3x3(fArrMul3x3);
        f8701g = d.inverse3x3(fArr);
    }

    public l(@NotNull String str, int i10) {
        super(str, b.Companion.m2395getLabxdoWZVw(), i10, null);
    }

    @Override // androidx.compose.ui.graphics.colorspace.c
    @NotNull
    public float[] fromXyz(@NotNull float[] fArr) {
        d.mul3x3Float3(f8698d, fArr);
        double d10 = 0.33333334f;
        fArr[0] = Math.signum(fArr[0]) * ((float) Math.pow(Math.abs(fArr[0]), d10));
        fArr[1] = Math.signum(fArr[1]) * ((float) Math.pow(Math.abs(fArr[1]), d10));
        fArr[2] = Math.signum(fArr[2]) * ((float) Math.pow(Math.abs(fArr[2]), d10));
        d.mul3x3Float3(f8699e, fArr);
        return fArr;
    }

    @Override // androidx.compose.ui.graphics.colorspace.c
    public float getMaxValue(int i10) {
        return i10 == 0 ? 1.0f : 0.5f;
    }

    @Override // androidx.compose.ui.graphics.colorspace.c
    public float getMinValue(int i10) {
        return i10 == 0 ? 0.0f : -0.5f;
    }

    @Override // androidx.compose.ui.graphics.colorspace.c
    public boolean isWideGamut() {
        return true;
    }

    @Override // androidx.compose.ui.graphics.colorspace.c
    public long toXy$ui_graphics_release(float f10, float f11, float f12) {
        float fCoerceIn = kotlin.ranges.f.coerceIn(f10, 0.0f, 1.0f);
        float fCoerceIn2 = kotlin.ranges.f.coerceIn(f11, -0.5f, 0.5f);
        float fCoerceIn3 = kotlin.ranges.f.coerceIn(f12, -0.5f, 0.5f);
        float[] fArr = f8701g;
        float fMul3x3Float3_0 = d.mul3x3Float3_0(fArr, fCoerceIn, fCoerceIn2, fCoerceIn3);
        float fMul3x3Float3_1 = d.mul3x3Float3_1(fArr, fCoerceIn, fCoerceIn2, fCoerceIn3);
        float fMul3x3Float3_2 = d.mul3x3Float3_2(fArr, fCoerceIn, fCoerceIn2, fCoerceIn3);
        float f13 = fMul3x3Float3_0 * fMul3x3Float3_0 * fMul3x3Float3_0;
        float f14 = fMul3x3Float3_1 * fMul3x3Float3_1 * fMul3x3Float3_1;
        float f15 = fMul3x3Float3_2 * fMul3x3Float3_2 * fMul3x3Float3_2;
        float[] fArr2 = f8700f;
        float fMul3x3Float3_02 = d.mul3x3Float3_0(fArr2, f13, f14, f15);
        float fMul3x3Float3_12 = d.mul3x3Float3_1(fArr2, f13, f14, f15);
        return (((long) Float.floatToRawIntBits(fMul3x3Float3_02)) << 32) | (((long) Float.floatToRawIntBits(fMul3x3Float3_12)) & 4294967295L);
    }

    @Override // androidx.compose.ui.graphics.colorspace.c
    @NotNull
    public float[] toXyz(@NotNull float[] fArr) {
        fArr[0] = kotlin.ranges.f.coerceIn(fArr[0], 0.0f, 1.0f);
        fArr[1] = kotlin.ranges.f.coerceIn(fArr[1], -0.5f, 0.5f);
        fArr[2] = kotlin.ranges.f.coerceIn(fArr[2], -0.5f, 0.5f);
        d.mul3x3Float3(f8701g, fArr);
        float f10 = fArr[0];
        fArr[0] = f10 * f10 * f10;
        float f11 = fArr[1];
        fArr[1] = f11 * f11 * f11;
        float f12 = fArr[2];
        fArr[2] = f12 * f12 * f12;
        d.mul3x3Float3(f8700f, fArr);
        return fArr;
    }

    @Override // androidx.compose.ui.graphics.colorspace.c
    public float toZ$ui_graphics_release(float f10, float f11, float f12) {
        float fCoerceIn = kotlin.ranges.f.coerceIn(f10, 0.0f, 1.0f);
        float fCoerceIn2 = kotlin.ranges.f.coerceIn(f11, -0.5f, 0.5f);
        float fCoerceIn3 = kotlin.ranges.f.coerceIn(f12, -0.5f, 0.5f);
        float[] fArr = f8701g;
        float fMul3x3Float3_0 = d.mul3x3Float3_0(fArr, fCoerceIn, fCoerceIn2, fCoerceIn3);
        float fMul3x3Float3_1 = d.mul3x3Float3_1(fArr, fCoerceIn, fCoerceIn2, fCoerceIn3);
        float fMul3x3Float3_2 = d.mul3x3Float3_2(fArr, fCoerceIn, fCoerceIn2, fCoerceIn3);
        float f13 = fMul3x3Float3_2 * fMul3x3Float3_2 * fMul3x3Float3_2;
        return d.mul3x3Float3_2(f8700f, fMul3x3Float3_0 * fMul3x3Float3_0 * fMul3x3Float3_0, fMul3x3Float3_1 * fMul3x3Float3_1 * fMul3x3Float3_1, f13);
    }

    @Override // androidx.compose.ui.graphics.colorspace.c
    /* JADX INFO: renamed from: xyzaToColor-JlNiLsg$ui_graphics_release */
    public long mo2385xyzaToColorJlNiLsg$ui_graphics_release(float f10, float f11, float f12, float f13, @NotNull c cVar) {
        float[] fArr = f8698d;
        float fMul3x3Float3_0 = d.mul3x3Float3_0(fArr, f10, f11, f12);
        float fMul3x3Float3_1 = d.mul3x3Float3_1(fArr, f10, f11, f12);
        float fMul3x3Float3_2 = d.mul3x3Float3_2(fArr, f10, f11, f12);
        double d10 = 0.33333334f;
        float fSignum = Math.signum(fMul3x3Float3_0) * ((float) Math.pow(Math.abs(fMul3x3Float3_0), d10));
        float fSignum2 = Math.signum(fMul3x3Float3_1) * ((float) Math.pow(Math.abs(fMul3x3Float3_1), d10));
        float fSignum3 = Math.signum(fMul3x3Float3_2) * ((float) Math.pow(Math.abs(fMul3x3Float3_2), d10));
        float[] fArr2 = f8699e;
        return d2.Color(d.mul3x3Float3_0(fArr2, fSignum, fSignum2, fSignum3), d.mul3x3Float3_1(fArr2, fSignum, fSignum2, fSignum3), d.mul3x3Float3_2(fArr2, fSignum, fSignum2, fSignum3), f13, cVar);
    }
}
