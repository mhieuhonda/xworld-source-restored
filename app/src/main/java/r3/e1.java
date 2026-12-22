package r3;

import androidx.compose.material3.tokens.ColorSchemeKeyTokens;
import androidx.compose.material3.tokens.ShapeKeyTokens;
import androidx.compose.material3.tokens.TypographyKeyTokens;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class e1 {
    public static final int $stable = 0;
    public static final float DisabledIconOpacity = 0.38f;
    public static final float DisabledLabelTextOpacity = 0.38f;

    @NotNull
    public static final e1 INSTANCE = new e1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f43881a = o4.i.m5602constructorimpl((float) 40.0d);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ShapeKeyTokens f43882b = ShapeKeyTokens.CornerFull;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f43883c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f43884d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f43885e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f43886f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final TypographyKeyTokens f43887g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f43888h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f43889i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f43890j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f43891k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f43892l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final float f43893m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f43894n;

    static {
        ColorSchemeKeyTokens colorSchemeKeyTokens = ColorSchemeKeyTokens.OnSurface;
        f43883c = colorSchemeKeyTokens;
        ColorSchemeKeyTokens colorSchemeKeyTokens2 = ColorSchemeKeyTokens.Primary;
        f43884d = colorSchemeKeyTokens2;
        f43885e = colorSchemeKeyTokens2;
        f43886f = colorSchemeKeyTokens2;
        f43887g = TypographyKeyTokens.LabelLarge;
        f43888h = colorSchemeKeyTokens2;
        f43889i = colorSchemeKeyTokens;
        f43890j = colorSchemeKeyTokens2;
        f43891k = colorSchemeKeyTokens2;
        f43892l = colorSchemeKeyTokens2;
        f43893m = o4.i.m5602constructorimpl((float) 18.0d);
        f43894n = colorSchemeKeyTokens2;
    }

    /* JADX INFO: renamed from: getContainerHeight-D9Ej5fM, reason: not valid java name */
    public final float m6114getContainerHeightD9Ej5fM() {
        return f43881a;
    }

    @NotNull
    public final ShapeKeyTokens getContainerShape() {
        return f43882b;
    }

    @NotNull
    public final ColorSchemeKeyTokens getDisabledIconColor() {
        return f43889i;
    }

    @NotNull
    public final ColorSchemeKeyTokens getDisabledLabelTextColor() {
        return f43883c;
    }

    @NotNull
    public final ColorSchemeKeyTokens getFocusIconColor() {
        return f43890j;
    }

    @NotNull
    public final ColorSchemeKeyTokens getFocusLabelTextColor() {
        return f43884d;
    }

    @NotNull
    public final ColorSchemeKeyTokens getHoverIconColor() {
        return f43891k;
    }

    @NotNull
    public final ColorSchemeKeyTokens getHoverLabelTextColor() {
        return f43885e;
    }

    @NotNull
    public final ColorSchemeKeyTokens getIconColor() {
        return f43892l;
    }

    /* JADX INFO: renamed from: getIconSize-D9Ej5fM, reason: not valid java name */
    public final float m6115getIconSizeD9Ej5fM() {
        return f43893m;
    }

    @NotNull
    public final ColorSchemeKeyTokens getLabelTextColor() {
        return f43886f;
    }

    @NotNull
    public final TypographyKeyTokens getLabelTextFont() {
        return f43887g;
    }

    @NotNull
    public final ColorSchemeKeyTokens getPressedIconColor() {
        return f43894n;
    }

    @NotNull
    public final ColorSchemeKeyTokens getPressedLabelTextColor() {
        return f43888h;
    }
}
