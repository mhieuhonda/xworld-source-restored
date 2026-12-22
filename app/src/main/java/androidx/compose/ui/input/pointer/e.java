package androidx.compose.ui.input.pointer;

import androidx.compose.ui.platform.n5;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface e extends o4.e {
    Object awaitPointerEvent(@NotNull PointerEventPass pointerEventPass, @NotNull kotlin.coroutines.e<? super q> eVar);

    @NotNull
    q getCurrentEvent();

    @Override // o4.e
    /* synthetic */ float getDensity();

    /* JADX INFO: renamed from: getExtendedTouchPadding-NH-jbRc */
    long mo2833getExtendedTouchPaddingNHjbRc();

    @Override // o4.e, o4.o
    /* synthetic */ float getFontScale();

    /* JADX INFO: renamed from: getSize-YbymL2g */
    long mo2834getSizeYbymL2g();

    @NotNull
    n5 getViewConfiguration();

    @Override // o4.e
    /* JADX INFO: renamed from: roundToPx--R2X_6o */
    /* bridge */ /* synthetic */ int mo22roundToPxR2X_6o(long j10);

    @Override // o4.e
    /* JADX INFO: renamed from: roundToPx-0680j_4 */
    /* bridge */ /* synthetic */ int mo23roundToPx0680j_4(float f10);

    @Override // o4.e, o4.o
    /* JADX INFO: renamed from: toDp-GaN1DYA */
    /* bridge */ /* synthetic */ float mo24toDpGaN1DYA(long j10);

    @Override // o4.e
    /* JADX INFO: renamed from: toDp-u2uoSUM */
    /* bridge */ /* synthetic */ float mo25toDpu2uoSUM(float f10);

    @Override // o4.e
    /* JADX INFO: renamed from: toDp-u2uoSUM */
    /* bridge */ /* synthetic */ float mo26toDpu2uoSUM(int i10);

    @Override // o4.e
    /* JADX INFO: renamed from: toDpSize-k-rfVVM */
    /* bridge */ /* synthetic */ long mo27toDpSizekrfVVM(long j10);

    @Override // o4.e
    /* JADX INFO: renamed from: toPx--R2X_6o */
    /* bridge */ /* synthetic */ float mo28toPxR2X_6o(long j10);

    @Override // o4.e
    /* JADX INFO: renamed from: toPx-0680j_4 */
    /* bridge */ /* synthetic */ float mo29toPx0680j_4(float f10);

    @Override // o4.e
    @NotNull
    /* bridge */ /* synthetic */ z3.h toRect(@NotNull o4.l lVar);

    @Override // o4.e
    /* JADX INFO: renamed from: toSize-XkaWNTQ */
    /* bridge */ /* synthetic */ long mo30toSizeXkaWNTQ(long j10);

    @Override // o4.e, o4.o
    /* JADX INFO: renamed from: toSp-0xMU5do */
    /* bridge */ /* synthetic */ long mo31toSp0xMU5do(float f10);

    @Override // o4.e
    /* JADX INFO: renamed from: toSp-kPz2Gy4 */
    /* bridge */ /* synthetic */ long mo32toSpkPz2Gy4(float f10);

    @Override // o4.e
    /* JADX INFO: renamed from: toSp-kPz2Gy4 */
    /* bridge */ /* synthetic */ long mo33toSpkPz2Gy4(int i10);

    <T> Object withTimeout(long j10, @NotNull Function2<? super e, ? super kotlin.coroutines.e<? super T>, ? extends Object> function2, @NotNull kotlin.coroutines.e<? super T> eVar);

    <T> Object withTimeoutOrNull(long j10, @NotNull Function2<? super e, ? super kotlin.coroutines.e<? super T>, ? extends Object> function2, @NotNull kotlin.coroutines.e<? super T> eVar);
}
