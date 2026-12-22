package androidx.compose.ui.graphics.colorspace;

import androidx.compose.ui.graphics.colorspace.b;
import androidx.compose.ui.graphics.colorspace.h;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    public static final double absRcpResponse(double d10, double d11, double d12, double d13, double d14, double d15) {
        return Math.copySign(rcpResponse(d10 < androidx.camera.video.b.AUDIO_AMPLITUDE_NONE ? -d10 : d10, d11, d12, d13, d14, d15), d10);
    }

    public static final double absResponse(double d10, double d11, double d12, double d13, double d14, double d15) {
        return Math.copySign(response(d10 < androidx.camera.video.b.AUDIO_AMPLITUDE_NONE ? -d10 : d10, d11, d12, d13, d14, d15), d10);
    }

    @NotNull
    public static final c adapt(@NotNull c cVar, @NotNull b0 b0Var) {
        return adapt$default(cVar, b0Var, null, 2, null);
    }

    public static /* synthetic */ c adapt$default(c cVar, b0 b0Var, a aVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            aVar = a.Companion.getBradford();
        }
        return adapt(cVar, b0Var, aVar);
    }

    @NotNull
    public static final float[] chromaticAdaptation(@NotNull float[] fArr, @NotNull float[] fArr2, @NotNull float[] fArr3) {
        float[] fArrMul3x3Float3 = mul3x3Float3(fArr, fArr2);
        float[] fArrMul3x3Float32 = mul3x3Float3(fArr, fArr3);
        return mul3x3(inverse3x3(fArr), mul3x3Diag(new float[]{fArrMul3x3Float32[0] / fArrMul3x3Float3[0], fArrMul3x3Float32[1] / fArrMul3x3Float3[1], fArrMul3x3Float32[2] / fArrMul3x3Float3[2]}, fArr));
    }

    public static final boolean compare(@NotNull a0 a0Var, a0 a0Var2) {
        return a0Var2 != null && Math.abs(a0Var.getA() - a0Var2.getA()) < 0.001d && Math.abs(a0Var.getB() - a0Var2.getB()) < 0.001d && Math.abs(a0Var.getC() - a0Var2.getC()) < 0.001d && Math.abs(a0Var.getD() - a0Var2.getD()) < 0.002d && Math.abs(a0Var.getE() - a0Var2.getE()) < 0.001d && Math.abs(a0Var.getF() - a0Var2.getF()) < 0.001d && Math.abs(a0Var.getGamma() - a0Var2.getGamma()) < 0.001d;
    }

    @NotNull
    /* JADX INFO: renamed from: connect-YBCOT_4, reason: not valid java name */
    public static final h m2399connectYBCOT_4(@NotNull c cVar, @NotNull c cVar2, int i10) {
        g gVar = g.INSTANCE;
        if (cVar == gVar.getSrgb()) {
            if (cVar2 == gVar.getSrgb()) {
                return h.Companion.getSrgbIdentity$ui_graphics_release();
            }
            if (cVar2 == gVar.getOklab() && m.m2407equalsimpl0(i10, m.Companion.m2412getPerceptualuksYyKA())) {
                return h.Companion.getSrgbToOklabPerceptual$ui_graphics_release();
            }
        } else if (cVar == gVar.getOklab() && cVar2 == gVar.getSrgb() && m.m2407equalsimpl0(i10, m.Companion.m2412getPerceptualuksYyKA())) {
            return h.Companion.getOklabToSrgbPerceptual$ui_graphics_release();
        }
        if (cVar == cVar2) {
            return h.Companion.identity$ui_graphics_release(cVar);
        }
        long jM2398getModelxdoWZVw = cVar.m2398getModelxdoWZVw();
        b.a aVar = b.Companion;
        DefaultConstructorMarker defaultConstructorMarker = null;
        if (!b.m2389equalsimpl0(jM2398getModelxdoWZVw, aVar.m2396getRgbxdoWZVw()) || !b.m2389equalsimpl0(cVar2.m2398getModelxdoWZVw(), aVar.m2396getRgbxdoWZVw())) {
            return new h(cVar, cVar2, i10, defaultConstructorMarker);
        }
        Intrinsics.checkNotNull(cVar, "null cannot be cast to non-null type androidx.compose.ui.graphics.colorspace.Rgb");
        Intrinsics.checkNotNull(cVar2, "null cannot be cast to non-null type androidx.compose.ui.graphics.colorspace.Rgb");
        return new h.b((Rgb) cVar, (Rgb) cVar2, i10, defaultConstructorMarker);
    }

    /* JADX INFO: renamed from: connect-YBCOT_4$default, reason: not valid java name */
    public static /* synthetic */ h m2400connectYBCOT_4$default(c cVar, c cVar2, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            cVar2 = g.INSTANCE.getSrgb();
        }
        if ((i11 & 2) != 0) {
            i10 = m.Companion.m2412getPerceptualuksYyKA();
        }
        return m2399connectYBCOT_4(cVar, cVar2, i10);
    }

    @NotNull
    public static final float[] inverse3x3(@NotNull float[] fArr) {
        float f10 = fArr[0];
        float f11 = fArr[3];
        float f12 = fArr[6];
        float f13 = fArr[1];
        float f14 = fArr[4];
        float f15 = fArr[7];
        float f16 = fArr[2];
        float f17 = fArr[5];
        float f18 = fArr[8];
        float f19 = (f14 * f18) - (f15 * f17);
        float f20 = (f15 * f16) - (f13 * f18);
        float f21 = (f13 * f17) - (f14 * f16);
        float f22 = (f10 * f19) + (f11 * f20) + (f12 * f21);
        float[] fArr2 = new float[fArr.length];
        fArr2[0] = f19 / f22;
        fArr2[1] = f20 / f22;
        fArr2[2] = f21 / f22;
        fArr2[3] = ((f12 * f17) - (f11 * f18)) / f22;
        fArr2[4] = ((f18 * f10) - (f12 * f16)) / f22;
        fArr2[5] = ((f16 * f11) - (f17 * f10)) / f22;
        fArr2[6] = ((f11 * f15) - (f12 * f14)) / f22;
        fArr2[7] = ((f12 * f13) - (f15 * f10)) / f22;
        fArr2[8] = ((f10 * f14) - (f11 * f13)) / f22;
        return fArr2;
    }

    @NotNull
    public static final float[] mul3x3(@NotNull float[] fArr, @NotNull float[] fArr2) {
        float f10 = fArr[0];
        float f11 = fArr2[0];
        float f12 = fArr[3];
        float f13 = fArr2[1];
        float f14 = fArr[6];
        float f15 = fArr2[2];
        float f16 = (f10 * f11) + (f12 * f13) + (f14 * f15);
        float f17 = fArr[1];
        float f18 = fArr[4];
        float f19 = fArr[7];
        float f20 = (f17 * f11) + (f18 * f13) + (f19 * f15);
        float f21 = fArr[2];
        float f22 = fArr[5];
        float f23 = fArr[8];
        float f24 = (f11 * f21) + (f13 * f22) + (f15 * f23);
        float f25 = fArr2[3];
        float f26 = fArr2[4];
        float f27 = fArr2[5];
        float f28 = (f10 * f25) + (f12 * f26) + (f14 * f27);
        float f29 = (f17 * f25) + (f18 * f26) + (f19 * f27);
        float f30 = (f25 * f21) + (f26 * f22) + (f27 * f23);
        float f31 = fArr2[6];
        float f32 = fArr2[7];
        float f33 = (f10 * f31) + (f12 * f32);
        float f34 = fArr2[8];
        return new float[]{f16, f20, f24, f28, f29, f30, f33 + (f14 * f34), (f17 * f31) + (f18 * f32) + (f19 * f34), (f21 * f31) + (f22 * f32) + (f23 * f34)};
    }

    @NotNull
    public static final float[] mul3x3Diag(@NotNull float[] fArr, @NotNull float[] fArr2) {
        float f10 = fArr[0];
        float f11 = fArr2[0] * f10;
        float f12 = fArr[1];
        float f13 = fArr2[1] * f12;
        float f14 = fArr[2];
        return new float[]{f11, f13, fArr2[2] * f14, fArr2[3] * f10, fArr2[4] * f12, fArr2[5] * f14, f10 * fArr2[6], f12 * fArr2[7], f14 * fArr2[8]};
    }

    @NotNull
    public static final float[] mul3x3Float3(@NotNull float[] fArr, @NotNull float[] fArr2) {
        float f10 = fArr2[0];
        float f11 = fArr2[1];
        float f12 = fArr2[2];
        fArr2[0] = (fArr[0] * f10) + (fArr[3] * f11) + (fArr[6] * f12);
        fArr2[1] = (fArr[1] * f10) + (fArr[4] * f11) + (fArr[7] * f12);
        fArr2[2] = (fArr[2] * f10) + (fArr[5] * f11) + (fArr[8] * f12);
        return fArr2;
    }

    public static final float mul3x3Float3_0(@NotNull float[] fArr, float f10, float f11, float f12) {
        return (fArr[0] * f10) + (fArr[3] * f11) + (fArr[6] * f12);
    }

    public static final float mul3x3Float3_1(@NotNull float[] fArr, float f10, float f11, float f12) {
        return (fArr[1] * f10) + (fArr[4] * f11) + (fArr[7] * f12);
    }

    public static final float mul3x3Float3_2(@NotNull float[] fArr, float f10, float f11, float f12) {
        return (fArr[2] * f10) + (fArr[5] * f11) + (fArr[8] * f12);
    }

    public static final double rcpResponse(double d10, double d11, double d12, double d13, double d14, double d15) {
        return d10 >= d14 * d13 ? (Math.pow(d10, 1.0d / d15) - d12) / d11 : d10 / d13;
    }

    public static final double response(double d10, double d11, double d12, double d13, double d14, double d15) {
        return d10 >= d14 ? Math.pow((d11 * d10) + d12, d15) : d13 * d10;
    }

    @NotNull
    public static final c adapt(@NotNull c cVar, @NotNull b0 b0Var, @NotNull a aVar) {
        if (b.m2389equalsimpl0(cVar.m2398getModelxdoWZVw(), b.Companion.m2396getRgbxdoWZVw())) {
            Intrinsics.checkNotNull(cVar, "null cannot be cast to non-null type androidx.compose.ui.graphics.colorspace.Rgb");
            Rgb rgb = (Rgb) cVar;
            if (!compare(rgb.getWhitePoint(), b0Var)) {
                return new Rgb(rgb, mul3x3(chromaticAdaptation(aVar.getTransform$ui_graphics_release(), rgb.getWhitePoint().toXyz$ui_graphics_release(), b0Var.toXyz$ui_graphics_release()), rgb.getTransform$ui_graphics_release()), b0Var);
            }
        }
        return cVar;
    }

    public static final double rcpResponse(double d10, double d11, double d12, double d13, double d14, double d15, double d16, double d17) {
        return d10 >= d14 * d13 ? (Math.pow(d10 - d15, 1.0d / d17) - d12) / d11 : (d10 - d16) / d13;
    }

    public static final double response(double d10, double d11, double d12, double d13, double d14, double d15, double d16, double d17) {
        return d10 >= d14 ? Math.pow((d11 * d10) + d12, d17) + d15 : (d13 * d10) + d16;
    }

    public static final boolean compare(@NotNull b0 b0Var, @NotNull b0 b0Var2) {
        if (b0Var == b0Var2) {
            return true;
        }
        return Math.abs(b0Var.getX() - b0Var2.getX()) < 0.001f && Math.abs(b0Var.getY() - b0Var2.getY()) < 0.001f;
    }

    public static final boolean compare(@NotNull float[] fArr, @NotNull float[] fArr2) {
        if (fArr == fArr2) {
            return true;
        }
        int length = fArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (Float.compare(fArr[i10], fArr2[i10]) != 0 && Math.abs(fArr[i10] - fArr2[i10]) > 0.001f) {
                return false;
            }
        }
        return true;
    }
}
