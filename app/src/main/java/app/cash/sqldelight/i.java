package app.cash.sqldelight;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public interface i extends n {
    @Override // app.cash.sqldelight.n
    /* synthetic */ void afterCommit(@NotNull Function0 function0);

    @Override // app.cash.sqldelight.n
    /* synthetic */ void afterRollback(@NotNull Function0 function0);

    @NotNull
    Void rollback();

    Object transactionWithResult(@NotNull Function2<? super i, ? super kotlin.coroutines.e<? super Unit>, ? extends Object> function2, @NotNull kotlin.coroutines.e<? super Unit> eVar);
}
