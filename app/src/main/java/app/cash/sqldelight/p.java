package app.cash.sqldelight;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public interface p extends n {
    @Override // app.cash.sqldelight.n
    /* synthetic */ void afterCommit(@NotNull Function0 function0);

    @Override // app.cash.sqldelight.n
    /* synthetic */ void afterRollback(@NotNull Function0 function0);

    @NotNull
    Void rollback();

    /* JADX INFO: renamed from: transaction */
    void mo3816transaction(@NotNull Function1<? super p, Unit> function1);
}
