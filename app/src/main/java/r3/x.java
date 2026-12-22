package r3;

import androidx.compose.material3.tokens.ColorSchemeKeyTokens;
import androidx.compose.material3.tokens.ShapeKeyTokens;
import androidx.compose.material3.tokens.TypographyKeyTokens;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class x {
    public static final int $stable = 0;
    public static final float DisabledContainerOpacity = 0.12f;
    public static final float DisabledIconOpacity = 0.38f;
    public static final float DisabledLabelTextOpacity = 0.38f;

    @NotNull
    public static final x INSTANCE = new x();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44847a = ColorSchemeKeyTokens.SecondaryContainer;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f44848b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f44849c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ShapeKeyTokens f44850d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44851e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final float f44852f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44853g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final float f44854h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44855i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final float f44856j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44857k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44858l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final TypographyKeyTokens f44859m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final float f44860n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44861o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44862p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44863q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44864r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44865s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final float f44866t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44867u;

    static {
        m mVar = m.INSTANCE;
        f44848b = mVar.m6369getLevel0D9Ej5fM();
        f44849c = o4.i.m5602constructorimpl((float) 40.0d);
        f44850d = ShapeKeyTokens.CornerFull;
        ColorSchemeKeyTokens colorSchemeKeyTokens = ColorSchemeKeyTokens.OnSurface;
        f44851e = colorSchemeKeyTokens;
        f44852f = mVar.m6369getLevel0D9Ej5fM();
        f44853g = colorSchemeKeyTokens;
        f44854h = mVar.m6369getLevel0D9Ej5fM();
        ColorSchemeKeyTokens colorSchemeKeyTokens2 = ColorSchemeKeyTokens.OnSecondaryContainer;
        f44855i = colorSchemeKeyTokens2;
        f44856j = mVar.m6370getLevel1D9Ej5fM();
        f44857k = colorSchemeKeyTokens2;
        f44858l = colorSchemeKeyTokens2;
        f44859m = TypographyKeyTokens.LabelLarge;
        f44860n = mVar.m6369getLevel0D9Ej5fM();
        f44861o = colorSchemeKeyTokens2;
        f44862p = colorSchemeKeyTokens;
        f44863q = colorSchemeKeyTokens2;
        f44864r = colorSchemeKeyTokens2;
        f44865s = colorSchemeKeyTokens2;
        f44866t = o4.i.m5602constructorimpl((float) 18.0d);
        f44867u = colorSchemeKeyTokens2;
    }

    @NotNull
    public final ColorSchemeKeyTokens getContainerColor() {
        return f44847a;
    }

    /* JADX INFO: renamed from: getContainerElevation-D9Ej5fM, reason: not valid java name */
    public final float m6580getContainerElevationD9Ej5fM() {
        return f44848b;
    }

    /* JADX INFO: renamed from: getContainerHeight-D9Ej5fM, reason: not valid java name */
    public final float m6581getContainerHeightD9Ej5fM() {
        return f44849c;
    }

    @NotNull
    public final ShapeKeyTokens getContainerShape() {
        return f44850d;
    }

    @NotNull
    public final ColorSchemeKeyTokens getDisabledContainerColor() {
        return f44851e;
    }

    /* JADX INFO: renamed from: getDisabledContainerElevation-D9Ej5fM, reason: not valid java name */
    public final float m6582getDisabledContainerElevationD9Ej5fM() {
        return f44852f;
    }

    @NotNull
    public final ColorSchemeKeyTokens getDisabledIconColor() {
        return f44862p;
    }

    @NotNull
    public final ColorSchemeKeyTokens getDisabledLabelTextColor() {
        return f44853g;
    }

    /* JADX INFO: renamed from: getFocusContainerElevation-D9Ej5fM, reason: not valid java name */
    public final float m6583getFocusContainerElevationD9Ej5fM() {
        return f44854h;
    }

    @NotNull
    public final ColorSchemeKeyTokens getFocusIconColor() {
        return f44863q;
    }

    @NotNull
    public final ColorSchemeKeyTokens getFocusLabelTextColor() {
        return f44855i;
    }

    /* JADX INFO: renamed from: getHoverContainerElevation-D9Ej5fM, reason: not valid java name */
    public final float m6584getHoverContainerElevationD9Ej5fM() {
        return f44856j;
    }

    @NotNull
    public final ColorSchemeKeyTokens getHoverIconColor() {
        return f44864r;
    }

    @NotNull
    public final ColorSchemeKeyTokens getHoverLabelTextColor() {
        return f44857k;
    }

    @NotNull
    public final ColorSchemeKeyTokens getIconColor() {
        return f44865s;
    }

    /* JADX INFO: renamed from: getIconSize-D9Ej5fM, reason: not valid java name */
    public final float m6585getIconSizeD9Ej5fM() {
        return f44866t;
    }

    @NotNull
    public final ColorSchemeKeyTokens getLabelTextColor() {
        return f44858l;
    }

    @NotNull
    public final TypographyKeyTokens getLabelTextFont() {
        return f44859m;
    }

    /* JADX INFO: renamed from: getPressedContainerElevation-D9Ej5fM, reason: not valid java name */
    public final float m6586getPressedContainerElevationD9Ej5fM() {
        return f44860n;
    }

    @NotNull
    public final ColorSchemeKeyTokens getPressedIconColor() {
        return f44867u;
    }

    @NotNull
    public final ColorSchemeKeyTokens getPressedLabelTextColor() {
        return f44861o;
    }
}
