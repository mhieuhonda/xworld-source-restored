package r3;

import androidx.compose.material3.tokens.ColorSchemeKeyTokens;
import androidx.compose.material3.tokens.ShapeKeyTokens;
import androidx.compose.material3.tokens.TypographyKeyTokens;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class i {
    public static final int $stable = 0;

    @NotNull
    public static final i INSTANCE = new i();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44123a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44124b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44125c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final TypographyKeyTokens f44126d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44127e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44128f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final float f44129g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ShapeKeyTokens f44130h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44131i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44132j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final TypographyKeyTokens f44133k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44134l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final TypographyKeyTokens f44135m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44136n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final float f44137o;

    static {
        ColorSchemeKeyTokens colorSchemeKeyTokens = ColorSchemeKeyTokens.Primary;
        f44123a = colorSchemeKeyTokens;
        f44124b = colorSchemeKeyTokens;
        f44125c = colorSchemeKeyTokens;
        f44126d = TypographyKeyTokens.LabelLarge;
        f44127e = colorSchemeKeyTokens;
        f44128f = ColorSchemeKeyTokens.Surface;
        f44129g = m.INSTANCE.m6372getLevel3D9Ej5fM();
        f44130h = ShapeKeyTokens.CornerExtraLarge;
        f44131i = ColorSchemeKeyTokens.SurfaceTint;
        f44132j = ColorSchemeKeyTokens.OnSurface;
        f44133k = TypographyKeyTokens.HeadlineSmall;
        f44134l = ColorSchemeKeyTokens.OnSurfaceVariant;
        f44135m = TypographyKeyTokens.BodyMedium;
        f44136n = ColorSchemeKeyTokens.Secondary;
        f44137o = o4.i.m5602constructorimpl((float) 24.0d);
    }

    @NotNull
    public final ColorSchemeKeyTokens getActionFocusLabelTextColor() {
        return f44123a;
    }

    @NotNull
    public final ColorSchemeKeyTokens getActionHoverLabelTextColor() {
        return f44124b;
    }

    @NotNull
    public final ColorSchemeKeyTokens getActionLabelTextColor() {
        return f44125c;
    }

    @NotNull
    public final TypographyKeyTokens getActionLabelTextFont() {
        return f44126d;
    }

    @NotNull
    public final ColorSchemeKeyTokens getActionPressedLabelTextColor() {
        return f44127e;
    }

    @NotNull
    public final ColorSchemeKeyTokens getContainerColor() {
        return f44128f;
    }

    /* JADX INFO: renamed from: getContainerElevation-D9Ej5fM, reason: not valid java name */
    public final float m6264getContainerElevationD9Ej5fM() {
        return f44129g;
    }

    @NotNull
    public final ShapeKeyTokens getContainerShape() {
        return f44130h;
    }

    @NotNull
    public final ColorSchemeKeyTokens getContainerSurfaceTintLayerColor() {
        return f44131i;
    }

    @NotNull
    public final ColorSchemeKeyTokens getHeadlineColor() {
        return f44132j;
    }

    @NotNull
    public final TypographyKeyTokens getHeadlineFont() {
        return f44133k;
    }

    @NotNull
    public final ColorSchemeKeyTokens getIconColor() {
        return f44136n;
    }

    /* JADX INFO: renamed from: getIconSize-D9Ej5fM, reason: not valid java name */
    public final float m6265getIconSizeD9Ej5fM() {
        return f44137o;
    }

    @NotNull
    public final ColorSchemeKeyTokens getSupportingTextColor() {
        return f44134l;
    }

    @NotNull
    public final TypographyKeyTokens getSupportingTextFont() {
        return f44135m;
    }
}
