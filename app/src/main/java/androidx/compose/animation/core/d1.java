package androidx.compose.animation.core;

import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface d1 {
    @NotNull
    Function1<n, Object> getConvertFromVector();

    @NotNull
    Function1<Object, n> getConvertToVector();
}
