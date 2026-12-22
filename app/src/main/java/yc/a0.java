package yc;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface a0 extends l {
    <T> T decodeFromString(@NotNull a aVar, @NotNull String str);

    @NotNull
    <T> String encodeToString(@NotNull n nVar, T t10);

    @Override // yc.l
    @NotNull
    /* synthetic */ kotlinx.serialization.modules.d getSerializersModule();
}
