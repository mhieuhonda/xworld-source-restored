package r3;

import androidx.compose.material3.tokens.ColorSchemeKeyTokens;
import androidx.compose.material3.tokens.ShapeKeyTokens;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class a0 {
    public static final int $stable = 0;
    public static final float DisabledIconOpacity = 0.38f;

    @NotNull
    public static final a0 INSTANCE = new a0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f43620a = ColorSchemeKeyTokens.OnSurface;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f43621b = o4.i.m5602constructorimpl((float) 24.0d);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f43622c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f43623d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f43624e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f43625f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ShapeKeyTokens f43626g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final float f43627h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f43628i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f43629j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f43630k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f43631l;

    static {
        ColorSchemeKeyTokens colorSchemeKeyTokens = ColorSchemeKeyTokens.Primary;
        f43622c = colorSchemeKeyTokens;
        f43623d = colorSchemeKeyTokens;
        f43624e = colorSchemeKeyTokens;
        f43625f = colorSchemeKeyTokens;
        f43626g = ShapeKeyTokens.CornerFull;
        f43627h = o4.i.m5602constructorimpl((float) 40.0d);
        ColorSchemeKeyTokens colorSchemeKeyTokens2 = ColorSchemeKeyTokens.OnSurfaceVariant;
        f43628i = colorSchemeKeyTokens2;
        f43629j = colorSchemeKeyTokens2;
        f43630k = colorSchemeKeyTokens2;
        f43631l = colorSchemeKeyTokens2;
    }

    @NotNull
    public final ColorSchemeKeyTokens getDisabledIconColor() {
        return f43620a;
    }

    /* JADX INFO: renamed from: getIconSize-D9Ej5fM, reason: not valid java name */
    public final float m6019getIconSizeD9Ej5fM() {
        return f43621b;
    }

    @NotNull
    public final ColorSchemeKeyTokens getSelectedFocusIconColor() {
        return f43622c;
    }

    @NotNull
    public final ColorSchemeKeyTokens getSelectedHoverIconColor() {
        return f43623d;
    }

    @NotNull
    public final ColorSchemeKeyTokens getSelectedIconColor() {
        return f43624e;
    }

    @NotNull
    public final ColorSchemeKeyTokens getSelectedPressedIconColor() {
        return f43625f;
    }

    @NotNull
    public final ShapeKeyTokens getStateLayerShape() {
        return f43626g;
    }

    /* JADX INFO: renamed from: getStateLayerSize-D9Ej5fM, reason: not valid java name */
    public final float m6020getStateLayerSizeD9Ej5fM() {
        return f43627h;
    }

    @NotNull
    public final ColorSchemeKeyTokens getUnselectedFocusIconColor() {
        return f43628i;
    }

    @NotNull
    public final ColorSchemeKeyTokens getUnselectedHoverIconColor() {
        return f43629j;
    }

    @NotNull
    public final ColorSchemeKeyTokens getUnselectedIconColor() {
        return f43630k;
    }

    @NotNull
    public final ColorSchemeKeyTokens getUnselectedPressedIconColor() {
        return f43631l;
    }
}
