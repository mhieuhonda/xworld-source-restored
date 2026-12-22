package r3;

import androidx.compose.material3.tokens.ColorSchemeKeyTokens;
import androidx.compose.material3.tokens.ShapeKeyTokens;
import androidx.compose.material3.tokens.TypographyKeyTokens;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class t {
    public static final int $stable = 0;
    public static final float DisabledContainerOpacity = 0.12f;
    public static final float DisabledIconOpacity = 0.38f;
    public static final float DisabledLabelTextOpacity = 0.38f;

    @NotNull
    public static final t INSTANCE = new t();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44714a = ColorSchemeKeyTokens.Primary;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f44715b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f44716c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ShapeKeyTokens f44717d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44718e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final float f44719f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44720g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final float f44721h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44722i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final float f44723j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44724k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44725l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final TypographyKeyTokens f44726m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final float f44727n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44728o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44729p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44730q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44731r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44732s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final float f44733t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44734u;

    static {
        m mVar = m.INSTANCE;
        f44715b = mVar.m6369getLevel0D9Ej5fM();
        f44716c = o4.i.m5602constructorimpl((float) 40.0d);
        f44717d = ShapeKeyTokens.CornerFull;
        ColorSchemeKeyTokens colorSchemeKeyTokens = ColorSchemeKeyTokens.OnSurface;
        f44718e = colorSchemeKeyTokens;
        f44719f = mVar.m6369getLevel0D9Ej5fM();
        f44720g = colorSchemeKeyTokens;
        f44721h = mVar.m6369getLevel0D9Ej5fM();
        ColorSchemeKeyTokens colorSchemeKeyTokens2 = ColorSchemeKeyTokens.OnPrimary;
        f44722i = colorSchemeKeyTokens2;
        f44723j = mVar.m6370getLevel1D9Ej5fM();
        f44724k = colorSchemeKeyTokens2;
        f44725l = colorSchemeKeyTokens2;
        f44726m = TypographyKeyTokens.LabelLarge;
        f44727n = mVar.m6369getLevel0D9Ej5fM();
        f44728o = colorSchemeKeyTokens2;
        f44729p = colorSchemeKeyTokens;
        f44730q = colorSchemeKeyTokens2;
        f44731r = colorSchemeKeyTokens2;
        f44732s = colorSchemeKeyTokens2;
        f44733t = o4.i.m5602constructorimpl((float) 18.0d);
        f44734u = colorSchemeKeyTokens2;
    }

    @NotNull
    public final ColorSchemeKeyTokens getContainerColor() {
        return f44714a;
    }

    /* JADX INFO: renamed from: getContainerElevation-D9Ej5fM, reason: not valid java name */
    public final float m6550getContainerElevationD9Ej5fM() {
        return f44715b;
    }

    /* JADX INFO: renamed from: getContainerHeight-D9Ej5fM, reason: not valid java name */
    public final float m6551getContainerHeightD9Ej5fM() {
        return f44716c;
    }

    @NotNull
    public final ShapeKeyTokens getContainerShape() {
        return f44717d;
    }

    @NotNull
    public final ColorSchemeKeyTokens getDisabledContainerColor() {
        return f44718e;
    }

    /* JADX INFO: renamed from: getDisabledContainerElevation-D9Ej5fM, reason: not valid java name */
    public final float m6552getDisabledContainerElevationD9Ej5fM() {
        return f44719f;
    }

    @NotNull
    public final ColorSchemeKeyTokens getDisabledIconColor() {
        return f44729p;
    }

    @NotNull
    public final ColorSchemeKeyTokens getDisabledLabelTextColor() {
        return f44720g;
    }

    /* JADX INFO: renamed from: getFocusContainerElevation-D9Ej5fM, reason: not valid java name */
    public final float m6553getFocusContainerElevationD9Ej5fM() {
        return f44721h;
    }

    @NotNull
    public final ColorSchemeKeyTokens getFocusIconColor() {
        return f44730q;
    }

    @NotNull
    public final ColorSchemeKeyTokens getFocusLabelTextColor() {
        return f44722i;
    }

    /* JADX INFO: renamed from: getHoverContainerElevation-D9Ej5fM, reason: not valid java name */
    public final float m6554getHoverContainerElevationD9Ej5fM() {
        return f44723j;
    }

    @NotNull
    public final ColorSchemeKeyTokens getHoverIconColor() {
        return f44731r;
    }

    @NotNull
    public final ColorSchemeKeyTokens getHoverLabelTextColor() {
        return f44724k;
    }

    @NotNull
    public final ColorSchemeKeyTokens getIconColor() {
        return f44732s;
    }

    /* JADX INFO: renamed from: getIconSize-D9Ej5fM, reason: not valid java name */
    public final float m6555getIconSizeD9Ej5fM() {
        return f44733t;
    }

    @NotNull
    public final ColorSchemeKeyTokens getLabelTextColor() {
        return f44725l;
    }

    @NotNull
    public final TypographyKeyTokens getLabelTextFont() {
        return f44726m;
    }

    /* JADX INFO: renamed from: getPressedContainerElevation-D9Ej5fM, reason: not valid java name */
    public final float m6556getPressedContainerElevationD9Ej5fM() {
        return f44727n;
    }

    @NotNull
    public final ColorSchemeKeyTokens getPressedIconColor() {
        return f44734u;
    }

    @NotNull
    public final ColorSchemeKeyTokens getPressedLabelTextColor() {
        return f44728o;
    }
}
