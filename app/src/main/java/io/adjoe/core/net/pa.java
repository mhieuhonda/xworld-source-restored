package io.adjoe.core.net;

import io.adjoe.sdk.PlaytimeException;

/* JADX INFO: loaded from: classes6.dex */
public final class pa extends bb {
    public pa() {
        super("ERROR_NETWORK_REQUEST_FAILED", 5);
    }

    @Override // io.adjoe.core.net.bb
    public final PlaytimeException.ErrorType a() {
        return PlaytimeException.ErrorType.NETWORK;
    }

    @Override // io.adjoe.core.net.bb
    public final boolean c() {
        return true;
    }

    @Override // io.adjoe.sdk.a
    public final String getMessage() {
        return null;
    }
}
