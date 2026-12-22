package r3;

import androidx.compose.material3.tokens.ColorSchemeKeyTokens;
import androidx.compose.material3.tokens.ShapeKeyTokens;
import androidx.compose.material3.tokens.TypographyKeyTokens;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class j1 {
    public static final int $stable = 0;

    @NotNull
    public static final j1 INSTANCE = new j1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ShapeKeyTokens f44224a = ShapeKeyTokens.CornerFull;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f44225b = o4.i.m5602constructorimpl((float) 30.0d);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44226c = ColorSchemeKeyTokens.Surface;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f44227d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float f44228e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ShapeKeyTokens f44229f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44230g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44231h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final TypographyKeyTokens f44232i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44233j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final float f44234k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final float f44235l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44236m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final float f44237n;

    static {
        m mVar = m.INSTANCE;
        f44227d = mVar.m6369getLevel0D9Ej5fM();
        f44228e = o4.i.m5602constructorimpl((float) 64.0d);
        f44229f = ShapeKeyTokens.CornerNone;
        f44230g = ColorSchemeKeyTokens.SurfaceTint;
        ColorSchemeKeyTokens colorSchemeKeyTokens = ColorSchemeKeyTokens.OnSurface;
        f44231h = colorSchemeKeyTokens;
        f44232i = TypographyKeyTokens.TitleLarge;
        f44233j = colorSchemeKeyTokens;
        float f10 = (float) 24.0d;
        f44234k = o4.i.m5602constructorimpl(f10);
        f44235l = mVar.m6371getLevel2D9Ej5fM();
        f44236m = ColorSchemeKeyTokens.OnSurfaceVariant;
        f44237n = o4.i.m5602constructorimpl(f10);
    }

    @NotNull
    public final ShapeKeyTokens getAvatarShape() {
        return f44224a;
    }

    /* JADX INFO: renamed from: getAvatarSize-D9Ej5fM, reason: not valid java name */
    public final float m6288getAvatarSizeD9Ej5fM() {
        return f44225b;
    }

    @NotNull
    public final ColorSchemeKeyTokens getContainerColor() {
        return f44226c;
    }

    /* JADX INFO: renamed from: getContainerElevation-D9Ej5fM, reason: not valid java name */
    public final float m6289getContainerElevationD9Ej5fM() {
        return f44227d;
    }

    /* JADX INFO: renamed from: getContainerHeight-D9Ej5fM, reason: not valid java name */
    public final float m6290getContainerHeightD9Ej5fM() {
        return f44228e;
    }

    @NotNull
    public final ShapeKeyTokens getContainerShape() {
        return f44229f;
    }

    @NotNull
    public final ColorSchemeKeyTokens getContainerSurfaceTintLayerColor() {
        return f44230g;
    }

    @NotNull
    public final ColorSchemeKeyTokens getHeadlineColor() {
        return f44231h;
    }

    @NotNull
    public final TypographyKeyTokens getHeadlineFont() {
        return f44232i;
    }

    @NotNull
    public final ColorSchemeKeyTokens getLeadingIconColor() {
        return f44233j;
    }

    /* JADX INFO: renamed from: getLeadingIconSize-D9Ej5fM, reason: not valid java name */
    public final float m6291getLeadingIconSizeD9Ej5fM() {
        return f44234k;
    }

    /* JADX INFO: renamed from: getOnScrollContainerElevation-D9Ej5fM, reason: not valid java name */
    public final float m6292getOnScrollContainerElevationD9Ej5fM() {
        return f44235l;
    }

    @NotNull
    public final ColorSchemeKeyTokens getTrailingIconColor() {
        return f44236m;
    }

    /* JADX INFO: renamed from: getTrailingIconSize-D9Ej5fM, reason: not valid java name */
    public final float m6293getTrailingIconSizeD9Ej5fM() {
        return f44237n;
    }
}
