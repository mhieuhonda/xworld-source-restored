package androidx.compose.ui.input.key;

import androidx.compose.ui.m;
import d4.b;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    @NotNull
    public static final m onKeyEvent(@NotNull m mVar, @NotNull Function1<? super b, Boolean> function1) {
        return mVar.then(new KeyInputElement(function1, null));
    }

    @NotNull
    public static final m onPreviewKeyEvent(@NotNull m mVar, @NotNull Function1<? super b, Boolean> function1) {
        return mVar.then(new KeyInputElement(null, function1));
    }
}
