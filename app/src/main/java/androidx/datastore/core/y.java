package androidx.datastore.core;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public interface y extends d {
    @Override // androidx.datastore.core.d
    /* synthetic */ void close();

    @NotNull
    n getCoordinator();

    <R> Object readScope(@NotNull ub.n nVar, @NotNull kotlin.coroutines.e<? super R> eVar);

    Object writeScope(@NotNull Function2<? super c0, ? super kotlin.coroutines.e<? super Unit>, ? extends Object> function2, @NotNull kotlin.coroutines.e<? super Unit> eVar);
}
