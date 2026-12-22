package r3;

import androidx.compose.material3.tokens.ColorSchemeKeyTokens;
import androidx.compose.material3.tokens.ShapeKeyTokens;
import androidx.compose.material3.tokens.TypographyKeyTokens;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class v0 {
    public static final int $stable = 0;

    @NotNull
    public static final v0 INSTANCE = new v0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ShapeKeyTokens f44780a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f44781b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44782c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f44783d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float f44784e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ShapeKeyTokens f44785f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44786g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44787h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44788i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final TypographyKeyTokens f44789j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44790k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44791l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44792m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final TypographyKeyTokens f44793n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44794o;

    static {
        ShapeKeyTokens shapeKeyTokens = ShapeKeyTokens.CornerFull;
        f44780a = shapeKeyTokens;
        f44781b = o4.i.m5602constructorimpl((float) 30.0d);
        f44782c = ColorSchemeKeyTokens.Surface;
        f44783d = m.INSTANCE.m6372getLevel3D9Ej5fM();
        f44784e = o4.i.m5602constructorimpl((float) 56.0d);
        f44785f = shapeKeyTokens;
        f44786g = ColorSchemeKeyTokens.SurfaceTint;
        ColorSchemeKeyTokens colorSchemeKeyTokens = ColorSchemeKeyTokens.OnSurfaceVariant;
        f44787h = colorSchemeKeyTokens;
        ColorSchemeKeyTokens colorSchemeKeyTokens2 = ColorSchemeKeyTokens.OnSurface;
        f44788i = colorSchemeKeyTokens2;
        TypographyKeyTokens typographyKeyTokens = TypographyKeyTokens.BodyLarge;
        f44789j = typographyKeyTokens;
        f44790k = colorSchemeKeyTokens2;
        f44791l = colorSchemeKeyTokens;
        f44792m = colorSchemeKeyTokens;
        f44793n = typographyKeyTokens;
        f44794o = colorSchemeKeyTokens;
    }

    @NotNull
    public final ShapeKeyTokens getAvatarShape() {
        return f44780a;
    }

    /* JADX INFO: renamed from: getAvatarSize-D9Ej5fM, reason: not valid java name */
    public final float m6567getAvatarSizeD9Ej5fM() {
        return f44781b;
    }

    @NotNull
    public final ColorSchemeKeyTokens getContainerColor() {
        return f44782c;
    }

    /* JADX INFO: renamed from: getContainerElevation-D9Ej5fM, reason: not valid java name */
    public final float m6568getContainerElevationD9Ej5fM() {
        return f44783d;
    }

    /* JADX INFO: renamed from: getContainerHeight-D9Ej5fM, reason: not valid java name */
    public final float m6569getContainerHeightD9Ej5fM() {
        return f44784e;
    }

    @NotNull
    public final ShapeKeyTokens getContainerShape() {
        return f44785f;
    }

    @NotNull
    public final ColorSchemeKeyTokens getContainerSurfaceTintLayerColor() {
        return f44786g;
    }

    @NotNull
    public final ColorSchemeKeyTokens getHoverSupportingTextColor() {
        return f44787h;
    }

    @NotNull
    public final ColorSchemeKeyTokens getInputTextColor() {
        return f44788i;
    }

    @NotNull
    public final TypographyKeyTokens getInputTextFont() {
        return f44789j;
    }

    @NotNull
    public final ColorSchemeKeyTokens getLeadingIconColor() {
        return f44790k;
    }

    @NotNull
    public final ColorSchemeKeyTokens getPressedSupportingTextColor() {
        return f44791l;
    }

    @NotNull
    public final ColorSchemeKeyTokens getSupportingTextColor() {
        return f44792m;
    }

    @NotNull
    public final TypographyKeyTokens getSupportingTextFont() {
        return f44793n;
    }

    @NotNull
    public final ColorSchemeKeyTokens getTrailingIconColor() {
        return f44794o;
    }
}
