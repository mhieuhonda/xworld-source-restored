package app.cash.sqldelight;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public interface h extends n {
    @Override // app.cash.sqldelight.n
    /* synthetic */ void afterCommit(@NotNull Function0 function0);

    @Override // app.cash.sqldelight.n
    /* synthetic */ void afterRollback(@NotNull Function0 function0);

    @NotNull
    Void rollback(Object obj);

    <R> Object transaction(@NotNull Function2<? super h, ? super kotlin.coroutines.e<? super R>, ? extends Object> function2, @NotNull kotlin.coroutines.e<? super R> eVar);
}
