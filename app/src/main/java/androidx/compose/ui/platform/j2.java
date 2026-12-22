package androidx.compose.ui.platform;

import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public interface j2 {
    @NotNull
    InputConnection createInputConnection(@NotNull EditorInfo editorInfo);
}
