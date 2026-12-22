package androidx.compose.runtime;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface n2 {
    void deactivating(@NotNull i iVar, int i10, int i11, int i12);

    void forgetting(@NotNull o2 o2Var, int i10, int i11, int i12);

    void releasing(@NotNull i iVar, int i10, int i11, int i12);

    void remembering(@NotNull o2 o2Var);

    void sideEffect(@NotNull Function0<Unit> function0);
}
