package com.reown.foundation.crypto.data.repository;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u0006H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/reown/foundation/crypto/data/repository/ClientIdJwtRepository;", "", "generateJWT", "", "serverUrl", "getIssuerClientId", "Lkotlin/Function1;", "", "foundation"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface ClientIdJwtRepository {
    @NotNull
    String generateJWT(@NotNull String serverUrl, @NotNull Function1<? super String, Unit> getIssuerClientId);
}
