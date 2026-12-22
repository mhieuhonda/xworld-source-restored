package r3;

import androidx.compose.material3.tokens.ColorSchemeKeyTokens;
import androidx.compose.material3.tokens.ShapeKeyTokens;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class m0 {
    public static final int $stable = 0;
    public static final float DisabledOpacity = 0.38f;
    public static final float DisabledSelectedContainerOpacity = 0.12f;
    public static final float DisabledUnselectedOutlineOpacity = 0.12f;

    @NotNull
    public static final m0 INSTANCE = new m0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ShapeKeyTokens f44380a = ShapeKeyTokens.CornerFull;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f44381b = o4.i.m5602constructorimpl((float) 40.0d);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44382c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44383d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44384e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final float f44385f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44386g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44387h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44388i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44389j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44390k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44391l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44392m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44393n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44394o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final float f44395p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44396q;

    static {
        ColorSchemeKeyTokens colorSchemeKeyTokens = ColorSchemeKeyTokens.OnSurface;
        f44382c = colorSchemeKeyTokens;
        f44383d = colorSchemeKeyTokens;
        f44384e = colorSchemeKeyTokens;
        f44385f = o4.i.m5602constructorimpl((float) 24.0d);
        f44386g = ColorSchemeKeyTokens.InverseSurface;
        ColorSchemeKeyTokens colorSchemeKeyTokens2 = ColorSchemeKeyTokens.InverseOnSurface;
        f44387h = colorSchemeKeyTokens2;
        f44388i = colorSchemeKeyTokens2;
        f44389j = colorSchemeKeyTokens2;
        f44390k = colorSchemeKeyTokens2;
        ColorSchemeKeyTokens colorSchemeKeyTokens3 = ColorSchemeKeyTokens.OnSurfaceVariant;
        f44391l = colorSchemeKeyTokens3;
        f44392m = colorSchemeKeyTokens3;
        f44393n = colorSchemeKeyTokens3;
        f44394o = ColorSchemeKeyTokens.Outline;
        f44395p = o4.i.m5602constructorimpl((float) 1.0d);
        f44396q = colorSchemeKeyTokens;
    }

    @NotNull
    public final ShapeKeyTokens getContainerShape() {
        return f44380a;
    }

    /* JADX INFO: renamed from: getContainerSize-D9Ej5fM, reason: not valid java name */
    public final float m6375getContainerSizeD9Ej5fM() {
        return f44381b;
    }

    @NotNull
    public final ColorSchemeKeyTokens getDisabledColor() {
        return f44382c;
    }

    @NotNull
    public final ColorSchemeKeyTokens getDisabledSelectedContainerColor() {
        return f44383d;
    }

    @NotNull
    public final ColorSchemeKeyTokens getDisabledUnselectedOutlineColor() {
        return f44384e;
    }

    @NotNull
    public final ColorSchemeKeyTokens getSelectedColor() {
        return f44389j;
    }

    @NotNull
    public final ColorSchemeKeyTokens getSelectedContainerColor() {
        return f44386g;
    }

    @NotNull
    public final ColorSchemeKeyTokens getSelectedFocusColor() {
        return f44387h;
    }

    @NotNull
    public final ColorSchemeKeyTokens getSelectedHoverColor() {
        return f44388i;
    }

    @NotNull
    public final ColorSchemeKeyTokens getSelectedPressedColor() {
        return f44390k;
    }

    /* JADX INFO: renamed from: getSize-D9Ej5fM, reason: not valid java name */
    public final float m6376getSizeD9Ej5fM() {
        return f44385f;
    }

    @NotNull
    public final ColorSchemeKeyTokens getUnselectedColor() {
        return f44393n;
    }

    @NotNull
    public final ColorSchemeKeyTokens getUnselectedFocusColor() {
        return f44391l;
    }

    @NotNull
    public final ColorSchemeKeyTokens getUnselectedHoverColor() {
        return f44392m;
    }

    @NotNull
    public final ColorSchemeKeyTokens getUnselectedOutlineColor() {
        return f44394o;
    }

    /* JADX INFO: renamed from: getUnselectedOutlineWidth-D9Ej5fM, reason: not valid java name */
    public final float m6377getUnselectedOutlineWidthD9Ej5fM() {
        return f44395p;
    }

    @NotNull
    public final ColorSchemeKeyTokens getUnselectedPressedColor() {
        return f44396q;
    }
}
