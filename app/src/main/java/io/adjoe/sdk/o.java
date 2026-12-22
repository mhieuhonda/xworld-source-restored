package io.adjoe.sdk;

import io.adjoe.sdk.PlaytimeException;

/* JADX INFO: loaded from: classes6.dex */
public final class o extends PlaytimeException.Errors {
    public o() {
        super("PARTNER_APP_IS_NULL", 11, null);
    }

    @Override // io.adjoe.sdk.PlaytimeException.Errors, io.adjoe.sdk.a
    public final String getMessage() {
        return "Partner app null";
    }
}
