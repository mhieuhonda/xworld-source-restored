package androidx.compose.ui.graphics;

import android.graphics.Canvas;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Canvas f8746a = new Canvas();

    @NotNull
    public static final t1 ActualCanvas(@NotNull p4 p4Var) {
        g0 g0Var = new g0();
        g0Var.setInternalCanvas(new Canvas(r0.asAndroidBitmap(p4Var)));
        return g0Var;
    }

    @NotNull
    public static final t1 Canvas(@NotNull Canvas canvas) {
        g0 g0Var = new g0();
        g0Var.setInternalCanvas(canvas);
        return g0Var;
    }

    @NotNull
    public static final Canvas getNativeCanvas(@NotNull t1 t1Var) {
        Intrinsics.checkNotNull(t1Var, "null cannot be cast to non-null type androidx.compose.ui.graphics.AndroidCanvas");
        return ((g0) t1Var).getInternalCanvas();
    }
}
