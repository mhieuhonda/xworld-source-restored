package androidx.compose.runtime.saveable;

import androidx.compose.runtime.k;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface a {
    void SaveableStateProvider(@NotNull Object obj, @NotNull Function2<? super k, ? super Integer, Unit> function2, k kVar, int i10);

    void removeState(@NotNull Object obj);
}
