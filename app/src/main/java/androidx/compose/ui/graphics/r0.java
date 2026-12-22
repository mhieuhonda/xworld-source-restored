package androidx.compose.ui.graphics;

import android.graphics.Bitmap;
import android.os.Build;
import android.util.DisplayMetrics;
import androidx.compose.ui.graphics.q4;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class r0 {
    @NotNull
    /* JADX INFO: renamed from: ActualImageBitmap-x__-hDU, reason: not valid java name */
    public static final p4 m2704ActualImageBitmapx__hDU(int i10, int i11, int i12, boolean z10, @NotNull androidx.compose.ui.graphics.colorspace.c cVar) {
        Bitmap bitmapCreateBitmap;
        Bitmap.Config configM2705toBitmapConfig1JJdX4A = m2705toBitmapConfig1JJdX4A(i12);
        if (Build.VERSION.SDK_INT >= 26) {
            bitmapCreateBitmap = Bitmap.createBitmap((DisplayMetrics) null, i10, i11, m2705toBitmapConfig1JJdX4A(i12), z10, n0.toAndroidColorSpace(cVar));
        } else {
            bitmapCreateBitmap = Bitmap.createBitmap((DisplayMetrics) null, i10, i11, configM2705toBitmapConfig1JJdX4A);
            bitmapCreateBitmap.setHasAlpha(z10);
        }
        return new p0(bitmapCreateBitmap);
    }

    @NotNull
    public static final Bitmap asAndroidBitmap(@NotNull p4 p4Var) {
        if (p4Var instanceof p0) {
            return ((p0) p4Var).getBitmap$ui_graphics_release();
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Bitmap");
    }

    @NotNull
    public static final p4 asImageBitmap(@NotNull Bitmap bitmap) {
        return new p0(bitmap);
    }

    @NotNull
    /* JADX INFO: renamed from: toBitmapConfig-1JJdX4A, reason: not valid java name */
    public static final Bitmap.Config m2705toBitmapConfig1JJdX4A(int i10) {
        q4.a aVar = q4.Companion;
        if (q4.m2695equalsimpl0(i10, aVar.m2700getArgb8888_sVssgQ())) {
            return Bitmap.Config.ARGB_8888;
        }
        if (q4.m2695equalsimpl0(i10, aVar.m2699getAlpha8_sVssgQ())) {
            return Bitmap.Config.ALPHA_8;
        }
        if (q4.m2695equalsimpl0(i10, aVar.m2703getRgb565_sVssgQ())) {
            return Bitmap.Config.RGB_565;
        }
        int i11 = Build.VERSION.SDK_INT;
        return (i11 < 26 || !q4.m2695equalsimpl0(i10, aVar.m2701getF16_sVssgQ())) ? (i11 < 26 || !q4.m2695equalsimpl0(i10, aVar.m2702getGpu_sVssgQ())) ? Bitmap.Config.ARGB_8888 : Bitmap.Config.HARDWARE : Bitmap.Config.RGBA_F16;
    }

    public static final int toImageConfig(@NotNull Bitmap.Config config) {
        if (config == Bitmap.Config.ALPHA_8) {
            return q4.Companion.m2699getAlpha8_sVssgQ();
        }
        if (config == Bitmap.Config.RGB_565) {
            return q4.Companion.m2703getRgb565_sVssgQ();
        }
        if (config == Bitmap.Config.ARGB_4444) {
            return q4.Companion.m2700getArgb8888_sVssgQ();
        }
        int i10 = Build.VERSION.SDK_INT;
        return (i10 < 26 || config != Bitmap.Config.RGBA_F16) ? (i10 < 26 || config != Bitmap.Config.HARDWARE) ? q4.Companion.m2700getArgb8888_sVssgQ() : q4.Companion.m2702getGpu_sVssgQ() : q4.Companion.m2701getF16_sVssgQ();
    }
}
