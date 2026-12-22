package io.adjoe.sdk.studio;

import io.adjoe.sdk.PlaytimeException;
import io.adjoe.sdk.studio.PlaytimeStudioException;

/* JADX INFO: loaded from: classes6.dex */
public final class j extends PlaytimeStudioException.Errors {
    public j() {
        super("USAGE_TRACKING_NOT_GRANTED", 2, null);
    }

    @Override // io.adjoe.sdk.studio.PlaytimeStudioException.Errors
    public final PlaytimeException.ErrorType getErrorType() {
        return PlaytimeException.ErrorType.SDK_CONFIG;
    }

    @Override // io.adjoe.sdk.studio.PlaytimeStudioException.Errors, io.adjoe.sdk.a
    public final String getMessage() {
        return "Usage access permission is required. Please ensure it is granted before proceeding.";
    }
}
