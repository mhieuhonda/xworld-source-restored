package androidx.compose.foundation.text2.input.internal;

import android.view.KeyEvent;
import android.view.inputmethod.ExtractedText;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface f {
    void hideSoftInput();

    void restartInput();

    void sendKeyEvent(@NotNull KeyEvent keyEvent);

    void showSoftInput();

    void updateExtractedText(int i10, @NotNull ExtractedText extractedText);

    void updateSelection(int i10, int i11, int i12, int i13);
}
