package androidx.compose.foundation;

import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.m;
import androidx.compose.ui.node.k1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface s extends k1 {
    @Override // androidx.compose.ui.node.k1, androidx.compose.ui.node.g
    @NotNull
    /* synthetic */ m.c getNode();

    @Override // androidx.compose.ui.node.k1
    /* bridge */ /* synthetic */ boolean interceptOutOfBoundsChildEvents();

    @Override // androidx.compose.ui.node.k1
    /* synthetic */ void onCancelPointerInput();

    @Override // androidx.compose.ui.node.k1
    /* bridge */ /* synthetic */ void onDensityChange();

    @Override // androidx.compose.ui.node.k1
    /* JADX INFO: renamed from: onPointerEvent-H0pRuoY */
    /* synthetic */ void mo309onPointerEventH0pRuoY(@NotNull androidx.compose.ui.input.pointer.q qVar, @NotNull PointerEventPass pointerEventPass, long j10);

    @Override // androidx.compose.ui.node.k1
    /* bridge */ /* synthetic */ void onViewConfigurationChange();

    @Override // androidx.compose.ui.node.k1
    /* bridge */ /* synthetic */ boolean sharePointerInputWithSiblings();

    /* JADX INFO: renamed from: update-xpl5gLE, reason: not valid java name */
    void mo804updatexpl5gLE(@NotNull Function0<Unit> function0, String str, Function0<Unit> function02, Function0<Unit> function03, @NotNull androidx.compose.foundation.interaction.i iVar, boolean z10, String str2, androidx.compose.ui.semantics.i iVar2);
}
