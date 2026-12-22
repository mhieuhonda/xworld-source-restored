package r3;

import androidx.compose.material3.tokens.ColorSchemeKeyTokens;
import androidx.compose.material3.tokens.ShapeKeyTokens;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class l {
    public static final int $stable = 0;
    public static final float DisabledContainerOpacity = 0.38f;

    @NotNull
    public static final l INSTANCE = new l();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44292a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f44293b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ShapeKeyTokens f44294c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44295d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44296e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final float f44297f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final float f44298g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final float f44299h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final float f44300i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44301j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final float f44302k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final float f44303l;

    static {
        ColorSchemeKeyTokens colorSchemeKeyTokens = ColorSchemeKeyTokens.Surface;
        f44292a = colorSchemeKeyTokens;
        m mVar = m.INSTANCE;
        f44293b = mVar.m6370getLevel1D9Ej5fM();
        f44294c = ShapeKeyTokens.CornerMedium;
        f44295d = ColorSchemeKeyTokens.SurfaceTint;
        f44296e = colorSchemeKeyTokens;
        f44297f = mVar.m6370getLevel1D9Ej5fM();
        f44298g = mVar.m6373getLevel4D9Ej5fM();
        f44299h = mVar.m6370getLevel1D9Ej5fM();
        f44300i = mVar.m6371getLevel2D9Ej5fM();
        f44301j = ColorSchemeKeyTokens.Primary;
        f44302k = o4.i.m5602constructorimpl((float) 24.0d);
        f44303l = mVar.m6370getLevel1D9Ej5fM();
    }

    @NotNull
    public final ColorSchemeKeyTokens getContainerColor() {
        return f44292a;
    }

    /* JADX INFO: renamed from: getContainerElevation-D9Ej5fM, reason: not valid java name */
    public final float m6309getContainerElevationD9Ej5fM() {
        return f44293b;
    }

    @NotNull
    public final ShapeKeyTokens getContainerShape() {
        return f44294c;
    }

    @NotNull
    public final ColorSchemeKeyTokens getContainerSurfaceTintLayerColor() {
        return f44295d;
    }

    @NotNull
    public final ColorSchemeKeyTokens getDisabledContainerColor() {
        return f44296e;
    }

    /* JADX INFO: renamed from: getDisabledContainerElevation-D9Ej5fM, reason: not valid java name */
    public final float m6310getDisabledContainerElevationD9Ej5fM() {
        return f44297f;
    }

    /* JADX INFO: renamed from: getDraggedContainerElevation-D9Ej5fM, reason: not valid java name */
    public final float m6311getDraggedContainerElevationD9Ej5fM() {
        return f44298g;
    }

    /* JADX INFO: renamed from: getFocusContainerElevation-D9Ej5fM, reason: not valid java name */
    public final float m6312getFocusContainerElevationD9Ej5fM() {
        return f44299h;
    }

    /* JADX INFO: renamed from: getHoverContainerElevation-D9Ej5fM, reason: not valid java name */
    public final float m6313getHoverContainerElevationD9Ej5fM() {
        return f44300i;
    }

    @NotNull
    public final ColorSchemeKeyTokens getIconColor() {
        return f44301j;
    }

    /* JADX INFO: renamed from: getIconSize-D9Ej5fM, reason: not valid java name */
    public final float m6314getIconSizeD9Ej5fM() {
        return f44302k;
    }

    /* JADX INFO: renamed from: getPressedContainerElevation-D9Ej5fM, reason: not valid java name */
    public final float m6315getPressedContainerElevationD9Ej5fM() {
        return f44303l;
    }
}
