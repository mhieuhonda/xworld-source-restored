package r3;

import androidx.compose.material3.tokens.ColorSchemeKeyTokens;
import androidx.compose.material3.tokens.ShapeKeyTokens;
import androidx.compose.material3.tokens.TypographyKeyTokens;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static final int $stable = 0;

    @NotNull
    public static final b INSTANCE = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f43661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f43662b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f43663c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final TypographyKeyTokens f43664d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ShapeKeyTokens f43665e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final float f43666f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ShapeKeyTokens f43667g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final float f43668h;

    static {
        ColorSchemeKeyTokens colorSchemeKeyTokens = ColorSchemeKeyTokens.Error;
        f43661a = colorSchemeKeyTokens;
        f43662b = colorSchemeKeyTokens;
        f43663c = ColorSchemeKeyTokens.OnError;
        f43664d = TypographyKeyTokens.LabelSmall;
        ShapeKeyTokens shapeKeyTokens = ShapeKeyTokens.CornerFull;
        f43665e = shapeKeyTokens;
        f43666f = o4.i.m5602constructorimpl((float) 16.0d);
        f43667g = shapeKeyTokens;
        f43668h = o4.i.m5602constructorimpl((float) 6.0d);
    }

    @NotNull
    public final ColorSchemeKeyTokens getColor() {
        return f43661a;
    }

    @NotNull
    public final ColorSchemeKeyTokens getLargeColor() {
        return f43662b;
    }

    @NotNull
    public final ColorSchemeKeyTokens getLargeLabelTextColor() {
        return f43663c;
    }

    @NotNull
    public final TypographyKeyTokens getLargeLabelTextFont() {
        return f43664d;
    }

    @NotNull
    public final ShapeKeyTokens getLargeShape() {
        return f43665e;
    }

    /* JADX INFO: renamed from: getLargeSize-D9Ej5fM, reason: not valid java name */
    public final float m6033getLargeSizeD9Ej5fM() {
        return f43666f;
    }

    @NotNull
    public final ShapeKeyTokens getShape() {
        return f43667g;
    }

    /* JADX INFO: renamed from: getSize-D9Ej5fM, reason: not valid java name */
    public final float m6034getSizeD9Ej5fM() {
        return f43668h;
    }
}
