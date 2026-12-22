package io.adjoe.sdk.studio;

import io.adjoe.sdk.PlaytimeException;
import io.adjoe.sdk.studio.PlaytimeStudioException;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends PlaytimeStudioException.Errors {
    public a() {
        super("CAMPAIGN_ALREADY_INSTALLED", 5, null);
    }

    @Override // io.adjoe.sdk.studio.PlaytimeStudioException.Errors
    public final PlaytimeException.ErrorType getErrorType() {
        return PlaytimeException.ErrorType.SDK_CONFIG;
    }

    @Override // io.adjoe.sdk.studio.PlaytimeStudioException.Errors, io.adjoe.sdk.a
    public final String getMessage() {
        return "Calling the API that requires an campaign that have never been installed as an argument.";
    }
}
