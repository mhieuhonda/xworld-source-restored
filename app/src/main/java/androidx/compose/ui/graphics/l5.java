package androidx.compose.ui.graphics;

import android.graphics.Rect;
import android.graphics.RectF;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class l5 {
    @NotNull
    public static final Rect toAndroidRect(@NotNull z3.h hVar) {
        return new Rect((int) hVar.getLeft(), (int) hVar.getTop(), (int) hVar.getRight(), (int) hVar.getBottom());
    }

    @NotNull
    public static final RectF toAndroidRectF(@NotNull z3.h hVar) {
        return new RectF(hVar.getLeft(), hVar.getTop(), hVar.getRight(), hVar.getBottom());
    }

    @NotNull
    public static final o4.s toComposeIntRect(@NotNull Rect rect) {
        return new o4.s(rect.left, rect.top, rect.right, rect.bottom);
    }

    @NotNull
    public static final z3.h toComposeRect(@NotNull Rect rect) {
        return new z3.h(rect.left, rect.top, rect.right, rect.bottom);
    }

    @NotNull
    public static final Rect toAndroidRect(@NotNull o4.s sVar) {
        return new Rect(sVar.getLeft(), sVar.getTop(), sVar.getRight(), sVar.getBottom());
    }
}
