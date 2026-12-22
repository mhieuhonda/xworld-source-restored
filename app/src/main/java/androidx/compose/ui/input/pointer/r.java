package androidx.compose.ui.input.pointer;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class r {
    public static final long a(z zVar, boolean z10) {
        return (z10 || !zVar.isConsumed()) ? z3.f.m6851minusMKHz9U(zVar.m2962getPositionF1C5BW0(), zVar.m2963getPreviousPositionF1C5BW0()) : z3.f.Companion.m6863getZeroF1C5BW0();
    }

    public static final boolean anyChangeConsumed(@NotNull z zVar) {
        return zVar.isConsumed();
    }

    public static final boolean changedToDown(@NotNull z zVar) {
        return (zVar.isConsumed() || zVar.getPreviousPressed() || !zVar.getPressed()) ? false : true;
    }

    public static final boolean changedToDownIgnoreConsumed(@NotNull z zVar) {
        return !zVar.getPreviousPressed() && zVar.getPressed();
    }

    public static final boolean changedToUp(@NotNull z zVar) {
        return (zVar.isConsumed() || !zVar.getPreviousPressed() || zVar.getPressed()) ? false : true;
    }

    public static final boolean changedToUpIgnoreConsumed(@NotNull z zVar) {
        return zVar.getPreviousPressed() && !zVar.getPressed();
    }

    public static final void consumeAllChanges(@NotNull z zVar) {
        zVar.consume();
    }

    public static final void consumeDownChange(@NotNull z zVar) {
        if (zVar.getPressed() != zVar.getPreviousPressed()) {
            zVar.consume();
        }
    }

    public static final void consumePositionChange(@NotNull z zVar) {
        if (z3.f.m6844equalsimpl0(positionChange(zVar), z3.f.Companion.m6863getZeroF1C5BW0())) {
            return;
        }
        zVar.consume();
    }

    /* JADX INFO: renamed from: isOutOfBounds-O0kMr_c, reason: not valid java name */
    public static final boolean m2902isOutOfBoundsO0kMr_c(@NotNull z zVar, long j10) {
        long jM2962getPositionF1C5BW0 = zVar.m2962getPositionF1C5BW0();
        float fM6847getXimpl = z3.f.m6847getXimpl(jM2962getPositionF1C5BW0);
        float fM6848getYimpl = z3.f.m6848getYimpl(jM2962getPositionF1C5BW0);
        return fM6847getXimpl < 0.0f || fM6847getXimpl > ((float) o4.u.m5762getWidthimpl(j10)) || fM6848getYimpl < 0.0f || fM6848getYimpl > ((float) o4.u.m5761getHeightimpl(j10));
    }

    /* JADX INFO: renamed from: isOutOfBounds-jwHxaWs, reason: not valid java name */
    public static final boolean m2903isOutOfBoundsjwHxaWs(@NotNull z zVar, long j10, long j11) {
        if (!m0.m2870equalsimpl0(zVar.m2965getTypeT8wyACA(), m0.Companion.m2877getTouchT8wyACA())) {
            return m2902isOutOfBoundsO0kMr_c(zVar, j10);
        }
        long jM2962getPositionF1C5BW0 = zVar.m2962getPositionF1C5BW0();
        float fM6847getXimpl = z3.f.m6847getXimpl(jM2962getPositionF1C5BW0);
        float fM6848getYimpl = z3.f.m6848getYimpl(jM2962getPositionF1C5BW0);
        return fM6847getXimpl < (-z3.l.m6916getWidthimpl(j11)) || fM6847getXimpl > ((float) o4.u.m5762getWidthimpl(j10)) + z3.l.m6916getWidthimpl(j11) || fM6848getYimpl < (-z3.l.m6913getHeightimpl(j11)) || fM6848getYimpl > ((float) o4.u.m5761getHeightimpl(j10)) + z3.l.m6913getHeightimpl(j11);
    }

    public static final long positionChange(@NotNull z zVar) {
        return a(zVar, false);
    }

    public static final boolean positionChangeConsumed(@NotNull z zVar) {
        return zVar.isConsumed();
    }

    public static final long positionChangeIgnoreConsumed(@NotNull z zVar) {
        return a(zVar, true);
    }

    public static final boolean positionChanged(@NotNull z zVar) {
        return !z3.f.m6844equalsimpl0(a(zVar, false), z3.f.Companion.m6863getZeroF1C5BW0());
    }

    public static final boolean positionChangedIgnoreConsumed(@NotNull z zVar) {
        return !z3.f.m6844equalsimpl0(a(zVar, true), z3.f.Companion.m6863getZeroF1C5BW0());
    }
}
