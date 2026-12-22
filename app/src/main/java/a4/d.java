package a4;

import androidx.compose.ui.graphics.c2;
import androidx.compose.ui.graphics.c5;
import androidx.compose.ui.graphics.d5;
import androidx.compose.ui.graphics.p4;
import androidx.compose.ui.graphics.q1;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface d extends i {
    @Override // a4.i
    /* JADX INFO: renamed from: drawArc-illE91I */
    /* synthetic */ void mo1drawArcillE91I(@NotNull q1 q1Var, float f10, float f11, boolean z10, long j10, long j11, float f12, @NotNull j jVar, c2 c2Var, int i10);

    @Override // a4.i
    /* JADX INFO: renamed from: drawArc-yD3GUKo */
    /* synthetic */ void mo2drawArcyD3GUKo(long j10, float f10, float f11, boolean z10, long j11, long j12, float f12, @NotNull j jVar, c2 c2Var, int i10);

    @Override // a4.i
    /* JADX INFO: renamed from: drawCircle-V9BoPsw */
    /* synthetic */ void mo3drawCircleV9BoPsw(@NotNull q1 q1Var, float f10, long j10, float f11, @NotNull j jVar, c2 c2Var, int i10);

    @Override // a4.i
    /* JADX INFO: renamed from: drawCircle-VaOC9Bg */
    /* synthetic */ void mo4drawCircleVaOC9Bg(long j10, float f10, long j11, float f11, @NotNull j jVar, c2 c2Var, int i10);

    void drawContent();

    @Override // a4.i
    /* JADX INFO: renamed from: drawImage-9jGpkUE */
    /* synthetic */ void mo5drawImage9jGpkUE(p4 p4Var, long j10, long j11, long j12, long j13, float f10, j jVar, c2 c2Var, int i10);

    @Override // a4.i
    /* JADX INFO: renamed from: drawImage-AZ2fEMs */
    /* bridge */ /* synthetic */ void mo6drawImageAZ2fEMs(@NotNull p4 p4Var, long j10, long j11, long j12, long j13, float f10, @NotNull j jVar, c2 c2Var, int i10, int i11);

    @Override // a4.i
    /* JADX INFO: renamed from: drawImage-gbVJVH8 */
    /* synthetic */ void mo7drawImagegbVJVH8(@NotNull p4 p4Var, long j10, float f10, @NotNull j jVar, c2 c2Var, int i10);

    @Override // a4.i
    /* JADX INFO: renamed from: drawLine-1RTmtNc */
    /* synthetic */ void mo8drawLine1RTmtNc(@NotNull q1 q1Var, long j10, long j11, float f10, int i10, d5 d5Var, float f11, c2 c2Var, int i11);

    @Override // a4.i
    /* JADX INFO: renamed from: drawLine-NGM6Ib0 */
    /* synthetic */ void mo9drawLineNGM6Ib0(long j10, long j11, long j12, float f10, int i10, d5 d5Var, float f11, c2 c2Var, int i11);

    @Override // a4.i
    /* JADX INFO: renamed from: drawOval-AsUm42w */
    /* synthetic */ void mo10drawOvalAsUm42w(@NotNull q1 q1Var, long j10, long j11, float f10, @NotNull j jVar, c2 c2Var, int i10);

    @Override // a4.i
    /* JADX INFO: renamed from: drawOval-n-J9OG0 */
    /* synthetic */ void mo11drawOvalnJ9OG0(long j10, long j11, long j12, float f10, @NotNull j jVar, c2 c2Var, int i10);

    @Override // a4.i
    /* JADX INFO: renamed from: drawPath-GBMwjPU */
    /* synthetic */ void mo12drawPathGBMwjPU(@NotNull c5 c5Var, @NotNull q1 q1Var, float f10, @NotNull j jVar, c2 c2Var, int i10);

    @Override // a4.i
    /* JADX INFO: renamed from: drawPath-LG529CI */
    /* synthetic */ void mo13drawPathLG529CI(@NotNull c5 c5Var, long j10, float f10, @NotNull j jVar, c2 c2Var, int i10);

    @Override // a4.i
    /* JADX INFO: renamed from: drawPoints-F8ZwMP8 */
    /* synthetic */ void mo14drawPointsF8ZwMP8(@NotNull List list, int i10, long j10, float f10, int i11, d5 d5Var, float f11, c2 c2Var, int i12);

    @Override // a4.i
    /* JADX INFO: renamed from: drawPoints-Gsft0Ws */
    /* synthetic */ void mo15drawPointsGsft0Ws(@NotNull List list, int i10, @NotNull q1 q1Var, float f10, int i11, d5 d5Var, float f11, c2 c2Var, int i12);

    @Override // a4.i
    /* JADX INFO: renamed from: drawRect-AsUm42w */
    /* synthetic */ void mo16drawRectAsUm42w(@NotNull q1 q1Var, long j10, long j11, float f10, @NotNull j jVar, c2 c2Var, int i10);

    @Override // a4.i
    /* JADX INFO: renamed from: drawRect-n-J9OG0 */
    /* synthetic */ void mo17drawRectnJ9OG0(long j10, long j11, long j12, float f10, @NotNull j jVar, c2 c2Var, int i10);

    @Override // a4.i
    /* JADX INFO: renamed from: drawRoundRect-ZuiqVtQ */
    /* synthetic */ void mo18drawRoundRectZuiqVtQ(@NotNull q1 q1Var, long j10, long j11, long j12, float f10, @NotNull j jVar, c2 c2Var, int i10);

    @Override // a4.i
    /* JADX INFO: renamed from: drawRoundRect-u-Aw5IA */
    /* synthetic */ void mo19drawRoundRectuAw5IA(long j10, long j11, long j12, long j13, @NotNull j jVar, float f10, c2 c2Var, int i10);

    @Override // a4.i
    /* JADX INFO: renamed from: getCenter-F1C5BW0 */
    /* bridge */ /* synthetic */ long mo20getCenterF1C5BW0();

    @Override // a4.i, o4.e
    /* synthetic */ float getDensity();

    @Override // a4.i
    @NotNull
    /* synthetic */ f getDrawContext();

    @Override // a4.i, o4.e, o4.o
    /* synthetic */ float getFontScale();

    @Override // a4.i
    @NotNull
    /* synthetic */ LayoutDirection getLayoutDirection();

    @Override // a4.i
    /* JADX INFO: renamed from: getSize-NH-jbRc */
    /* bridge */ /* synthetic */ long mo21getSizeNHjbRc();

    @Override // a4.i, o4.e
    /* JADX INFO: renamed from: roundToPx--R2X_6o */
    /* bridge */ /* synthetic */ int mo22roundToPxR2X_6o(long j10);

    @Override // a4.i, o4.e
    /* JADX INFO: renamed from: roundToPx-0680j_4 */
    /* bridge */ /* synthetic */ int mo23roundToPx0680j_4(float f10);

    @Override // a4.i, o4.e, o4.o
    /* JADX INFO: renamed from: toDp-GaN1DYA */
    /* bridge */ /* synthetic */ float mo24toDpGaN1DYA(long j10);

    @Override // a4.i, o4.e
    /* JADX INFO: renamed from: toDp-u2uoSUM */
    /* bridge */ /* synthetic */ float mo25toDpu2uoSUM(float f10);

    @Override // a4.i, o4.e
    /* JADX INFO: renamed from: toDp-u2uoSUM */
    /* bridge */ /* synthetic */ float mo26toDpu2uoSUM(int i10);

    @Override // a4.i, o4.e
    /* JADX INFO: renamed from: toDpSize-k-rfVVM */
    /* bridge */ /* synthetic */ long mo27toDpSizekrfVVM(long j10);

    @Override // a4.i, o4.e
    /* JADX INFO: renamed from: toPx--R2X_6o */
    /* bridge */ /* synthetic */ float mo28toPxR2X_6o(long j10);

    @Override // a4.i, o4.e
    /* JADX INFO: renamed from: toPx-0680j_4 */
    /* bridge */ /* synthetic */ float mo29toPx0680j_4(float f10);

    @Override // a4.i, o4.e
    @NotNull
    /* bridge */ /* synthetic */ z3.h toRect(@NotNull o4.l lVar);

    @Override // a4.i, o4.e
    /* JADX INFO: renamed from: toSize-XkaWNTQ */
    /* bridge */ /* synthetic */ long mo30toSizeXkaWNTQ(long j10);

    @Override // a4.i, o4.e, o4.o
    /* JADX INFO: renamed from: toSp-0xMU5do */
    /* bridge */ /* synthetic */ long mo31toSp0xMU5do(float f10);

    @Override // a4.i, o4.e
    /* JADX INFO: renamed from: toSp-kPz2Gy4 */
    /* bridge */ /* synthetic */ long mo32toSpkPz2Gy4(float f10);

    @Override // a4.i, o4.e
    /* JADX INFO: renamed from: toSp-kPz2Gy4 */
    /* bridge */ /* synthetic */ long mo33toSpkPz2Gy4(int i10);
}
