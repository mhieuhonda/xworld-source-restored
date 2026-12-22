package androidx.compose.ui.platform;

import android.view.View;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class n0 {

    @NotNull
    public static final n0 INSTANCE = new n0();

    public final boolean startDragAndDrop(@NotNull View view, @NotNull androidx.compose.ui.draganddrop.h hVar, @NotNull androidx.compose.ui.draganddrop.a aVar) {
        return view.startDragAndDrop(hVar.getClipData(), aVar, hVar.getLocalState(), hVar.getFlags());
    }
}
