package androidx.compose.runtime.internal;

import androidx.compose.runtime.s;
import androidx.compose.runtime.w3;
import androidx.compose.runtime.x1;
import kotlin.Pair;
import kotlin.collections.c1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {
    @NotNull
    public static final e persistentCompositionLocalHashMapOf() {
        return e.Companion.getEmpty();
    }

    @NotNull
    public static final x1 persistentCompositionLocalHashMapOf(@NotNull Pair<? extends s, ? extends w3>... pairArr) {
        x1.a aVarBuilder = e.Companion.getEmpty().builder();
        c1.putAll(aVarBuilder, pairArr);
        return aVarBuilder.build();
    }
}
