package io.adjoe.core.net;

import io.adjoe.sdk.PlaytimeException;

/* JADX INFO: loaded from: classes6.dex */
public final class sa extends bb {
    public sa() {
        super("ERROR_NETWORK_TIMEOUT", 16);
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
        return "Network request timed out";
    }
}
