package r3;

import androidx.compose.material3.tokens.ColorSchemeKeyTokens;
import androidx.compose.material3.tokens.ShapeKeyTokens;
import androidx.compose.material3.tokens.TypographyKeyTokens;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class k1 {
    public static final int $stable = 0;

    @NotNull
    public static final k1 INSTANCE = new k1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44280a = ColorSchemeKeyTokens.Surface;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f44281b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f44282c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ShapeKeyTokens f44283d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44284e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44285f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final TypographyKeyTokens f44286g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44287h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final float f44288i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final float f44289j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44290k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final float f44291l;

    static {
        m mVar = m.INSTANCE;
        f44281b = mVar.m6369getLevel0D9Ej5fM();
        f44282c = o4.i.m5602constructorimpl((float) 64.0d);
        f44283d = ShapeKeyTokens.CornerNone;
        f44284e = ColorSchemeKeyTokens.SurfaceTint;
        ColorSchemeKeyTokens colorSchemeKeyTokens = ColorSchemeKeyTokens.OnSurface;
        f44285f = colorSchemeKeyTokens;
        f44286g = TypographyKeyTokens.TitleLarge;
        f44287h = colorSchemeKeyTokens;
        float f10 = (float) 24.0d;
        f44288i = o4.i.m5602constructorimpl(f10);
        f44289j = mVar.m6371getLevel2D9Ej5fM();
        f44290k = ColorSchemeKeyTokens.OnSurfaceVariant;
        f44291l = o4.i.m5602constructorimpl(f10);
    }

    @NotNull
    public final ColorSchemeKeyTokens getContainerColor() {
        return f44280a;
    }

    /* JADX INFO: renamed from: getContainerElevation-D9Ej5fM, reason: not valid java name */
    public final float m6304getContainerElevationD9Ej5fM() {
        return f44281b;
    }

    /* JADX INFO: renamed from: getContainerHeight-D9Ej5fM, reason: not valid java name */
    public final float m6305getContainerHeightD9Ej5fM() {
        return f44282c;
    }

    @NotNull
    public final ShapeKeyTokens getContainerShape() {
        return f44283d;
    }

    @NotNull
    public final ColorSchemeKeyTokens getContainerSurfaceTintLayerColor() {
        return f44284e;
    }

    @NotNull
    public final ColorSchemeKeyTokens getHeadlineColor() {
        return f44285f;
    }

    @NotNull
    public final TypographyKeyTokens getHeadlineFont() {
        return f44286g;
    }

    @NotNull
    public final ColorSchemeKeyTokens getLeadingIconColor() {
        return f44287h;
    }

    /* JADX INFO: renamed from: getLeadingIconSize-D9Ej5fM, reason: not valid java name */
    public final float m6306getLeadingIconSizeD9Ej5fM() {
        return f44288i;
    }

    /* JADX INFO: renamed from: getOnScrollContainerElevation-D9Ej5fM, reason: not valid java name */
    public final float m6307getOnScrollContainerElevationD9Ej5fM() {
        return f44289j;
    }

    @NotNull
    public final ColorSchemeKeyTokens getTrailingIconColor() {
        return f44290k;
    }

    /* JADX INFO: renamed from: getTrailingIconSize-D9Ej5fM, reason: not valid java name */
    public final float m6308getTrailingIconSizeD9Ej5fM() {
        return f44291l;
    }
}
