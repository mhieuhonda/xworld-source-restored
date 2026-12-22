package io.adjoe.core.net;

import io.adjoe.sdk.PlaytimeException;

/* JADX INFO: loaded from: classes6.dex */
public final class a8 extends p8 {
    public a8() {
        super("ERROR_NO_HOST_FOR_URL", 25);
    }

    @Override // io.adjoe.core.net.p8
    public final PlaytimeException.ErrorType a() {
        return PlaytimeException.ErrorType.NETWORK;
    }

    @Override // io.adjoe.sdk.a
    public final String getMessage() {
        return "Could not resolve host for the request URL";
    }
}
