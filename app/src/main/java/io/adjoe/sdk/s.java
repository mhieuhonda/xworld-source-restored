package io.adjoe.sdk;

import io.adjoe.sdk.PlaytimeException;

/* JADX INFO: loaded from: classes6.dex */
public final class s extends PlaytimeException.Errors {
    public s() {
        super("USAGE_PERMISSION_NOT_GIVEN", 8, null);
    }

    @Override // io.adjoe.sdk.PlaytimeException.Errors
    public final PlaytimeException.ErrorType getErrorType() {
        return PlaytimeException.ErrorType.SDK_CONFIG;
    }

    @Override // io.adjoe.sdk.PlaytimeException.Errors, io.adjoe.sdk.a
    public final String getMessage() {
        return "Usage permission not given";
    }
}
