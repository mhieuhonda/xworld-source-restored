package androidx.compose.ui.input.rotary;

import androidx.compose.ui.m;
import f4.c;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    @NotNull
    public static final m onPreRotaryScrollEvent(@NotNull m mVar, @NotNull Function1<? super c, Boolean> function1) {
        return mVar.then(new RotaryInputElement(null, function1));
    }

    @NotNull
    public static final m onRotaryScrollEvent(@NotNull m mVar, @NotNull Function1<? super c, Boolean> function1) {
        return mVar.then(new RotaryInputElement(function1, null));
    }
}
