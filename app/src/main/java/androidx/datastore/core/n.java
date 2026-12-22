package androidx.datastore.core;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.Flow;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public interface n {
    @NotNull
    Flow<Unit> getUpdateNotifications();

    Object getVersion(@NotNull kotlin.coroutines.e<? super Integer> eVar);

    Object incrementAndGetVersion(@NotNull kotlin.coroutines.e<? super Integer> eVar);

    <T> Object lock(@NotNull Function1<? super kotlin.coroutines.e<? super T>, ? extends Object> function1, @NotNull kotlin.coroutines.e<? super T> eVar);

    <T> Object tryLock(@NotNull Function2<? super Boolean, ? super kotlin.coroutines.e<? super T>, ? extends Object> function2, @NotNull kotlin.coroutines.e<? super T> eVar);
}
