package androidx.compose.ui.text.input;

import android.view.KeyEvent;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public interface y {
    void onConnectionClosed(@NotNull t0 t0Var);

    void onEditCommands(@NotNull List<? extends o> list);

    /* JADX INFO: renamed from: onImeAction-KlQnJC8 */
    void mo3469onImeActionKlQnJC8(int i10);

    void onKeyEvent(@NotNull KeyEvent keyEvent);

    void onRequestCursorAnchorInfo(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15);
}
