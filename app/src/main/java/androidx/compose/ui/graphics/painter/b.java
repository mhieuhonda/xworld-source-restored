package androidx.compose.ui.graphics.painter;

import androidx.compose.ui.graphics.i4;
import androidx.compose.ui.graphics.p4;
import o4.q;
import o4.v;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    @NotNull
    /* JADX INFO: renamed from: BitmapPainter-QZhYCtY, reason: not valid java name */
    public static final a m2670BitmapPainterQZhYCtY(@NotNull p4 p4Var, long j10, long j11, int i10) {
        a aVar = new a(p4Var, j10, j11, null);
        aVar.m2669setFilterQualityvDHp3xo$ui_graphics_release(i10);
        return aVar;
    }

    /* JADX INFO: renamed from: BitmapPainter-QZhYCtY$default, reason: not valid java name */
    public static /* synthetic */ a m2671BitmapPainterQZhYCtY$default(p4 p4Var, long j10, long j11, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            j10 = q.Companion.m5730getZeronOccac();
        }
        long j12 = j10;
        if ((i11 & 4) != 0) {
            j11 = v.IntSize(p4Var.getWidth(), p4Var.getHeight());
        }
        long j13 = j11;
        if ((i11 & 8) != 0) {
            i10 = i4.Companion.m2570getLowfv9h1I();
        }
        return m2670BitmapPainterQZhYCtY(p4Var, j12, j13, i10);
    }
}
