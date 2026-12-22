package androidx.compose.ui.graphics;

import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface t1 {
    /* JADX INFO: renamed from: clipPath-mtrdD-E */
    void mo50clipPathmtrdDE(@NotNull c5 c5Var, int i10);

    /* JADX INFO: renamed from: clipRect-N_I0leg */
    void mo51clipRectN_I0leg(float f10, float f11, float f12, float f13, int i10);

    /* JADX INFO: renamed from: clipRect-mtrdD-E */
    void mo52clipRectmtrdDE(@NotNull z3.h hVar, int i10);

    /* JADX INFO: renamed from: concat-58bKbWc */
    void mo53concat58bKbWc(@NotNull float[] fArr);

    void disableZ();

    void drawArc(float f10, float f11, float f12, float f13, float f14, float f15, boolean z10, @NotNull z4 z4Var);

    void drawArc(@NotNull z3.h hVar, float f10, float f11, boolean z10, @NotNull z4 z4Var);

    void drawArcRad(@NotNull z3.h hVar, float f10, float f11, boolean z10, @NotNull z4 z4Var);

    /* JADX INFO: renamed from: drawCircle-9KIMszo */
    void mo54drawCircle9KIMszo(long j10, float f10, @NotNull z4 z4Var);

    /* JADX INFO: renamed from: drawImage-d-4ec7I */
    void mo55drawImaged4ec7I(@NotNull p4 p4Var, long j10, @NotNull z4 z4Var);

    /* JADX INFO: renamed from: drawImageRect-HPBpro0 */
    void mo56drawImageRectHPBpro0(@NotNull p4 p4Var, long j10, long j11, long j12, long j13, @NotNull z4 z4Var);

    /* JADX INFO: renamed from: drawLine-Wko1d7g */
    void mo57drawLineWko1d7g(long j10, long j11, @NotNull z4 z4Var);

    void drawOval(float f10, float f11, float f12, float f13, @NotNull z4 z4Var);

    void drawOval(@NotNull z3.h hVar, @NotNull z4 z4Var);

    void drawPath(@NotNull c5 c5Var, @NotNull z4 z4Var);

    /* JADX INFO: renamed from: drawPoints-O7TthRY */
    void mo58drawPointsO7TthRY(int i10, @NotNull List<z3.f> list, @NotNull z4 z4Var);

    /* JADX INFO: renamed from: drawRawPoints-O7TthRY */
    void mo59drawRawPointsO7TthRY(int i10, @NotNull float[] fArr, @NotNull z4 z4Var);

    void drawRect(float f10, float f11, float f12, float f13, @NotNull z4 z4Var);

    void drawRect(@NotNull z3.h hVar, @NotNull z4 z4Var);

    void drawRoundRect(float f10, float f11, float f12, float f13, float f14, float f15, @NotNull z4 z4Var);

    /* JADX INFO: renamed from: drawVertices-TPEHhCM */
    void mo60drawVerticesTPEHhCM(@NotNull Vertices vertices, int i10, @NotNull z4 z4Var);

    void enableZ();

    void restore();

    void rotate(float f10);

    void save();

    void saveLayer(@NotNull z3.h hVar, @NotNull z4 z4Var);

    void scale(float f10, float f11);

    void skew(float f10, float f11);

    void skewRad(float f10, float f11);

    void translate(float f10, float f11);
}
