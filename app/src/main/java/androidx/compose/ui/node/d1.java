package androidx.compose.ui.node;

import androidx.compose.ui.graphics.u5;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public interface d1 {
    void destroy();

    void drawLayer(@NotNull androidx.compose.ui.graphics.t1 t1Var);

    void invalidate();

    /* JADX INFO: renamed from: inverseTransform-58bKbWc, reason: not valid java name */
    void mo3103inverseTransform58bKbWc(@NotNull float[] fArr);

    /* JADX INFO: renamed from: isInLayer-k-4lQ0M, reason: not valid java name */
    boolean mo3104isInLayerk4lQ0M(long j10);

    void mapBounds(@NotNull z3.d dVar, boolean z10);

    /* JADX INFO: renamed from: mapOffset-8S9VItk, reason: not valid java name */
    long mo3105mapOffset8S9VItk(long j10, boolean z10);

    /* JADX INFO: renamed from: move--gyyYBs, reason: not valid java name */
    void mo3106movegyyYBs(long j10);

    /* JADX INFO: renamed from: resize-ozmzZPI, reason: not valid java name */
    void mo3107resizeozmzZPI(long j10);

    void reuseLayer(@NotNull Function1<? super androidx.compose.ui.graphics.t1, Unit> function1, @NotNull Function0<Unit> function0);

    /* JADX INFO: renamed from: transform-58bKbWc, reason: not valid java name */
    void mo3108transform58bKbWc(@NotNull float[] fArr);

    void updateDisplayList();

    void updateLayerProperties(@NotNull u5 u5Var, @NotNull LayoutDirection layoutDirection, @NotNull o4.e eVar);
}
