package androidx.compose.foundation.text2.input.internal;

import android.view.KeyEvent;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class v {
    public static final boolean a(KeyEvent keyEvent, int i10) {
        return d4.g.m4692getNativeKeyCodeYVgTNJs(d4.d.m4685getKeyZmokQxo(keyEvent)) == i10;
    }

    @NotNull
    public static final TextFieldKeyEventHandler createTextFieldKeyEventHandler() {
        return new a();
    }
}
