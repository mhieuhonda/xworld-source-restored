package r3;

import androidx.compose.material3.tokens.ColorSchemeKeyTokens;
import androidx.compose.material3.tokens.ShapeKeyTokens;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class u {
    public static final int $stable = 0;
    public static final float DisabledContainerOpacity = 0.38f;

    @NotNull
    public static final u INSTANCE = new u();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44748a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f44749b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ShapeKeyTokens f44750c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44751d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float f44752e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final float f44753f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final float f44754g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final float f44755h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44756i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final float f44757j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final float f44758k;

    static {
        ColorSchemeKeyTokens colorSchemeKeyTokens = ColorSchemeKeyTokens.SurfaceVariant;
        f44748a = colorSchemeKeyTokens;
        m mVar = m.INSTANCE;
        f44749b = mVar.m6369getLevel0D9Ej5fM();
        f44750c = ShapeKeyTokens.CornerMedium;
        f44751d = colorSchemeKeyTokens;
        f44752e = mVar.m6369getLevel0D9Ej5fM();
        f44753f = mVar.m6372getLevel3D9Ej5fM();
        f44754g = mVar.m6369getLevel0D9Ej5fM();
        f44755h = mVar.m6370getLevel1D9Ej5fM();
        f44756i = ColorSchemeKeyTokens.Primary;
        f44757j = o4.i.m5602constructorimpl((float) 24.0d);
        f44758k = mVar.m6369getLevel0D9Ej5fM();
    }

    @NotNull
    public final ColorSchemeKeyTokens getContainerColor() {
        return f44748a;
    }

    /* JADX INFO: renamed from: getContainerElevation-D9Ej5fM, reason: not valid java name */
    public final float m6558getContainerElevationD9Ej5fM() {
        return f44749b;
    }

    @NotNull
    public final ShapeKeyTokens getContainerShape() {
        return f44750c;
    }

    @NotNull
    public final ColorSchemeKeyTokens getDisabledContainerColor() {
        return f44751d;
    }

    /* JADX INFO: renamed from: getDisabledContainerElevation-D9Ej5fM, reason: not valid java name */
    public final float m6559getDisabledContainerElevationD9Ej5fM() {
        return f44752e;
    }

    /* JADX INFO: renamed from: getDraggedContainerElevation-D9Ej5fM, reason: not valid java name */
    public final float m6560getDraggedContainerElevationD9Ej5fM() {
        return f44753f;
    }

    /* JADX INFO: renamed from: getFocusContainerElevation-D9Ej5fM, reason: not valid java name */
    public final float m6561getFocusContainerElevationD9Ej5fM() {
        return f44754g;
    }

    /* JADX INFO: renamed from: getHoverContainerElevation-D9Ej5fM, reason: not valid java name */
    public final float m6562getHoverContainerElevationD9Ej5fM() {
        return f44755h;
    }

    @NotNull
    public final ColorSchemeKeyTokens getIconColor() {
        return f44756i;
    }

    /* JADX INFO: renamed from: getIconSize-D9Ej5fM, reason: not valid java name */
    public final float m6563getIconSizeD9Ej5fM() {
        return f44757j;
    }

    /* JADX INFO: renamed from: getPressedContainerElevation-D9Ej5fM, reason: not valid java name */
    public final float m6564getPressedContainerElevationD9Ej5fM() {
        return f44758k;
    }
}
