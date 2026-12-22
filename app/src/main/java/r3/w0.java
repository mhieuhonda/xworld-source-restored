package r3;

import androidx.compose.material3.tokens.ColorSchemeKeyTokens;
import androidx.compose.material3.tokens.ShapeKeyTokens;
import androidx.compose.material3.tokens.TypographyKeyTokens;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class w0 {
    public static final int $stable = 0;

    @NotNull
    public static final w0 INSTANCE = new w0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44833a = ColorSchemeKeyTokens.Surface;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f44834b = m.INSTANCE.m6372getLevel3D9Ej5fM();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44835c = ColorSchemeKeyTokens.SurfaceTint;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44836d = ColorSchemeKeyTokens.Outline;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ShapeKeyTokens f44837e = ShapeKeyTokens.CornerExtraLarge;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final float f44838f = o4.i.m5602constructorimpl((float) 56.0d);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ShapeKeyTokens f44839g = ShapeKeyTokens.CornerNone;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final float f44840h = o4.i.m5602constructorimpl((float) 72.0d);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44841i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final TypographyKeyTokens f44842j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44843k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44844l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final TypographyKeyTokens f44845m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44846n;

    static {
        ColorSchemeKeyTokens colorSchemeKeyTokens = ColorSchemeKeyTokens.OnSurface;
        f44841i = colorSchemeKeyTokens;
        TypographyKeyTokens typographyKeyTokens = TypographyKeyTokens.BodyLarge;
        f44842j = typographyKeyTokens;
        f44843k = colorSchemeKeyTokens;
        ColorSchemeKeyTokens colorSchemeKeyTokens2 = ColorSchemeKeyTokens.OnSurfaceVariant;
        f44844l = colorSchemeKeyTokens2;
        f44845m = typographyKeyTokens;
        f44846n = colorSchemeKeyTokens2;
    }

    @NotNull
    public final ColorSchemeKeyTokens getContainerColor() {
        return f44833a;
    }

    /* JADX INFO: renamed from: getContainerElevation-D9Ej5fM, reason: not valid java name */
    public final float m6577getContainerElevationD9Ej5fM() {
        return f44834b;
    }

    @NotNull
    public final ColorSchemeKeyTokens getContainerSurfaceTintLayerColor() {
        return f44835c;
    }

    @NotNull
    public final ColorSchemeKeyTokens getDividerColor() {
        return f44836d;
    }

    @NotNull
    public final ShapeKeyTokens getDockedContainerShape() {
        return f44837e;
    }

    /* JADX INFO: renamed from: getDockedHeaderContainerHeight-D9Ej5fM, reason: not valid java name */
    public final float m6578getDockedHeaderContainerHeightD9Ej5fM() {
        return f44838f;
    }

    @NotNull
    public final ShapeKeyTokens getFullScreenContainerShape() {
        return f44839g;
    }

    /* JADX INFO: renamed from: getFullScreenHeaderContainerHeight-D9Ej5fM, reason: not valid java name */
    public final float m6579getFullScreenHeaderContainerHeightD9Ej5fM() {
        return f44840h;
    }

    @NotNull
    public final ColorSchemeKeyTokens getHeaderInputTextColor() {
        return f44841i;
    }

    @NotNull
    public final TypographyKeyTokens getHeaderInputTextFont() {
        return f44842j;
    }

    @NotNull
    public final ColorSchemeKeyTokens getHeaderLeadingIconColor() {
        return f44843k;
    }

    @NotNull
    public final ColorSchemeKeyTokens getHeaderSupportingTextColor() {
        return f44844l;
    }

    @NotNull
    public final TypographyKeyTokens getHeaderSupportingTextFont() {
        return f44845m;
    }

    @NotNull
    public final ColorSchemeKeyTokens getHeaderTrailingIconColor() {
        return f44846n;
    }
}
