package androidx.datastore.core;

import kotlin.Unit;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public interface g {
    Object cleanUp(@NotNull kotlin.coroutines.e<? super Unit> eVar);

    Object migrate(Object obj, @NotNull kotlin.coroutines.e<Object> eVar);

    Object shouldMigrate(Object obj, @NotNull kotlin.coroutines.e<? super Boolean> eVar);
}
