package io.adjoe.core.net;

import io.adjoe.sdk.PlaytimeException;

/* JADX INFO: loaded from: classes6.dex */
public final class z7 extends p8 {
    public z7() {
        super("ERROR_NO_CAMPAIGN_AVAILABLE", 19);
    }

    @Override // io.adjoe.core.net.p8
    public final PlaytimeException.ErrorType a() {
        return PlaytimeException.ErrorType.API;
    }

    @Override // io.adjoe.sdk.a
    public final String getMessage() {
        return "No campaign is available for this request";
    }
}
