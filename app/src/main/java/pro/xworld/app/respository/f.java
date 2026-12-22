package pro.xworld.app.respository;

import kotlin.Unit;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public interface f {
    Object contains(@NotNull String str, @NotNull kotlin.coroutines.e<? super Boolean> eVar);

    Object getBoolean(@NotNull String str, boolean z10, @NotNull kotlin.coroutines.e<? super Boolean> eVar);

    Object getLong(@NotNull String str, long j10, @NotNull kotlin.coroutines.e<? super Long> eVar);

    <T> Object getObject(@NotNull String str, @NotNull Class<T> cls, @NotNull kotlin.coroutines.e<? super T> eVar);

    Object getString(@NotNull String str, String str2, @NotNull kotlin.coroutines.e<? super String> eVar);

    Object putBoolean(@NotNull String str, boolean z10, @NotNull kotlin.coroutines.e<? super Unit> eVar);

    Object putLong(@NotNull String str, long j10, @NotNull kotlin.coroutines.e<? super Unit> eVar);

    Object putObject(@NotNull String str, Object obj, @NotNull kotlin.coroutines.e<? super Unit> eVar);

    Object putString(@NotNull String str, String str2, @NotNull kotlin.coroutines.e<? super Unit> eVar);

    Object remove(@NotNull String str, @NotNull kotlin.coroutines.e<? super Unit> eVar);
}
