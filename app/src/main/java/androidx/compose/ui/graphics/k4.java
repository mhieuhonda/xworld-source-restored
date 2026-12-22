package androidx.compose.ui.graphics;

import androidx.compose.ui.platform.InspectableValueKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class k4 {
    @NotNull
    public static final androidx.compose.ui.m graphicsLayer(@NotNull androidx.compose.ui.m mVar, @NotNull Function1<? super m4, Unit> function1) {
        return mVar.then(new BlockGraphicsLayerElement(function1));
    }

    /* JADX INFO: renamed from: graphicsLayer-2Xn7asI, reason: not valid java name */
    public static final /* synthetic */ androidx.compose.ui.m m2639graphicsLayer2Xn7asI(androidx.compose.ui.m mVar, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, long j10, z5 z5Var, boolean z10, n5 n5Var) {
        return m2641graphicsLayerAp8cVGQ(mVar, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, j10, z5Var, z10, n5Var, n4.getDefaultShadowColor(), n4.getDefaultShadowColor(), g4.Companion.m2492getAutoNrFUSI());
    }

    @NotNull
    /* JADX INFO: renamed from: graphicsLayer-Ap8cVGQ, reason: not valid java name */
    public static final androidx.compose.ui.m m2641graphicsLayerAp8cVGQ(@NotNull androidx.compose.ui.m mVar, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, long j10, @NotNull z5 z5Var, boolean z10, n5 n5Var, long j11, long j12, int i10) {
        return mVar.then(new GraphicsLayerElement(f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, j10, z5Var, z10, n5Var, j11, j12, i10, null));
    }

    /* JADX INFO: renamed from: graphicsLayer-Ap8cVGQ$default, reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.m m2642graphicsLayerAp8cVGQ$default(androidx.compose.ui.m mVar, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, long j10, z5 z5Var, boolean z10, n5 n5Var, long j11, long j12, int i10, int i11, Object obj) {
        return m2641graphicsLayerAp8cVGQ(mVar, (i11 & 1) != 0 ? 1.0f : f10, (i11 & 2) != 0 ? 1.0f : f11, (i11 & 4) == 0 ? f12 : 1.0f, (i11 & 8) != 0 ? 0.0f : f13, (i11 & 16) != 0 ? 0.0f : f14, (i11 & 32) != 0 ? 0.0f : f15, (i11 & 64) != 0 ? 0.0f : f16, (i11 & 128) != 0 ? 0.0f : f17, (i11 & 256) == 0 ? f18 : 0.0f, (i11 & 512) != 0 ? 8.0f : f19, (i11 & 1024) != 0 ? h6.Companion.m2525getCenterSzJe1aQ() : j10, (i11 & 2048) != 0 ? m5.getRectangleShape() : z5Var, (i11 & 4096) != 0 ? false : z10, (i11 & 8192) != 0 ? null : n5Var, (i11 & 16384) != 0 ? n4.getDefaultShadowColor() : j11, (32768 & i11) != 0 ? n4.getDefaultShadowColor() : j12, (i11 & 65536) != 0 ? g4.Companion.m2492getAutoNrFUSI() : i10);
    }

    /* JADX INFO: renamed from: graphicsLayer-pANQ8Wg, reason: not valid java name */
    public static final /* synthetic */ androidx.compose.ui.m m2643graphicsLayerpANQ8Wg(androidx.compose.ui.m mVar, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, long j10, z5 z5Var, boolean z10, n5 n5Var, long j11, long j12) {
        return m2641graphicsLayerAp8cVGQ(mVar, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, j10, z5Var, z10, n5Var, j11, j12, g4.Companion.m2492getAutoNrFUSI());
    }

    /* JADX INFO: renamed from: graphicsLayer-sKFY_QE, reason: not valid java name */
    public static final /* synthetic */ androidx.compose.ui.m m2645graphicsLayersKFY_QE(androidx.compose.ui.m mVar, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, long j10, z5 z5Var, boolean z10) {
        return m2642graphicsLayerAp8cVGQ$default(mVar, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, j10, z5Var, z10, null, 0L, 0L, 0, 114688, null);
    }

    /* JADX INFO: renamed from: graphicsLayer-sKFY_QE$default, reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.m m2646graphicsLayersKFY_QE$default(androidx.compose.ui.m mVar, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, long j10, z5 z5Var, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = 1.0f;
        }
        return m2645graphicsLayersKFY_QE(mVar, f10, (i10 & 2) != 0 ? 1.0f : f11, (i10 & 4) == 0 ? f12 : 1.0f, (i10 & 8) != 0 ? 0.0f : f13, (i10 & 16) != 0 ? 0.0f : f14, (i10 & 32) != 0 ? 0.0f : f15, (i10 & 64) != 0 ? 0.0f : f16, (i10 & 128) != 0 ? 0.0f : f17, (i10 & 256) == 0 ? f18 : 0.0f, (i10 & 512) != 0 ? 8.0f : f19, (i10 & 1024) != 0 ? h6.Companion.m2525getCenterSzJe1aQ() : j10, (i10 & 2048) != 0 ? m5.getRectangleShape() : z5Var, (i10 & 4096) != 0 ? false : z10);
    }

    @NotNull
    public static final androidx.compose.ui.m toolingGraphicsLayer(@NotNull androidx.compose.ui.m mVar) {
        return InspectableValueKt.isDebugInspectorInfoEnabled() ? mVar.then(m2642graphicsLayerAp8cVGQ$default(androidx.compose.ui.m.Companion, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, false, null, 0L, 0L, 0, 131071, null)) : mVar;
    }
}
