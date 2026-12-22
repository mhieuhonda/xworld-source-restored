package io.adjoe.core.net;

import io.adjoe.logger.JoeLogger;
import io.adjoe.sdk.PlaytimeInitialisationListener;
import io.adjoe.sdk.internal.StartupInitializer;

/* JADX INFO: loaded from: classes6.dex */
public final class ef implements PlaytimeInitialisationListener {
    @Override // io.adjoe.sdk.PlaytimeInitialisationListener
    public final void onInitialisationError(Exception exc) {
        JoeLogger.Log logWithTag = ((JoeLogger) e7.f26033a.getValue()).error("Playtime auto init failed").withTag(StartupInitializer.f27776a);
        if (exc == null) {
            exc = new Exception("Unknown init error");
        }
        logWithTag.withError(exc).log();
    }

    @Override // io.adjoe.sdk.PlaytimeInitialisationListener
    public final void onInitialisationFinished() {
        ((JoeLogger) e7.f26033a.getValue()).trace("Playtime auto init is done").withTag(StartupInitializer.f27776a).log();
        d6.f25984a = true;
    }
}
