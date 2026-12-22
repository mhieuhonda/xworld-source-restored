package androidx.compose.ui.draganddrop;

import androidx.compose.ui.m;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface e extends androidx.compose.ui.node.g, g {
    boolean acceptDragAndDropTransfer(@NotNull b bVar);

    /* JADX INFO: renamed from: drag-12SF9DM */
    void mo2213drag12SF9DM(@NotNull h hVar, long j10, @NotNull Function1<? super a4.i, Unit> function1);

    @Override // androidx.compose.ui.node.g
    @NotNull
    /* synthetic */ m.c getNode();

    @Override // androidx.compose.ui.draganddrop.g
    /* bridge */ /* synthetic */ void onChanged(@NotNull b bVar);

    @Override // androidx.compose.ui.draganddrop.g
    /* synthetic */ boolean onDrop(@NotNull b bVar);

    @Override // androidx.compose.ui.draganddrop.g
    /* bridge */ /* synthetic */ void onEnded(@NotNull b bVar);

    @Override // androidx.compose.ui.draganddrop.g
    /* bridge */ /* synthetic */ void onEntered(@NotNull b bVar);

    @Override // androidx.compose.ui.draganddrop.g
    /* bridge */ /* synthetic */ void onExited(@NotNull b bVar);

    @Override // androidx.compose.ui.draganddrop.g
    /* bridge */ /* synthetic */ void onMoved(@NotNull b bVar);

    @Override // androidx.compose.ui.draganddrop.g
    /* bridge */ /* synthetic */ void onStarted(@NotNull b bVar);
}
