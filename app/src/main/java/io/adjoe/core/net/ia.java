package io.adjoe.core.net;

import io.adjoe.sdk.PlaytimeException;

/* JADX INFO: loaded from: classes6.dex */
public final class ia extends bb {
    public ia() {
        super("COUNTRY_NOT_MATCHING", 13);
    }

    @Override // io.adjoe.core.net.bb
    public final PlaytimeException.ErrorType a() {
        return PlaytimeException.ErrorType.API;
    }

    @Override // io.adjoe.sdk.a
    public final String getMessage() {
        return "Request country doesn't match with profile country: invalid click request";
    }
}
