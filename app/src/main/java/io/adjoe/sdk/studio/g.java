package io.adjoe.sdk.studio;

import io.adjoe.sdk.PlaytimeException;
import io.adjoe.sdk.studio.PlaytimeStudioException;

/* JADX INFO: loaded from: classes6.dex */
public final class g extends PlaytimeStudioException.Errors {
    public g() {
        super("MISSING_CAMPAIGN_UUID", 7, null);
    }

    @Override // io.adjoe.sdk.studio.PlaytimeStudioException.Errors
    public final PlaytimeException.ErrorType getErrorType() {
        return PlaytimeException.ErrorType.SDK_CONFIG;
    }

    @Override // io.adjoe.sdk.studio.PlaytimeStudioException.Errors, io.adjoe.sdk.a
    public final String getMessage() {
        return "Missing Campaign, Campaign doesn't exist.";
    }
}
