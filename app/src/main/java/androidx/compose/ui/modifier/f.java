package androidx.compose.ui.modifier;

import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {
    @NotNull
    public static final <T> o modifierLocalOf(@NotNull Function0<? extends T> function0) {
        return new o(function0);
    }
}
