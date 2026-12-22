package androidx.compose.material.ripple;

import androidx.compose.runtime.k;
import androidx.compose.ui.graphics.b2;
import androidx.compose.ui.graphics.d2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface i {

    @NotNull
    public static final a Companion = a.f6728a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ a f6728a = new a();

        @NotNull
        /* JADX INFO: renamed from: defaultRippleAlpha-DxMtmZc, reason: not valid java name */
        public final c m1128defaultRippleAlphaDxMtmZc(long j10, boolean z10) {
            return z10 ? ((double) d2.m2423luminance8_81llA(j10)) > 0.5d ? RippleThemeKt.f6710b : RippleThemeKt.f6711c : RippleThemeKt.f6712d;
        }

        /* JADX INFO: renamed from: defaultRippleColor-5vOe2sY, reason: not valid java name */
        public final long m1129defaultRippleColor5vOe2sY(long j10, boolean z10) {
            return (z10 || ((double) d2.m2423luminance8_81llA(j10)) >= 0.5d) ? j10 : b2.Companion.m2350getWhite0d7_KjU();
        }
    }

    /* JADX INFO: renamed from: defaultColor-WaAFU9c */
    long mo1123defaultColorWaAFU9c(k kVar, int i10);

    @NotNull
    c rippleAlpha(k kVar, int i10);
}
