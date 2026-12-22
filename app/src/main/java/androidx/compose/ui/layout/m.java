package androidx.compose.ui.layout;

import androidx.compose.ui.layout.h1;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface m extends h0, CoroutineScope, o0 {
    /* synthetic */ float getDensity();

    /* synthetic */ float getFontScale();

    @NotNull
    /* synthetic */ LayoutDirection getLayoutDirection();

    @Override // androidx.compose.ui.layout.h0
    @NotNull
    /* synthetic */ s getLookaheadScopeCoordinates(@NotNull h1.a aVar);

    /* JADX INFO: renamed from: getLookaheadSize-YbymL2g */
    long mo2971getLookaheadSizeYbymL2g();

    /* bridge */ /* synthetic */ boolean isLookingAhead();

    @NotNull
    /* bridge */ /* synthetic */ m0 layout(int i10, int i11, @NotNull Map map, @NotNull Function1 function1);

    @Override // androidx.compose.ui.layout.h0
    /* JADX INFO: renamed from: localLookaheadPositionOf-dBAh8RU */
    /* bridge */ /* synthetic */ long mo2972localLookaheadPositionOfdBAh8RU(@NotNull s sVar, @NotNull s sVar2);

    /* JADX INFO: renamed from: roundToPx--R2X_6o */
    /* bridge */ /* synthetic */ int mo22roundToPxR2X_6o(long j10);

    /* JADX INFO: renamed from: roundToPx-0680j_4 */
    /* bridge */ /* synthetic */ int mo23roundToPx0680j_4(float f10);

    /* JADX INFO: renamed from: toDp-GaN1DYA */
    /* bridge */ /* synthetic */ float mo24toDpGaN1DYA(long j10);

    /* JADX INFO: renamed from: toDp-u2uoSUM */
    /* bridge */ /* synthetic */ float mo25toDpu2uoSUM(float f10);

    /* JADX INFO: renamed from: toDp-u2uoSUM */
    /* bridge */ /* synthetic */ float mo26toDpu2uoSUM(int i10);

    /* JADX INFO: renamed from: toDpSize-k-rfVVM */
    /* bridge */ /* synthetic */ long mo27toDpSizekrfVVM(long j10);

    @Override // androidx.compose.ui.layout.h0
    @NotNull
    /* synthetic */ s toLookaheadCoordinates(@NotNull s sVar);

    /* JADX INFO: renamed from: toPx--R2X_6o */
    /* bridge */ /* synthetic */ float mo28toPxR2X_6o(long j10);

    /* JADX INFO: renamed from: toPx-0680j_4 */
    /* bridge */ /* synthetic */ float mo29toPx0680j_4(float f10);

    @NotNull
    /* bridge */ /* synthetic */ z3.h toRect(@NotNull o4.l lVar);

    /* JADX INFO: renamed from: toSize-XkaWNTQ */
    /* bridge */ /* synthetic */ long mo30toSizeXkaWNTQ(long j10);

    /* JADX INFO: renamed from: toSp-0xMU5do */
    /* bridge */ /* synthetic */ long mo31toSp0xMU5do(float f10);

    /* JADX INFO: renamed from: toSp-kPz2Gy4 */
    /* bridge */ /* synthetic */ long mo32toSpkPz2Gy4(float f10);

    /* JADX INFO: renamed from: toSp-kPz2Gy4 */
    /* bridge */ /* synthetic */ long mo33toSpkPz2Gy4(int i10);
}
