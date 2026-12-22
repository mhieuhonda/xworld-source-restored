package androidx.compose.ui.node;

import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.m;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public interface k1 extends g {
    @Override // androidx.compose.ui.node.g
    @NotNull
    /* synthetic */ m.c getNode();

    boolean interceptOutOfBoundsChildEvents();

    void onCancelPointerInput();

    void onDensityChange();

    /* JADX INFO: renamed from: onPointerEvent-H0pRuoY */
    void mo309onPointerEventH0pRuoY(@NotNull androidx.compose.ui.input.pointer.q qVar, @NotNull PointerEventPass pointerEventPass, long j10);

    void onViewConfigurationChange();

    boolean sharePointerInputWithSiblings();
}
