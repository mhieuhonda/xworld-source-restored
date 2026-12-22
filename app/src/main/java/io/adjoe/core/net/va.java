package io.adjoe.core.net;

import io.adjoe.sdk.PlaytimeException;

/* JADX INFO: loaded from: classes6.dex */
public final class va extends bb {
    public va() {
        super("INVALID_CLICK_REQUEST", 12);
    }

    @Override // io.adjoe.core.net.bb
    public final PlaytimeException.ErrorType a() {
        return PlaytimeException.ErrorType.API;
    }

    @Override // io.adjoe.sdk.a
    public final String getMessage() {
        return "Invalid click request";
    }
}
