package androidx.compose.ui.graphics;

import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.os.Build;
import androidx.compose.ui.graphics.c6;
import androidx.compose.ui.graphics.d6;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class u0 {

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[Paint.Style.values().length];
            try {
                iArr[Paint.Style.STROKE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[Paint.Cap.values().length];
            try {
                iArr2[Paint.Cap.BUTT.ordinal()] = 1;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr2[Paint.Cap.ROUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[Paint.Cap.SQUARE.ordinal()] = 3;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[Paint.Join.values().length];
            try {
                iArr3[Paint.Join.MITER.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr3[Paint.Join.BEVEL.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr3[Paint.Join.ROUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    @NotNull
    public static final z4 Paint() {
        return new t0();
    }

    @NotNull
    public static final z4 asComposePaint(@NotNull Paint paint) {
        return new t0(paint);
    }

    public static final float getNativeAlpha(@NotNull Paint paint) {
        return paint.getAlpha() / 255.0f;
    }

    public static final boolean getNativeAntiAlias(@NotNull Paint paint) {
        return paint.isAntiAlias();
    }

    public static final long getNativeColor(@NotNull Paint paint) {
        return d2.Color(paint.getColor());
    }

    public static final int getNativeFilterQuality(@NotNull Paint paint) {
        return !paint.isFilterBitmap() ? i4.Companion.m2572getNonefv9h1I() : i4.Companion.m2570getLowfv9h1I();
    }

    public static final int getNativeStrokeCap(@NotNull Paint paint) {
        Paint.Cap strokeCap = paint.getStrokeCap();
        int i10 = strokeCap == null ? -1 : a.$EnumSwitchMapping$1[strokeCap.ordinal()];
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? c6.Companion.m2382getButtKaPHkGw() : c6.Companion.m2384getSquareKaPHkGw() : c6.Companion.m2383getRoundKaPHkGw() : c6.Companion.m2382getButtKaPHkGw();
    }

    public static final int getNativeStrokeJoin(@NotNull Paint paint) {
        Paint.Join strokeJoin = paint.getStrokeJoin();
        int i10 = strokeJoin == null ? -1 : a.$EnumSwitchMapping$2[strokeJoin.ordinal()];
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? d6.Companion.m2435getMiterLxFBmk8() : d6.Companion.m2436getRoundLxFBmk8() : d6.Companion.m2434getBevelLxFBmk8() : d6.Companion.m2435getMiterLxFBmk8();
    }

    public static final float getNativeStrokeMiterLimit(@NotNull Paint paint) {
        return paint.getStrokeMiter();
    }

    public static final float getNativeStrokeWidth(@NotNull Paint paint) {
        return paint.getStrokeWidth();
    }

    public static final int getNativeStyle(@NotNull Paint paint) {
        Paint.Style style = paint.getStyle();
        return (style == null ? -1 : a.$EnumSwitchMapping$0[style.ordinal()]) == 1 ? a5.Companion.m2296getStrokeTiuSbCo() : a5.Companion.m2295getFillTiuSbCo();
    }

    @NotNull
    public static final Paint makeNativePaint() {
        return new Paint(7);
    }

    public static final void setNativeAlpha(@NotNull Paint paint, float f10) {
        paint.setAlpha((int) Math.rint(f10 * 255.0f));
    }

    public static final void setNativeAntiAlias(@NotNull Paint paint, boolean z10) {
        paint.setAntiAlias(z10);
    }

    /* JADX INFO: renamed from: setNativeBlendMode-GB0RdKg, reason: not valid java name */
    public static final void m2726setNativeBlendModeGB0RdKg(@NotNull Paint paint, int i10) {
        if (Build.VERSION.SDK_INT >= 29) {
            l6.INSTANCE.m2648setBlendModeGB0RdKg(paint, i10);
        } else {
            paint.setXfermode(new PorterDuffXfermode(f0.m2470toPorterDuffModes9anfk8(i10)));
        }
    }

    /* JADX INFO: renamed from: setNativeColor-4WTKRHQ, reason: not valid java name */
    public static final void m2727setNativeColor4WTKRHQ(@NotNull Paint paint, long j10) {
        paint.setColor(d2.m2425toArgb8_81llA(j10));
    }

    public static final void setNativeColorFilter(@NotNull Paint paint, c2 c2Var) {
        paint.setColorFilter(c2Var != null ? m0.asAndroidColorFilter(c2Var) : null);
    }

    /* JADX INFO: renamed from: setNativeFilterQuality-50PEsBU, reason: not valid java name */
    public static final void m2728setNativeFilterQuality50PEsBU(@NotNull Paint paint, int i10) {
        paint.setFilterBitmap(!i4.m2565equalsimpl0(i10, i4.Companion.m2572getNonefv9h1I()));
    }

    public static final void setNativePathEffect(@NotNull Paint paint, d5 d5Var) {
        w0 w0Var = (w0) d5Var;
        paint.setPathEffect(w0Var != null ? w0Var.getNativePathEffect() : null);
    }

    public static final void setNativeShader(@NotNull Paint paint, Shader shader) {
        paint.setShader(shader);
    }

    /* JADX INFO: renamed from: setNativeStrokeCap-CSYIeUk, reason: not valid java name */
    public static final void m2729setNativeStrokeCapCSYIeUk(@NotNull Paint paint, int i10) {
        c6.a aVar = c6.Companion;
        paint.setStrokeCap(c6.m2378equalsimpl0(i10, aVar.m2384getSquareKaPHkGw()) ? Paint.Cap.SQUARE : c6.m2378equalsimpl0(i10, aVar.m2383getRoundKaPHkGw()) ? Paint.Cap.ROUND : c6.m2378equalsimpl0(i10, aVar.m2382getButtKaPHkGw()) ? Paint.Cap.BUTT : Paint.Cap.BUTT);
    }

    /* JADX INFO: renamed from: setNativeStrokeJoin-kLtJ_vA, reason: not valid java name */
    public static final void m2730setNativeStrokeJoinkLtJ_vA(@NotNull Paint paint, int i10) {
        d6.a aVar = d6.Companion;
        paint.setStrokeJoin(d6.m2430equalsimpl0(i10, aVar.m2435getMiterLxFBmk8()) ? Paint.Join.MITER : d6.m2430equalsimpl0(i10, aVar.m2434getBevelLxFBmk8()) ? Paint.Join.BEVEL : d6.m2430equalsimpl0(i10, aVar.m2436getRoundLxFBmk8()) ? Paint.Join.ROUND : Paint.Join.MITER);
    }

    public static final void setNativeStrokeMiterLimit(@NotNull Paint paint, float f10) {
        paint.setStrokeMiter(f10);
    }

    public static final void setNativeStrokeWidth(@NotNull Paint paint, float f10) {
        paint.setStrokeWidth(f10);
    }

    /* JADX INFO: renamed from: setNativeStyle--5YerkU, reason: not valid java name */
    public static final void m2731setNativeStyle5YerkU(@NotNull Paint paint, int i10) {
        paint.setStyle(a5.m2291equalsimpl0(i10, a5.Companion.m2296getStrokeTiuSbCo()) ? Paint.Style.STROKE : Paint.Style.FILL);
    }
}
