package v6;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public interface f {
    @NotNull
    b create(@NotNull d dVar);

    long getVersion();

    @NotNull
    b migrate(@NotNull d dVar, long j10, long j11, @NotNull a... aVarArr);
}
