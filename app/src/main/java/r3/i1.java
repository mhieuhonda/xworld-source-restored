package r3;

import androidx.compose.material3.tokens.ColorSchemeKeyTokens;
import androidx.compose.material3.tokens.ShapeKeyTokens;
import androidx.compose.material3.tokens.TypographyKeyTokens;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class i1 {
    public static final int $stable = 0;

    @NotNull
    public static final i1 INSTANCE = new i1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44167a = ColorSchemeKeyTokens.Surface;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f44168b = m.INSTANCE.m6369getLevel0D9Ej5fM();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f44169c = o4.i.m5602constructorimpl((float) 112.0d);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ShapeKeyTokens f44170d = ShapeKeyTokens.CornerNone;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44171e = ColorSchemeKeyTokens.SurfaceTint;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44172f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final TypographyKeyTokens f44173g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44174h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final float f44175i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44176j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final float f44177k;

    static {
        ColorSchemeKeyTokens colorSchemeKeyTokens = ColorSchemeKeyTokens.OnSurface;
        f44172f = colorSchemeKeyTokens;
        f44173g = TypographyKeyTokens.HeadlineSmall;
        f44174h = colorSchemeKeyTokens;
        float f10 = (float) 24.0d;
        f44175i = o4.i.m5602constructorimpl(f10);
        f44176j = ColorSchemeKeyTokens.OnSurfaceVariant;
        f44177k = o4.i.m5602constructorimpl(f10);
    }

    @NotNull
    public final ColorSchemeKeyTokens getContainerColor() {
        return f44167a;
    }

    /* JADX INFO: renamed from: getContainerElevation-D9Ej5fM, reason: not valid java name */
    public final float m6273getContainerElevationD9Ej5fM() {
        return f44168b;
    }

    /* JADX INFO: renamed from: getContainerHeight-D9Ej5fM, reason: not valid java name */
    public final float m6274getContainerHeightD9Ej5fM() {
        return f44169c;
    }

    @NotNull
    public final ShapeKeyTokens getContainerShape() {
        return f44170d;
    }

    @NotNull
    public final ColorSchemeKeyTokens getContainerSurfaceTintLayerColor() {
        return f44171e;
    }

    @NotNull
    public final ColorSchemeKeyTokens getHeadlineColor() {
        return f44172f;
    }

    @NotNull
    public final TypographyKeyTokens getHeadlineFont() {
        return f44173g;
    }

    @NotNull
    public final ColorSchemeKeyTokens getLeadingIconColor() {
        return f44174h;
    }

    /* JADX INFO: renamed from: getLeadingIconSize-D9Ej5fM, reason: not valid java name */
    public final float m6275getLeadingIconSizeD9Ej5fM() {
        return f44175i;
    }

    @NotNull
    public final ColorSchemeKeyTokens getTrailingIconColor() {
        return f44176j;
    }

    /* JADX INFO: renamed from: getTrailingIconSize-D9Ej5fM, reason: not valid java name */
    public final float m6276getTrailingIconSizeD9Ej5fM() {
        return f44177k;
    }
}
