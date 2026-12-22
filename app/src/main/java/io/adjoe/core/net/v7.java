package io.adjoe.core.net;

import io.adjoe.sdk.PlaytimeException;

/* JADX INFO: loaded from: classes6.dex */
public final class v7 extends p8 {
    public v7() {
        super("ERROR_DOWNLOADING_REQUEST", 21);
    }

    @Override // io.adjoe.core.net.p8
    public final PlaytimeException.ErrorType a() {
        return PlaytimeException.ErrorType.NETWORK;
    }

    @Override // io.adjoe.core.net.p8
    public final boolean b() {
        return true;
    }

    @Override // io.adjoe.sdk.a
    public final String getMessage() {
        return "Failed to download the SDK bundle";
    }
}
