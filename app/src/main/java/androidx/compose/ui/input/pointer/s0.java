package androidx.compose.ui.input.pointer;

import androidx.compose.ui.m;
import androidx.compose.ui.node.k1;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface s0 extends k1 {
    @Override // androidx.compose.ui.node.k1, androidx.compose.ui.node.g
    @NotNull
    /* synthetic */ m.c getNode();

    @NotNull
    Function2<j0, kotlin.coroutines.e<? super Unit>, Object> getPointerInputHandler();

    @Override // androidx.compose.ui.node.k1
    /* bridge */ /* synthetic */ boolean interceptOutOfBoundsChildEvents();

    @Override // androidx.compose.ui.node.k1
    /* synthetic */ void onCancelPointerInput();

    @Override // androidx.compose.ui.node.k1
    /* bridge */ /* synthetic */ void onDensityChange();

    @Override // androidx.compose.ui.node.k1
    /* JADX INFO: renamed from: onPointerEvent-H0pRuoY */
    /* synthetic */ void mo309onPointerEventH0pRuoY(@NotNull q qVar, @NotNull PointerEventPass pointerEventPass, long j10);

    @Override // androidx.compose.ui.node.k1
    /* bridge */ /* synthetic */ void onViewConfigurationChange();

    void resetPointerInputHandler();

    void setPointerInputHandler(@NotNull Function2<? super j0, ? super kotlin.coroutines.e<? super Unit>, ? extends Object> function2);

    @Override // androidx.compose.ui.node.k1
    /* bridge */ /* synthetic */ boolean sharePointerInputWithSiblings();
}
