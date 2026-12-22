package r3;

import androidx.compose.material3.tokens.ColorSchemeKeyTokens;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class s0 {
    public static final int $stable = 0;
    public static final float DisabledSelectedIconOpacity = 0.38f;
    public static final float DisabledUnselectedIconOpacity = 0.38f;

    @NotNull
    public static final s0 INSTANCE = new s0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44702a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44703b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f44704c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44705d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44706e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44707f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44708g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final float f44709h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44710i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44711j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44712k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44713l;

    static {
        ColorSchemeKeyTokens colorSchemeKeyTokens = ColorSchemeKeyTokens.OnSurface;
        f44702a = colorSchemeKeyTokens;
        f44703b = colorSchemeKeyTokens;
        f44704c = o4.i.m5602constructorimpl((float) 20.0d);
        ColorSchemeKeyTokens colorSchemeKeyTokens2 = ColorSchemeKeyTokens.Primary;
        f44705d = colorSchemeKeyTokens2;
        f44706e = colorSchemeKeyTokens2;
        f44707f = colorSchemeKeyTokens2;
        f44708g = colorSchemeKeyTokens2;
        f44709h = o4.i.m5602constructorimpl((float) 40.0d);
        f44710i = colorSchemeKeyTokens;
        f44711j = colorSchemeKeyTokens;
        f44712k = ColorSchemeKeyTokens.OnSurfaceVariant;
        f44713l = colorSchemeKeyTokens;
    }

    @NotNull
    public final ColorSchemeKeyTokens getDisabledSelectedIconColor() {
        return f44702a;
    }

    @NotNull
    public final ColorSchemeKeyTokens getDisabledUnselectedIconColor() {
        return f44703b;
    }

    /* JADX INFO: renamed from: getIconSize-D9Ej5fM, reason: not valid java name */
    public final float m6548getIconSizeD9Ej5fM() {
        return f44704c;
    }

    @NotNull
    public final ColorSchemeKeyTokens getSelectedFocusIconColor() {
        return f44705d;
    }

    @NotNull
    public final ColorSchemeKeyTokens getSelectedHoverIconColor() {
        return f44706e;
    }

    @NotNull
    public final ColorSchemeKeyTokens getSelectedIconColor() {
        return f44707f;
    }

    @NotNull
    public final ColorSchemeKeyTokens getSelectedPressedIconColor() {
        return f44708g;
    }

    /* JADX INFO: renamed from: getStateLayerSize-D9Ej5fM, reason: not valid java name */
    public final float m6549getStateLayerSizeD9Ej5fM() {
        return f44709h;
    }

    @NotNull
    public final ColorSchemeKeyTokens getUnselectedFocusIconColor() {
        return f44710i;
    }

    @NotNull
    public final ColorSchemeKeyTokens getUnselectedHoverIconColor() {
        return f44711j;
    }

    @NotNull
    public final ColorSchemeKeyTokens getUnselectedIconColor() {
        return f44712k;
    }

    @NotNull
    public final ColorSchemeKeyTokens getUnselectedPressedIconColor() {
        return f44713l;
    }
}
