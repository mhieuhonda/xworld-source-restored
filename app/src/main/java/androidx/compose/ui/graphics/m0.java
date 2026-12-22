package androidx.compose.ui.graphics;

import android.graphics.ColorFilter;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.LightingColorFilter;
import android.graphics.PorterDuffColorFilter;
import android.os.Build;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class m0 {
    @NotNull
    /* JADX INFO: renamed from: actualColorMatrixColorFilter-jHG-Opc, reason: not valid java name */
    public static final ColorFilter m2649actualColorMatrixColorFilterjHGOpc(@NotNull float[] fArr) {
        return new ColorMatrixColorFilter(fArr);
    }

    @NotNull
    public static final float[] actualColorMatrixFromFilter(@NotNull ColorFilter colorFilter) {
        if ((colorFilter instanceof ColorMatrixColorFilter) && supportsColorMatrixQuery()) {
            return h2.INSTANCE.m2499getColorMatrix8unuwjk((ColorMatrixColorFilter) colorFilter);
        }
        throw new IllegalArgumentException("Unable to obtain ColorMatrix from Android ColorMatrixColorFilter. This method was invoked on an unsupported Android version");
    }

    @NotNull
    /* JADX INFO: renamed from: actualLightingColorFilter--OWjLjI, reason: not valid java name */
    public static final ColorFilter m2650actualLightingColorFilterOWjLjI(long j10, long j11) {
        return new LightingColorFilter(d2.m2425toArgb8_81llA(j10), d2.m2425toArgb8_81llA(j11));
    }

    @NotNull
    /* JADX INFO: renamed from: actualTintColorFilter-xETnrds, reason: not valid java name */
    public static final ColorFilter m2651actualTintColorFilterxETnrds(long j10, int i10) {
        return Build.VERSION.SDK_INT >= 29 ? o1.INSTANCE.m2661BlendModeColorFilterxETnrds(j10, i10) : new PorterDuffColorFilter(d2.m2425toArgb8_81llA(j10), f0.m2470toPorterDuffModes9anfk8(i10));
    }

    @NotNull
    public static final ColorFilter asAndroidColorFilter(@NotNull c2 c2Var) {
        return c2Var.getNativeColorFilter$ui_graphics_release();
    }

    @NotNull
    public static final c2 asComposeColorFilter(@NotNull ColorFilter colorFilter) {
        if (29 <= Build.VERSION.SDK_INT && i0.a(colorFilter)) {
            return o1.INSTANCE.createBlendModeColorFilter(j0.a(colorFilter));
        }
        if (!(colorFilter instanceof LightingColorFilter) || !supportsLightingColorFilterQuery()) {
            return ((colorFilter instanceof ColorMatrixColorFilter) && supportsColorMatrixQuery()) ? new f2(null, colorFilter, null) : new c2(colorFilter);
        }
        LightingColorFilter lightingColorFilter = (LightingColorFilter) colorFilter;
        return new s4(d2.Color(lightingColorFilter.getColorMultiply()), d2.Color(lightingColorFilter.getColorAdd()), colorFilter, null);
    }

    public static final boolean supportsColorMatrixQuery() {
        return 26 <= Build.VERSION.SDK_INT;
    }

    public static final boolean supportsLightingColorFilterQuery() {
        return 26 <= Build.VERSION.SDK_INT;
    }
}
