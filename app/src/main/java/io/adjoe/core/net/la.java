package io.adjoe.core.net;

import io.adjoe.sdk.PlaytimeException;

/* JADX INFO: loaded from: classes6.dex */
public final class la extends bb {
    public la() {
        super("ERROR_NETWORK_DOWNLOADING_REQUEST", 4);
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
