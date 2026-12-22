package r3;

import androidx.compose.material3.tokens.ColorSchemeKeyTokens;
import androidx.compose.material3.tokens.ShapeKeyTokens;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class z0 {
    public static final int $stable = 0;
    public static final float DockedDragHandleOpacity = 0.4f;

    @NotNull
    public static final z0 INSTANCE = new z0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44956a = ColorSchemeKeyTokens.Surface;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ShapeKeyTokens f44957b = ShapeKeyTokens.CornerExtraLargeTop;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44958c = ColorSchemeKeyTokens.SurfaceTint;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44959d = ColorSchemeKeyTokens.OnSurfaceVariant;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float f44960e = o4.i.m5602constructorimpl((float) 4.0d);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final float f44961f = o4.i.m5602constructorimpl((float) 32.0d);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ShapeKeyTokens f44962g = ShapeKeyTokens.CornerNone;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final float f44963h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final float f44964i;

    static {
        m mVar = m.INSTANCE;
        f44963h = mVar.m6370getLevel1D9Ej5fM();
        f44964i = mVar.m6370getLevel1D9Ej5fM();
    }

    @NotNull
    public final ColorSchemeKeyTokens getDockedContainerColor() {
        return f44956a;
    }

    @NotNull
    public final ShapeKeyTokens getDockedContainerShape() {
        return f44957b;
    }

    @NotNull
    public final ColorSchemeKeyTokens getDockedContainerSurfaceTintLayerColor() {
        return f44958c;
    }

    @NotNull
    public final ColorSchemeKeyTokens getDockedDragHandleColor() {
        return f44959d;
    }

    /* JADX INFO: renamed from: getDockedDragHandleHeight-D9Ej5fM, reason: not valid java name */
    public final float m6610getDockedDragHandleHeightD9Ej5fM() {
        return f44960e;
    }

    /* JADX INFO: renamed from: getDockedDragHandleWidth-D9Ej5fM, reason: not valid java name */
    public final float m6611getDockedDragHandleWidthD9Ej5fM() {
        return f44961f;
    }

    @NotNull
    public final ShapeKeyTokens getDockedMinimizedContainerShape() {
        return f44962g;
    }

    /* JADX INFO: renamed from: getDockedModalContainerElevation-D9Ej5fM, reason: not valid java name */
    public final float m6612getDockedModalContainerElevationD9Ej5fM() {
        return f44963h;
    }

    /* JADX INFO: renamed from: getDockedStandardContainerElevation-D9Ej5fM, reason: not valid java name */
    public final float m6613getDockedStandardContainerElevationD9Ej5fM() {
        return f44964i;
    }
}
