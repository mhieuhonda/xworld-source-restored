package r3;

import androidx.compose.material3.tokens.ColorSchemeKeyTokens;
import androidx.compose.material3.tokens.ShapeKeyTokens;
import androidx.compose.material3.tokens.TypographyKeyTokens;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class h1 {
    public static final int $stable = 0;

    @NotNull
    public static final h1 INSTANCE = new h1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44112a = ColorSchemeKeyTokens.Surface;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f44113b = m.INSTANCE.m6369getLevel0D9Ej5fM();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f44114c = o4.i.m5602constructorimpl((float) 152.0d);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ShapeKeyTokens f44115d = ShapeKeyTokens.CornerNone;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44116e = ColorSchemeKeyTokens.SurfaceTint;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44117f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final TypographyKeyTokens f44118g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44119h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final float f44120i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44121j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final float f44122k;

    static {
        ColorSchemeKeyTokens colorSchemeKeyTokens = ColorSchemeKeyTokens.OnSurface;
        f44117f = colorSchemeKeyTokens;
        f44118g = TypographyKeyTokens.HeadlineMedium;
        f44119h = colorSchemeKeyTokens;
        float f10 = (float) 24.0d;
        f44120i = o4.i.m5602constructorimpl(f10);
        f44121j = ColorSchemeKeyTokens.OnSurfaceVariant;
        f44122k = o4.i.m5602constructorimpl(f10);
    }

    @NotNull
    public final ColorSchemeKeyTokens getContainerColor() {
        return f44112a;
    }

    /* JADX INFO: renamed from: getContainerElevation-D9Ej5fM, reason: not valid java name */
    public final float m6260getContainerElevationD9Ej5fM() {
        return f44113b;
    }

    /* JADX INFO: renamed from: getContainerHeight-D9Ej5fM, reason: not valid java name */
    public final float m6261getContainerHeightD9Ej5fM() {
        return f44114c;
    }

    @NotNull
    public final ShapeKeyTokens getContainerShape() {
        return f44115d;
    }

    @NotNull
    public final ColorSchemeKeyTokens getContainerSurfaceTintLayerColor() {
        return f44116e;
    }

    @NotNull
    public final ColorSchemeKeyTokens getHeadlineColor() {
        return f44117f;
    }

    @NotNull
    public final TypographyKeyTokens getHeadlineFont() {
        return f44118g;
    }

    @NotNull
    public final ColorSchemeKeyTokens getLeadingIconColor() {
        return f44119h;
    }

    /* JADX INFO: renamed from: getLeadingIconSize-D9Ej5fM, reason: not valid java name */
    public final float m6262getLeadingIconSizeD9Ej5fM() {
        return f44120i;
    }

    @NotNull
    public final ColorSchemeKeyTokens getTrailingIconColor() {
        return f44121j;
    }

    /* JADX INFO: renamed from: getTrailingIconSize-D9Ej5fM, reason: not valid java name */
    public final float m6263getTrailingIconSizeD9Ej5fM() {
        return f44122k;
    }
}
