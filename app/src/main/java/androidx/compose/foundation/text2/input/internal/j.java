package androidx.compose.foundation.text2.input.internal;

import android.view.KeyEvent;
import android.view.View;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public class j extends h {
    public j(@NotNull View view) {
        super(view);
    }

    @Override // androidx.compose.foundation.text2.input.internal.h, androidx.compose.foundation.text2.input.internal.g, androidx.compose.foundation.text2.input.internal.f
    public void sendKeyEvent(@NotNull KeyEvent keyEvent) {
        requireImm().dispatchKeyEventFromInputMethod(getView(), keyEvent);
    }
}
