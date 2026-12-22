package androidx.datastore.core;

import kotlin.Unit;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public interface c0 extends t {
    @Override // androidx.datastore.core.t, androidx.datastore.core.d
    /* synthetic */ void close();

    @Override // androidx.datastore.core.t
    /* synthetic */ Object readData(@NotNull kotlin.coroutines.e eVar);

    Object writeData(Object obj, @NotNull kotlin.coroutines.e<? super Unit> eVar);
}
