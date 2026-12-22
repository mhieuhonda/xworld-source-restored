package io.adjoe.sdk.studio;

import io.adjoe.sdk.PlaytimeException;
import io.adjoe.sdk.studio.PlaytimeStudioException;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends PlaytimeStudioException.Errors {
    public d() {
        super("ENGAGED_CLICKS_NOT_ALLOWED", 8, null);
    }

    @Override // io.adjoe.sdk.studio.PlaytimeStudioException.Errors
    public final PlaytimeException.ErrorType getErrorType() {
        return PlaytimeException.ErrorType.SDK_CONFIG;
    }

    @Override // io.adjoe.sdk.studio.PlaytimeStudioException.Errors, io.adjoe.sdk.a
    public final String getMessage() {
        return "Engagement actions must be enabled for your app. Please reach out to a TAM to enable it.";
    }
}
