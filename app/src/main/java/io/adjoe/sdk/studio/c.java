package io.adjoe.sdk.studio;

import io.adjoe.sdk.PlaytimeException;
import io.adjoe.sdk.studio.PlaytimeStudioException;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends PlaytimeStudioException.Errors {
    public c() {
        super("DISABLED_STUDIO_INTEGRATION", 0, null);
    }

    @Override // io.adjoe.sdk.studio.PlaytimeStudioException.Errors
    public final PlaytimeException.ErrorType getErrorType() {
        return PlaytimeException.ErrorType.SDK_CONFIG;
    }

    @Override // io.adjoe.sdk.studio.PlaytimeStudioException.Errors, io.adjoe.sdk.a
    public final String getMessage() {
        return "Studio integration is not enabled for your app. Check the integration steps in adjoe's documentation to enable it. Contact adjoe TAM to find out if you are eligible for this integration.";
    }
}
