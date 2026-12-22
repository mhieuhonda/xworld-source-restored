package androidx.compose.foundation.draganddrop;

import androidx.compose.ui.draganddrop.h;
import androidx.compose.ui.input.pointer.j0;
import androidx.compose.ui.platform.n5;
import kotlin.coroutines.e;
import kotlin.jvm.functions.Function2;
import o4.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface b extends j0 {
    @Override // androidx.compose.ui.input.pointer.j0
    /* synthetic */ Object awaitPointerEventScope(@NotNull Function2 function2, @NotNull e eVar);

    @Override // androidx.compose.ui.input.pointer.j0, o4.e
    /* synthetic */ float getDensity();

    @Override // androidx.compose.ui.input.pointer.j0
    /* JADX INFO: renamed from: getExtendedTouchPadding-NH-jbRc */
    /* bridge */ /* synthetic */ long mo386getExtendedTouchPaddingNHjbRc();

    @Override // androidx.compose.ui.input.pointer.j0, o4.e, o4.o
    /* synthetic */ float getFontScale();

    @Override // androidx.compose.ui.input.pointer.j0
    /* bridge */ /* synthetic */ boolean getInterceptOutOfBoundsChildEvents();

    @Override // androidx.compose.ui.input.pointer.j0
    /* JADX INFO: renamed from: getSize-YbymL2g */
    /* synthetic */ long mo387getSizeYbymL2g();

    @Override // androidx.compose.ui.input.pointer.j0
    @NotNull
    /* synthetic */ n5 getViewConfiguration();

    @Override // androidx.compose.ui.input.pointer.j0, o4.e
    /* JADX INFO: renamed from: roundToPx--R2X_6o */
    /* bridge */ /* synthetic */ int mo22roundToPxR2X_6o(long j10);

    @Override // androidx.compose.ui.input.pointer.j0, o4.e
    /* JADX INFO: renamed from: roundToPx-0680j_4 */
    /* bridge */ /* synthetic */ int mo23roundToPx0680j_4(float f10);

    @Override // androidx.compose.ui.input.pointer.j0
    /* bridge */ /* synthetic */ void setInterceptOutOfBoundsChildEvents(boolean z10);

    void startTransfer(@NotNull h hVar);

    @Override // androidx.compose.ui.input.pointer.j0, o4.e, o4.o
    /* JADX INFO: renamed from: toDp-GaN1DYA */
    /* bridge */ /* synthetic */ float mo24toDpGaN1DYA(long j10);

    @Override // androidx.compose.ui.input.pointer.j0, o4.e
    /* JADX INFO: renamed from: toDp-u2uoSUM */
    /* bridge */ /* synthetic */ float mo25toDpu2uoSUM(float f10);

    @Override // androidx.compose.ui.input.pointer.j0, o4.e
    /* JADX INFO: renamed from: toDp-u2uoSUM */
    /* bridge */ /* synthetic */ float mo26toDpu2uoSUM(int i10);

    @Override // androidx.compose.ui.input.pointer.j0, o4.e
    /* JADX INFO: renamed from: toDpSize-k-rfVVM */
    /* bridge */ /* synthetic */ long mo27toDpSizekrfVVM(long j10);

    @Override // androidx.compose.ui.input.pointer.j0, o4.e
    /* JADX INFO: renamed from: toPx--R2X_6o */
    /* bridge */ /* synthetic */ float mo28toPxR2X_6o(long j10);

    @Override // androidx.compose.ui.input.pointer.j0, o4.e
    /* JADX INFO: renamed from: toPx-0680j_4 */
    /* bridge */ /* synthetic */ float mo29toPx0680j_4(float f10);

    @Override // androidx.compose.ui.input.pointer.j0, o4.e
    @NotNull
    /* bridge */ /* synthetic */ z3.h toRect(@NotNull l lVar);

    @Override // androidx.compose.ui.input.pointer.j0, o4.e
    /* JADX INFO: renamed from: toSize-XkaWNTQ */
    /* bridge */ /* synthetic */ long mo30toSizeXkaWNTQ(long j10);

    @Override // androidx.compose.ui.input.pointer.j0, o4.e, o4.o
    /* JADX INFO: renamed from: toSp-0xMU5do */
    /* bridge */ /* synthetic */ long mo31toSp0xMU5do(float f10);

    @Override // androidx.compose.ui.input.pointer.j0, o4.e
    /* JADX INFO: renamed from: toSp-kPz2Gy4 */
    /* bridge */ /* synthetic */ long mo32toSpkPz2Gy4(float f10);

    @Override // androidx.compose.ui.input.pointer.j0, o4.e
    /* JADX INFO: renamed from: toSp-kPz2Gy4 */
    /* bridge */ /* synthetic */ long mo33toSpkPz2Gy4(int i10);
}
