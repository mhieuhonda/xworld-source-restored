package androidx.compose.ui.graphics;

import android.graphics.Canvas;
import androidx.compose.ui.graphics.j6;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class e1 {
    @NotNull
    /* JADX INFO: renamed from: toAndroidVertexMode-JOOmi9M, reason: not valid java name */
    public static final Canvas.VertexMode m2437toAndroidVertexModeJOOmi9M(int i10) {
        j6.a aVar = j6.Companion;
        return j6.m2632equalsimpl0(i10, aVar.m2638getTrianglesc2xauaI()) ? Canvas.VertexMode.TRIANGLES : j6.m2632equalsimpl0(i10, aVar.m2637getTriangleStripc2xauaI()) ? Canvas.VertexMode.TRIANGLE_STRIP : j6.m2632equalsimpl0(i10, aVar.m2636getTriangleFanc2xauaI()) ? Canvas.VertexMode.TRIANGLE_FAN : Canvas.VertexMode.TRIANGLES;
    }
}
