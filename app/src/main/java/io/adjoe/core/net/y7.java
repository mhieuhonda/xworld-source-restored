package io.adjoe.core.net;

import io.adjoe.sdk.PlaytimeException;

/* JADX INFO: loaded from: classes6.dex */
public final class y7 extends p8 {
    public y7() {
        super("ERROR_NOT_A_PARTNER_APP", 24);
    }

    @Override // io.adjoe.core.net.p8
    public final PlaytimeException.ErrorType a() {
        return PlaytimeException.ErrorType.SDK_CONFIG;
    }

    @Override // io.adjoe.sdk.a
    public final String getMessage() {
        return "Target package is not a registered partner app";
    }
}
