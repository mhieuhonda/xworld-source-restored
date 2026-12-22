package vn;

import android.graphics.Paint;
import android.graphics.Path;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public interface c {
    @NotNull
    Path createMask(int i10, int i11);

    @NotNull
    Paint getPaint();

    Path getShadowConvexPath();

    boolean requiresBitmap();

    void setupClipLayout(int i10, int i11);
}
