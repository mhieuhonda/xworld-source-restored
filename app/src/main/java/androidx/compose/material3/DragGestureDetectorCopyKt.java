package androidx.compose.material3;

import androidx.compose.ui.platform.n5;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class DragGestureDetectorCopyKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f6891a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f6892b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f6893c;

    static {
        float fM5602constructorimpl = o4.i.m5602constructorimpl((float) 0.125d);
        f6891a = fM5602constructorimpl;
        float fM5602constructorimpl2 = o4.i.m5602constructorimpl(18);
        f6892b = fM5602constructorimpl2;
        f6893c = fM5602constructorimpl / fM5602constructorimpl2;
    }

    public static final boolean a(androidx.compose.ui.input.pointer.q qVar, long j10) {
        androidx.compose.ui.input.pointer.z zVar;
        List<androidx.compose.ui.input.pointer.z> changes = qVar.getChanges();
        int size = changes.size();
        boolean z10 = false;
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                zVar = null;
                break;
            }
            zVar = changes.get(i10);
            if (androidx.compose.ui.input.pointer.y.m2944equalsimpl0(zVar.m2960getIdJ3iCeTQ(), j10)) {
                break;
            }
            i10++;
        }
        androidx.compose.ui.input.pointer.z zVar2 = zVar;
        if (zVar2 != null && zVar2.getPressed()) {
            z10 = true;
        }
        return true ^ z10;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00f9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x016b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00e8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x0123 -> B:47:0x012b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x0163 -> B:54:0x0165). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x0180 -> B:47:0x012b). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: awaitHorizontalPointerSlopOrCancellation-gDDlDlE, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m1286awaitHorizontalPointerSlopOrCancellationgDDlDlE(@org.jetbrains.annotations.NotNull androidx.compose.ui.input.pointer.e r20, long r21, int r23, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super androidx.compose.ui.input.pointer.z, ? super java.lang.Float, kotlin.Unit> r24, @org.jetbrains.annotations.NotNull kotlin.coroutines.e<? super androidx.compose.ui.input.pointer.z> r25) {
        /*
            Method dump skipped, instruction units count: 387
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.DragGestureDetectorCopyKt.m1286awaitHorizontalPointerSlopOrCancellationgDDlDlE(androidx.compose.ui.input.pointer.e, long, int, kotlin.jvm.functions.Function2, kotlin.coroutines.e):java.lang.Object");
    }

    /* JADX INFO: renamed from: pointerSlop-E8SPZFQ, reason: not valid java name */
    public static final float m1287pointerSlopE8SPZFQ(@NotNull n5 n5Var, int i10) {
        return androidx.compose.ui.input.pointer.m0.m2870equalsimpl0(i10, androidx.compose.ui.input.pointer.m0.Companion.m2875getMouseT8wyACA()) ? n5Var.getTouchSlop() * f6893c : n5Var.getTouchSlop();
    }
}
