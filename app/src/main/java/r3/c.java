package r3;

import androidx.compose.material3.tokens.ColorSchemeKeyTokens;
import androidx.compose.material3.tokens.ShapeKeyTokens;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    public static final int $stable = 0;

    @NotNull
    public static final c INSTANCE = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f43716a = ColorSchemeKeyTokens.Surface;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f43717b = m.INSTANCE.m6371getLevel2D9Ej5fM();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f43718c = o4.i.m5602constructorimpl((float) 80.0d);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ShapeKeyTokens f43719d = ShapeKeyTokens.CornerNone;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f43720e = ColorSchemeKeyTokens.SurfaceTint;

    @NotNull
    public final ColorSchemeKeyTokens getContainerColor() {
        return f43716a;
    }

    /* JADX INFO: renamed from: getContainerElevation-D9Ej5fM, reason: not valid java name */
    public final float m6047getContainerElevationD9Ej5fM() {
        return f43717b;
    }

    /* JADX INFO: renamed from: getContainerHeight-D9Ej5fM, reason: not valid java name */
    public final float m6048getContainerHeightD9Ej5fM() {
        return f43718c;
    }

    @NotNull
    public final ShapeKeyTokens getContainerShape() {
        return f43719d;
    }

    @NotNull
    public final ColorSchemeKeyTokens getContainerSurfaceTintLayerColor() {
        return f43720e;
    }
}
