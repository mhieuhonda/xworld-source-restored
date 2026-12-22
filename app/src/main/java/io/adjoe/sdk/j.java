package io.adjoe.sdk;

import io.adjoe.sdk.PlaytimeException;

/* JADX INFO: loaded from: classes6.dex */
public final class j extends PlaytimeException.Errors {
    public j() {
        super("INIT_NOT_RUN_IN_MAIN", 3, null);
    }

    @Override // io.adjoe.sdk.PlaytimeException.Errors
    public final PlaytimeException.ErrorType getErrorType() {
        return PlaytimeException.ErrorType.SDK_CONFIG;
    }

    @Override // io.adjoe.sdk.PlaytimeException.Errors, io.adjoe.sdk.a
    public final String getMessage() {
        return "init() method should only run on the main process. Please check documentation on adding processName to Adjoe.Options.";
    }
}
