package androidx.compose.animation.core;

import kotlin.Pair;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class s {
    @NotNull
    public static final Pair<r, r> complexQuadraticFormula(double d10, double d11, double d12) {
        double d13 = (d11 * d11) - ((4.0d * d10) * d12);
        double d14 = 1.0d / (d10 * 2.0d);
        double d15 = -d11;
        r rVarComplexSqrt = complexSqrt(d13);
        rVarComplexSqrt.f4480a += d15;
        rVarComplexSqrt.f4480a *= d14;
        rVarComplexSqrt.f4481b *= d14;
        r rVarComplexSqrt2 = complexSqrt(d13);
        double d16 = -1;
        rVarComplexSqrt2.f4480a *= d16;
        rVarComplexSqrt2.f4481b *= d16;
        rVarComplexSqrt2.f4480a += d15;
        rVarComplexSqrt2.f4480a *= d14;
        rVarComplexSqrt2.f4481b *= d14;
        return kotlin.m.to(rVarComplexSqrt, rVarComplexSqrt2);
    }

    @NotNull
    public static final r complexSqrt(double d10) {
        return d10 < androidx.camera.video.b.AUDIO_AMPLITUDE_NONE ? new r(androidx.camera.video.b.AUDIO_AMPLITUDE_NONE, Math.sqrt(Math.abs(d10))) : new r(Math.sqrt(d10), androidx.camera.video.b.AUDIO_AMPLITUDE_NONE);
    }

    @NotNull
    public static final r minus(double d10, @NotNull r rVar) {
        double d11 = -1;
        rVar.f4480a *= d11;
        rVar.f4481b *= d11;
        rVar.f4480a += d10;
        return rVar;
    }

    @NotNull
    public static final r plus(double d10, @NotNull r rVar) {
        rVar.f4480a += d10;
        return rVar;
    }

    @NotNull
    public static final r times(double d10, @NotNull r rVar) {
        rVar.f4480a *= d10;
        rVar.f4481b *= d10;
        return rVar;
    }
}
