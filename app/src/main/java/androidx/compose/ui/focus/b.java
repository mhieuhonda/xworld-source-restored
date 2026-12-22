package androidx.compose.ui.focus;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    @NotNull
    public static final androidx.compose.ui.m onFocusChanged(@NotNull androidx.compose.ui.m mVar, @NotNull Function1<? super v, Unit> function1) {
        return mVar.then(new FocusChangedElement(function1));
    }
}
