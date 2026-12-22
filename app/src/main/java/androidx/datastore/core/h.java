package androidx.datastore.core;

import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.Flow;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public interface h {
    @NotNull
    Flow<Object> getData();

    Object updateData(@NotNull Function2<Object, ? super kotlin.coroutines.e<Object>, ? extends Object> function2, @NotNull kotlin.coroutines.e<Object> eVar);
}
