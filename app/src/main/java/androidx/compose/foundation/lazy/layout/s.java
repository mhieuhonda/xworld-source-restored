package androidx.compose.foundation.lazy.layout;

import androidx.compose.ui.layout.h1;
import androidx.compose.ui.layout.m0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface s extends o0 {
    @Override // androidx.compose.ui.layout.o0, androidx.compose.ui.layout.p, o4.e
    /* synthetic */ float getDensity();

    @Override // androidx.compose.ui.layout.o0, androidx.compose.ui.layout.p, o4.e, o4.o
    /* synthetic */ float getFontScale();

    @Override // androidx.compose.ui.layout.o0, androidx.compose.ui.layout.p
    @NotNull
    /* synthetic */ LayoutDirection getLayoutDirection();

    @Override // androidx.compose.ui.layout.o0, androidx.compose.ui.layout.p
    /* bridge */ /* synthetic */ boolean isLookingAhead();

    @Override // androidx.compose.ui.layout.o0
    @NotNull
    /* bridge */ /* synthetic */ m0 layout(int i10, int i11, @NotNull Map map, @NotNull Function1 function1);

    @NotNull
    /* JADX INFO: renamed from: measure-0kLqBqw, reason: not valid java name */
    List<h1> mo743measure0kLqBqw(int i10, long j10);

    @Override // androidx.compose.ui.layout.o0, androidx.compose.ui.layout.p, o4.e
    /* JADX INFO: renamed from: roundToPx--R2X_6o */
    /* bridge */ /* synthetic */ int mo22roundToPxR2X_6o(long j10);

    @Override // androidx.compose.ui.layout.o0, androidx.compose.ui.layout.p, o4.e
    /* JADX INFO: renamed from: roundToPx-0680j_4 */
    /* bridge */ /* synthetic */ int mo23roundToPx0680j_4(float f10);

    @Override // androidx.compose.ui.layout.o0, androidx.compose.ui.layout.p, o4.e, o4.o
    /* JADX INFO: renamed from: toDp-GaN1DYA */
    float mo24toDpGaN1DYA(long j10);

    @Override // androidx.compose.ui.layout.o0, androidx.compose.ui.layout.p, o4.e
    /* JADX INFO: renamed from: toDp-u2uoSUM */
    float mo25toDpu2uoSUM(float f10);

    @Override // androidx.compose.ui.layout.o0, androidx.compose.ui.layout.p, o4.e
    /* JADX INFO: renamed from: toDp-u2uoSUM */
    float mo26toDpu2uoSUM(int i10);

    @Override // androidx.compose.ui.layout.o0, androidx.compose.ui.layout.p, o4.e
    /* JADX INFO: renamed from: toDpSize-k-rfVVM */
    long mo27toDpSizekrfVVM(long j10);

    @Override // androidx.compose.ui.layout.o0, androidx.compose.ui.layout.p, o4.e
    /* JADX INFO: renamed from: toPx--R2X_6o */
    /* bridge */ /* synthetic */ float mo28toPxR2X_6o(long j10);

    @Override // androidx.compose.ui.layout.o0, androidx.compose.ui.layout.p, o4.e
    /* JADX INFO: renamed from: toPx-0680j_4 */
    /* bridge */ /* synthetic */ float mo29toPx0680j_4(float f10);

    @Override // androidx.compose.ui.layout.o0, androidx.compose.ui.layout.p, o4.e
    @NotNull
    /* bridge */ /* synthetic */ z3.h toRect(@NotNull o4.l lVar);

    @Override // androidx.compose.ui.layout.o0, androidx.compose.ui.layout.p, o4.e
    /* JADX INFO: renamed from: toSize-XkaWNTQ */
    long mo30toSizeXkaWNTQ(long j10);

    @Override // androidx.compose.ui.layout.o0, androidx.compose.ui.layout.p, o4.e, o4.o
    /* JADX INFO: renamed from: toSp-0xMU5do */
    long mo31toSp0xMU5do(float f10);

    @Override // androidx.compose.ui.layout.o0, androidx.compose.ui.layout.p, o4.e
    /* JADX INFO: renamed from: toSp-kPz2Gy4 */
    long mo32toSpkPz2Gy4(float f10);

    @Override // androidx.compose.ui.layout.o0, androidx.compose.ui.layout.p, o4.e
    /* JADX INFO: renamed from: toSp-kPz2Gy4 */
    long mo33toSpkPz2Gy4(int i10);
}
