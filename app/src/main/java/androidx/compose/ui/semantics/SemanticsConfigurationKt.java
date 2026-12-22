package androidx.compose.ui.semantics;

import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class SemanticsConfigurationKt {
    public static final <T> T getOrNull(@NotNull l lVar, @NotNull SemanticsPropertyKey semanticsPropertyKey) {
        return (T) lVar.getOrElseNullable(semanticsPropertyKey, new Function0<T>() { // from class: androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull.1
            @Override // kotlin.jvm.functions.Function0
            public final T invoke() {
                return null;
            }
        });
    }
}
