package androidx.lifecycle;

import kotlin.Unit;
import kotlinx.coroutines.DisposableHandle;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public interface h0 {
    Object emit(Object obj, @NotNull kotlin.coroutines.e<? super Unit> eVar);

    Object emitSource(@NotNull g0 g0Var, @NotNull kotlin.coroutines.e<? super DisposableHandle> eVar);

    Object getLatestValue();
}
