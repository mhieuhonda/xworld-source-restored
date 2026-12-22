package r3;

import androidx.compose.material3.tokens.ColorSchemeKeyTokens;
import androidx.compose.material3.tokens.ShapeKeyTokens;
import androidx.compose.material3.tokens.TypographyKeyTokens;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class t0 {
    public static final int $stable = 0;

    @NotNull
    public static final t0 INSTANCE = new t0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44735a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44736b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44737c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final TypographyKeyTokens f44738d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44739e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44740f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final float f44741g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ShapeKeyTokens f44742h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44743i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44744j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final TypographyKeyTokens f44745k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44746l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final TypographyKeyTokens f44747m;

    static {
        ColorSchemeKeyTokens colorSchemeKeyTokens = ColorSchemeKeyTokens.Primary;
        f44735a = colorSchemeKeyTokens;
        f44736b = colorSchemeKeyTokens;
        f44737c = colorSchemeKeyTokens;
        f44738d = TypographyKeyTokens.LabelLarge;
        f44739e = colorSchemeKeyTokens;
        f44740f = ColorSchemeKeyTokens.Surface;
        f44741g = m.INSTANCE.m6371getLevel2D9Ej5fM();
        f44742h = ShapeKeyTokens.CornerMedium;
        f44743i = ColorSchemeKeyTokens.SurfaceTint;
        ColorSchemeKeyTokens colorSchemeKeyTokens2 = ColorSchemeKeyTokens.OnSurfaceVariant;
        f44744j = colorSchemeKeyTokens2;
        f44745k = TypographyKeyTokens.TitleSmall;
        f44746l = colorSchemeKeyTokens2;
        f44747m = TypographyKeyTokens.BodyMedium;
    }

    @NotNull
    public final ColorSchemeKeyTokens getActionFocusLabelTextColor() {
        return f44735a;
    }

    @NotNull
    public final ColorSchemeKeyTokens getActionHoverLabelTextColor() {
        return f44736b;
    }

    @NotNull
    public final ColorSchemeKeyTokens getActionLabelTextColor() {
        return f44737c;
    }

    @NotNull
    public final TypographyKeyTokens getActionLabelTextFont() {
        return f44738d;
    }

    @NotNull
    public final ColorSchemeKeyTokens getActionPressedLabelTextColor() {
        return f44739e;
    }

    @NotNull
    public final ColorSchemeKeyTokens getContainerColor() {
        return f44740f;
    }

    /* JADX INFO: renamed from: getContainerElevation-D9Ej5fM, reason: not valid java name */
    public final float m6557getContainerElevationD9Ej5fM() {
        return f44741g;
    }

    @NotNull
    public final ShapeKeyTokens getContainerShape() {
        return f44742h;
    }

    @NotNull
    public final ColorSchemeKeyTokens getContainerSurfaceTintLayerColor() {
        return f44743i;
    }

    @NotNull
    public final ColorSchemeKeyTokens getSubheadColor() {
        return f44744j;
    }

    @NotNull
    public final TypographyKeyTokens getSubheadFont() {
        return f44745k;
    }

    @NotNull
    public final ColorSchemeKeyTokens getSupportingTextColor() {
        return f44746l;
    }

    @NotNull
    public final TypographyKeyTokens getSupportingTextFont() {
        return f44747m;
    }
}
