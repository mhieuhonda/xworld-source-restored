package androidx.compose.foundation.text;

import android.view.KeyEvent;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {
    /* JADX INFO: renamed from: cancelsTextSelection-ZmokQxo, reason: not valid java name */
    public static final boolean m867cancelsTextSelectionZmokQxo(@NotNull KeyEvent keyEvent) {
        return keyEvent.getKeyCode() == 4 && d4.c.m4678equalsimpl0(d4.d.m4686getTypeZmokQxo(keyEvent), d4.c.Companion.m4683getKeyUpCS__XNY());
    }

    public static final void showCharacterPalette() {
    }
}
