package io.adjoe.core.net;

import io.adjoe.sdk.PlaytimeException;

/* JADX INFO: loaded from: classes6.dex */
public final class ra extends bb {
    public ra() {
        super("ERROR_NETWORK_SSL", 17);
    }

    @Override // io.adjoe.core.net.bb
    public final PlaytimeException.ErrorType a() {
        return PlaytimeException.ErrorType.NETWORK;
    }

    @Override // io.adjoe.sdk.a
    public final String getMessage() {
        return "SSL handshake failed";
    }
}
