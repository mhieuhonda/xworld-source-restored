package io.adjoe.sdk;

import io.adjoe.sdk.PlaytimeException;

/* JADX INFO: loaded from: classes6.dex */
public final class q extends PlaytimeException.Errors {
    public q() {
        super("USAGE_PERMISSION_ALREADY_GIVEN", 9, null);
    }

    @Override // io.adjoe.sdk.PlaytimeException.Errors
    public final PlaytimeException.ErrorType getErrorType() {
        return PlaytimeException.ErrorType.SDK_CONFIG;
    }

    @Override // io.adjoe.sdk.PlaytimeException.Errors, io.adjoe.sdk.a
    public final String getMessage() {
        return "The user has already accepted the usage permission.";
    }
}
