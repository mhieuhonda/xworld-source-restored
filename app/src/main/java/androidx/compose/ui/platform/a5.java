package androidx.compose.ui.platform;

import android.graphics.Rect;
import androidx.compose.ui.semantics.SemanticsNode;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class a5 {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SemanticsNode f9946a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Rect f9947b;

    public a5(@NotNull SemanticsNode semanticsNode, @NotNull Rect rect) {
        this.f9946a = semanticsNode;
        this.f9947b = rect;
    }

    @NotNull
    public final Rect getAdjustedBounds() {
        return this.f9947b;
    }

    @NotNull
    public final SemanticsNode getSemanticsNode() {
        return this.f9946a;
    }
}
