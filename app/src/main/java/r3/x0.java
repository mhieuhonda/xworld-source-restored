package r3;

import androidx.compose.material3.tokens.ColorSchemeKeyTokens;
import androidx.compose.material3.tokens.ShapeKeyTokens;
import androidx.compose.material3.tokens.TypographyKeyTokens;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class x0 {
    public static final int $stable = 0;

    @NotNull
    public static final x0 INSTANCE = new x0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44868a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44869b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f44870c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f44871d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ShapeKeyTokens f44872e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44873f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final float f44874g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44875h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44876i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44877j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final TypographyKeyTokens f44878k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44879l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44880m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44881n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44882o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final float f44883p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44884q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44885r;

    static {
        ColorSchemeKeyTokens colorSchemeKeyTokens = ColorSchemeKeyTokens.OnSurface;
        f44868a = colorSchemeKeyTokens;
        f44869b = ColorSchemeKeyTokens.Surface;
        f44870c = m.INSTANCE.m6369getLevel0D9Ej5fM();
        f44871d = o4.i.m5602constructorimpl((float) 48.0d);
        f44872e = ShapeKeyTokens.CornerNone;
        f44873f = ColorSchemeKeyTokens.SurfaceVariant;
        f44874g = o4.i.m5602constructorimpl((float) 1.0d);
        f44875h = colorSchemeKeyTokens;
        f44876i = colorSchemeKeyTokens;
        ColorSchemeKeyTokens colorSchemeKeyTokens2 = ColorSchemeKeyTokens.OnSurfaceVariant;
        f44877j = colorSchemeKeyTokens2;
        f44878k = TypographyKeyTokens.TitleSmall;
        f44879l = colorSchemeKeyTokens;
        f44880m = colorSchemeKeyTokens;
        f44881n = colorSchemeKeyTokens;
        f44882o = colorSchemeKeyTokens;
        f44883p = o4.i.m5602constructorimpl((float) 24.0d);
        f44884q = colorSchemeKeyTokens2;
        f44885r = colorSchemeKeyTokens;
    }

    @NotNull
    public final ColorSchemeKeyTokens getActiveIconColor() {
        return f44880m;
    }

    @NotNull
    public final ColorSchemeKeyTokens getActiveLabelTextColor() {
        return f44868a;
    }

    @NotNull
    public final ColorSchemeKeyTokens getContainerColor() {
        return f44869b;
    }

    /* JADX INFO: renamed from: getContainerElevation-D9Ej5fM, reason: not valid java name */
    public final float m6587getContainerElevationD9Ej5fM() {
        return f44870c;
    }

    /* JADX INFO: renamed from: getContainerHeight-D9Ej5fM, reason: not valid java name */
    public final float m6588getContainerHeightD9Ej5fM() {
        return f44871d;
    }

    @NotNull
    public final ShapeKeyTokens getContainerShape() {
        return f44872e;
    }

    @NotNull
    public final ColorSchemeKeyTokens getDividerColor() {
        return f44873f;
    }

    /* JADX INFO: renamed from: getDividerHeight-D9Ej5fM, reason: not valid java name */
    public final float m6589getDividerHeightD9Ej5fM() {
        return f44874g;
    }

    @NotNull
    public final ColorSchemeKeyTokens getFocusIconColor() {
        return f44881n;
    }

    @NotNull
    public final ColorSchemeKeyTokens getFocusLabelTextColor() {
        return f44875h;
    }

    @NotNull
    public final ColorSchemeKeyTokens getHoverIconColor() {
        return f44882o;
    }

    @NotNull
    public final ColorSchemeKeyTokens getHoverLabelTextColor() {
        return f44876i;
    }

    /* JADX INFO: renamed from: getIconSize-D9Ej5fM, reason: not valid java name */
    public final float m6590getIconSizeD9Ej5fM() {
        return f44883p;
    }

    @NotNull
    public final ColorSchemeKeyTokens getInactiveIconColor() {
        return f44884q;
    }

    @NotNull
    public final ColorSchemeKeyTokens getInactiveLabelTextColor() {
        return f44877j;
    }

    @NotNull
    public final TypographyKeyTokens getLabelTextFont() {
        return f44878k;
    }

    @NotNull
    public final ColorSchemeKeyTokens getPressedIconColor() {
        return f44885r;
    }

    @NotNull
    public final ColorSchemeKeyTokens getPressedLabelTextColor() {
        return f44879l;
    }
}
