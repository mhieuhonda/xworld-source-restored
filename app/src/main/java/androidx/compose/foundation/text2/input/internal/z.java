package androidx.compose.foundation.text2.input.internal;

import android.view.KeyEvent;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface z {
    @NotNull
    androidx.compose.foundation.text2.input.n getText();

    /* JADX INFO: renamed from: onImeAction-KlQnJC8 */
    void mo1025onImeActionKlQnJC8(int i10);

    void requestEdit(@NotNull Function1<? super l, Unit> function1);

    void sendKeyEvent(@NotNull KeyEvent keyEvent);
}
