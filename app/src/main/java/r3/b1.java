package r3;

import androidx.compose.material3.tokens.ColorSchemeKeyTokens;
import androidx.compose.material3.tokens.ShapeKeyTokens;
import androidx.compose.material3.tokens.TypographyKeyTokens;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class b1 {
    public static final int $stable = 0;

    @NotNull
    public static final b1 INSTANCE = new b1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f43699a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f43700b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f43701c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final TypographyKeyTokens f43702d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f43703e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f43704f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final float f43705g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ShapeKeyTokens f43706h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f43707i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f43708j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f43709k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f43710l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final float f43711m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f43712n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final TypographyKeyTokens f43713o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final float f43714p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final float f43715q;

    static {
        ColorSchemeKeyTokens colorSchemeKeyTokens = ColorSchemeKeyTokens.InversePrimary;
        f43699a = colorSchemeKeyTokens;
        f43700b = colorSchemeKeyTokens;
        f43701c = colorSchemeKeyTokens;
        f43702d = TypographyKeyTokens.LabelLarge;
        f43703e = colorSchemeKeyTokens;
        f43704f = ColorSchemeKeyTokens.InverseSurface;
        f43705g = m.INSTANCE.m6372getLevel3D9Ej5fM();
        f43706h = ShapeKeyTokens.CornerExtraSmall;
        ColorSchemeKeyTokens colorSchemeKeyTokens2 = ColorSchemeKeyTokens.InverseOnSurface;
        f43707i = colorSchemeKeyTokens2;
        f43708j = colorSchemeKeyTokens2;
        f43709k = colorSchemeKeyTokens2;
        f43710l = colorSchemeKeyTokens2;
        f43711m = o4.i.m5602constructorimpl((float) 24.0d);
        f43712n = colorSchemeKeyTokens2;
        f43713o = TypographyKeyTokens.BodyMedium;
        f43714p = o4.i.m5602constructorimpl((float) 48.0d);
        f43715q = o4.i.m5602constructorimpl((float) 68.0d);
    }

    @NotNull
    public final ColorSchemeKeyTokens getActionFocusLabelTextColor() {
        return f43699a;
    }

    @NotNull
    public final ColorSchemeKeyTokens getActionHoverLabelTextColor() {
        return f43700b;
    }

    @NotNull
    public final ColorSchemeKeyTokens getActionLabelTextColor() {
        return f43701c;
    }

    @NotNull
    public final TypographyKeyTokens getActionLabelTextFont() {
        return f43702d;
    }

    @NotNull
    public final ColorSchemeKeyTokens getActionPressedLabelTextColor() {
        return f43703e;
    }

    @NotNull
    public final ColorSchemeKeyTokens getContainerColor() {
        return f43704f;
    }

    /* JADX INFO: renamed from: getContainerElevation-D9Ej5fM, reason: not valid java name */
    public final float m6043getContainerElevationD9Ej5fM() {
        return f43705g;
    }

    @NotNull
    public final ShapeKeyTokens getContainerShape() {
        return f43706h;
    }

    @NotNull
    public final ColorSchemeKeyTokens getFocusIconColor() {
        return f43708j;
    }

    @NotNull
    public final ColorSchemeKeyTokens getHoverIconColor() {
        return f43709k;
    }

    @NotNull
    public final ColorSchemeKeyTokens getIconColor() {
        return f43707i;
    }

    /* JADX INFO: renamed from: getIconSize-D9Ej5fM, reason: not valid java name */
    public final float m6044getIconSizeD9Ej5fM() {
        return f43711m;
    }

    @NotNull
    public final ColorSchemeKeyTokens getPressedIconColor() {
        return f43710l;
    }

    /* JADX INFO: renamed from: getSingleLineContainerHeight-D9Ej5fM, reason: not valid java name */
    public final float m6045getSingleLineContainerHeightD9Ej5fM() {
        return f43714p;
    }

    @NotNull
    public final ColorSchemeKeyTokens getSupportingTextColor() {
        return f43712n;
    }

    @NotNull
    public final TypographyKeyTokens getSupportingTextFont() {
        return f43713o;
    }

    /* JADX INFO: renamed from: getTwoLinesContainerHeight-D9Ej5fM, reason: not valid java name */
    public final float m6046getTwoLinesContainerHeightD9Ej5fM() {
        return f43715q;
    }
}
