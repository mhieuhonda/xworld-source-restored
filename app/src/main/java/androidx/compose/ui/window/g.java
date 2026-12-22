package androidx.compose.ui.window;

import android.graphics.Rect;
import android.view.View;
import kotlin.collections.f0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class g extends h {
    @Override // androidx.compose.ui.window.h, androidx.compose.ui.window.e
    public void setGestureExclusionRects(@NotNull View view, int i10, int i11) {
        view.setSystemGestureExclusionRects(f0.mutableListOf(new Rect(0, 0, i10, i11)));
    }
}
