package r3;

import androidx.compose.material3.tokens.ColorSchemeKeyTokens;
import androidx.compose.material3.tokens.ShapeKeyTokens;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class e {
    public static final int $stable = 0;

    @NotNull
    public static final e INSTANCE = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f43849a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ShapeKeyTokens f43850b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f43851c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f43852d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f43853e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f43854f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f43855g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final float f43856h;

    static {
        ColorSchemeKeyTokens colorSchemeKeyTokens = ColorSchemeKeyTokens.Primary;
        f43849a = colorSchemeKeyTokens;
        f43850b = ShapeKeyTokens.CornerNone;
        f43851c = o4.i.m5602constructorimpl((float) 4.0d);
        f43852d = ColorSchemeKeyTokens.TertiaryContainer;
        f43853e = colorSchemeKeyTokens;
        f43854f = ColorSchemeKeyTokens.Tertiary;
        f43855g = ColorSchemeKeyTokens.PrimaryContainer;
        f43856h = o4.i.m5602constructorimpl((float) 48.0d);
    }

    @NotNull
    public final ColorSchemeKeyTokens getActiveIndicatorColor() {
        return f43849a;
    }

    /* JADX INFO: renamed from: getActiveIndicatorWidth-D9Ej5fM, reason: not valid java name */
    public final float m6108getActiveIndicatorWidthD9Ej5fM() {
        return f43851c;
    }

    @NotNull
    public final ShapeKeyTokens getActiveShape() {
        return f43850b;
    }

    @NotNull
    public final ColorSchemeKeyTokens getFourColorActiveIndicatorFourColor() {
        return f43852d;
    }

    @NotNull
    public final ColorSchemeKeyTokens getFourColorActiveIndicatorOneColor() {
        return f43853e;
    }

    @NotNull
    public final ColorSchemeKeyTokens getFourColorActiveIndicatorThreeColor() {
        return f43854f;
    }

    @NotNull
    public final ColorSchemeKeyTokens getFourColorActiveIndicatorTwoColor() {
        return f43855g;
    }

    /* JADX INFO: renamed from: getSize-D9Ej5fM, reason: not valid java name */
    public final float m6109getSizeD9Ej5fM() {
        return f43856h;
    }
}
