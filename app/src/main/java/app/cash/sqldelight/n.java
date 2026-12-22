package app.cash.sqldelight;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public interface n {
    void afterCommit(@NotNull Function0<Unit> function0);

    void afterRollback(@NotNull Function0<Unit> function0);
}
