package r3;

import androidx.compose.material3.tokens.ColorSchemeKeyTokens;
import androidx.compose.material3.tokens.ShapeKeyTokens;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class c0 {
    public static final int $stable = 0;

    @NotNull
    public static final c0 INSTANCE = new c0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f43721a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f43722b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ShapeKeyTokens f43723c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f43724d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f43725e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f43726f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f43727g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f43728h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final float f43729i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final ShapeKeyTokens f43730j;

    static {
        ColorSchemeKeyTokens colorSchemeKeyTokens = ColorSchemeKeyTokens.Primary;
        f43721a = colorSchemeKeyTokens;
        float f10 = (float) 4.0d;
        f43722b = o4.i.m5602constructorimpl(f10);
        ShapeKeyTokens shapeKeyTokens = ShapeKeyTokens.CornerNone;
        f43723c = shapeKeyTokens;
        f43724d = ColorSchemeKeyTokens.TertiaryContainer;
        f43725e = colorSchemeKeyTokens;
        f43726f = ColorSchemeKeyTokens.Tertiary;
        f43727g = ColorSchemeKeyTokens.PrimaryContainer;
        f43728h = ColorSchemeKeyTokens.SurfaceVariant;
        f43729i = o4.i.m5602constructorimpl(f10);
        f43730j = shapeKeyTokens;
    }

    @NotNull
    public final ColorSchemeKeyTokens getActiveIndicatorColor() {
        return f43721a;
    }

    /* JADX INFO: renamed from: getActiveIndicatorHeight-D9Ej5fM, reason: not valid java name */
    public final float m6049getActiveIndicatorHeightD9Ej5fM() {
        return f43722b;
    }

    @NotNull
    public final ShapeKeyTokens getActiveShape() {
        return f43723c;
    }

    @NotNull
    public final ColorSchemeKeyTokens getFourColorActiveIndicatorFourColor() {
        return f43724d;
    }

    @NotNull
    public final ColorSchemeKeyTokens getFourColorActiveIndicatorOneColor() {
        return f43725e;
    }

    @NotNull
    public final ColorSchemeKeyTokens getFourColorActiveIndicatorThreeColor() {
        return f43726f;
    }

    @NotNull
    public final ColorSchemeKeyTokens getFourColorActiveIndicatorTwoColor() {
        return f43727g;
    }

    @NotNull
    public final ColorSchemeKeyTokens getTrackColor() {
        return f43728h;
    }

    /* JADX INFO: renamed from: getTrackHeight-D9Ej5fM, reason: not valid java name */
    public final float m6050getTrackHeightD9Ej5fM() {
        return f43729i;
    }

    @NotNull
    public final ShapeKeyTokens getTrackShape() {
        return f43730j;
    }
}
