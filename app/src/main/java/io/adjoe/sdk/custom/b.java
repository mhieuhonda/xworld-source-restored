package io.adjoe.sdk.custom;

import io.adjoe.sdk.custom.PlaytimeCustomException;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends PlaytimeCustomException.Errors {
    public b() {
        super("REQUEST_PARTNER_APPS_NOT_IN_MAIN", 1, null);
    }

    @Override // io.adjoe.sdk.custom.PlaytimeCustomException.Errors, io.adjoe.sdk.a
    public final String getMessage() {
        return "requestPartnerApps must be called on the main process.";
    }
}
