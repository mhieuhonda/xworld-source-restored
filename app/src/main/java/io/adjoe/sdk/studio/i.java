package io.adjoe.sdk.studio;

import io.adjoe.sdk.PlaytimeException;
import io.adjoe.sdk.studio.PlaytimeStudioException;

/* JADX INFO: loaded from: classes6.dex */
public final class i extends PlaytimeStudioException.Errors {
    public i() {
        super("MISSING_USER_UUID", 3, null);
    }

    @Override // io.adjoe.sdk.studio.PlaytimeStudioException.Errors
    public final PlaytimeException.ErrorType getErrorType() {
        return PlaytimeException.ErrorType.SDK_CONFIG;
    }

    @Override // io.adjoe.sdk.studio.PlaytimeStudioException.Errors, io.adjoe.sdk.a
    public final String getMessage() {
        return "Missing User Id, Please make sure, user id is not an empty or null string in PlaytimeOptions.setUserId.";
    }
}
