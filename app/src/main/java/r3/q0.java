package r3;

import androidx.compose.material3.tokens.ColorSchemeKeyTokens;
import androidx.compose.material3.tokens.ShapeKeyTokens;
import androidx.compose.material3.tokens.TypographyKeyTokens;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class q0 {
    public static final int $stable = 0;

    @NotNull
    public static final q0 INSTANCE = new q0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44610a = ColorSchemeKeyTokens.InverseSurface;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ShapeKeyTokens f44611b = ShapeKeyTokens.CornerExtraSmall;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ColorSchemeKeyTokens f44612c = ColorSchemeKeyTokens.InverseOnSurface;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final TypographyKeyTokens f44613d = TypographyKeyTokens.BodySmall;

    @NotNull
    public final ColorSchemeKeyTokens getContainerColor() {
        return f44610a;
    }

    @NotNull
    public final ShapeKeyTokens getContainerShape() {
        return f44611b;
    }

    @NotNull
    public final ColorSchemeKeyTokens getSupportingTextColor() {
        return f44612c;
    }

    @NotNull
    public final TypographyKeyTokens getSupportingTextFont() {
        return f44613d;
    }
}
