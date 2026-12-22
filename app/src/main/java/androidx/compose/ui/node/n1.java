package androidx.compose.ui.node;

import android.view.KeyEvent;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public interface n1 {
    @NotNull
    o4.e getDensity();

    @NotNull
    androidx.compose.ui.semantics.q getSemanticsOwner();

    @NotNull
    androidx.compose.ui.text.input.y0 getTextInputService();

    void measureAndLayoutForTest();

    /* JADX INFO: renamed from: sendKeyEvent-ZmokQxo, reason: not valid java name */
    boolean mo3144sendKeyEventZmokQxo(@NotNull KeyEvent keyEvent);
}
