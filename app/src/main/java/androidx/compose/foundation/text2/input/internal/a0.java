package androidx.compose.foundation.text2.input.internal;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class a0 {
    /* JADX INFO: renamed from: coerceIn-3MmeM6k, reason: not valid java name */
    public static final long m1045coerceIn3MmeM6k(long j10, @NotNull z3.h hVar) {
        return z3.g.Offset(z3.f.m6847getXimpl(j10) < hVar.getLeft() ? hVar.getLeft() : z3.f.m6847getXimpl(j10) > hVar.getRight() ? hVar.getRight() : z3.f.m6847getXimpl(j10), z3.f.m6848getYimpl(j10) < hVar.getTop() ? hVar.getTop() : z3.f.m6848getYimpl(j10) > hVar.getBottom() ? hVar.getBottom() : z3.f.m6848getYimpl(j10));
    }

    /* JADX INFO: renamed from: fromDecorationToTextLayout-Uv8p0NA, reason: not valid java name */
    public static final long m1046fromDecorationToTextLayoutUv8p0NA(@NotNull TextLayoutState textLayoutState, long j10) {
        z3.f fVarM6836boximpl;
        androidx.compose.ui.layout.s textLayoutNodeCoordinates = textLayoutState.getTextLayoutNodeCoordinates();
        if (textLayoutNodeCoordinates != null) {
            androidx.compose.ui.layout.s decoratorNodeCoordinates = textLayoutState.getDecoratorNodeCoordinates();
            if (decoratorNodeCoordinates != null) {
                fVarM6836boximpl = z3.f.m6836boximpl((textLayoutNodeCoordinates.isAttached() && decoratorNodeCoordinates.isAttached()) ? textLayoutNodeCoordinates.mo2998localPositionOfR5De75A(decoratorNodeCoordinates, j10) : j10);
            } else {
                fVarM6836boximpl = null;
            }
            if (fVarM6836boximpl != null) {
                return fVarM6836boximpl.m6857unboximpl();
            }
        }
        return j10;
    }

    /* JADX INFO: renamed from: fromTextLayoutToCore-Uv8p0NA, reason: not valid java name */
    public static final long m1047fromTextLayoutToCoreUv8p0NA(@NotNull TextLayoutState textLayoutState, long j10) {
        androidx.compose.ui.layout.s textLayoutNodeCoordinates = textLayoutState.getTextLayoutNodeCoordinates();
        if (textLayoutNodeCoordinates != null) {
            z3.f fVarM6836boximpl = null;
            if (!textLayoutNodeCoordinates.isAttached()) {
                textLayoutNodeCoordinates = null;
            }
            if (textLayoutNodeCoordinates != null) {
                androidx.compose.ui.layout.s coreNodeCoordinates = textLayoutState.getCoreNodeCoordinates();
                if (coreNodeCoordinates != null) {
                    if (!coreNodeCoordinates.isAttached()) {
                        coreNodeCoordinates = null;
                    }
                    if (coreNodeCoordinates != null) {
                        fVarM6836boximpl = z3.f.m6836boximpl(coreNodeCoordinates.mo2998localPositionOfR5De75A(textLayoutNodeCoordinates, j10));
                    }
                }
                if (fVarM6836boximpl != null) {
                    return fVarM6836boximpl.m6857unboximpl();
                }
            }
        }
        return j10;
    }
}
