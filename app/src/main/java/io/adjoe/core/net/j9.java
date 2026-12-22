package io.adjoe.core.net;

import io.adjoe.sdk.PlaytimeInitialisationListener;

/* JADX INFO: loaded from: classes6.dex */
public final class j9 implements PlaytimeInitialisationListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PlaytimeInitialisationListener f26240a;

    public j9(PlaytimeInitialisationListener playtimeInitialisationListener) {
        this.f26240a = playtimeInitialisationListener;
    }

    @Override // io.adjoe.sdk.PlaytimeInitialisationListener
    public final void onInitialisationError(Exception exc) {
        PlaytimeInitialisationListener playtimeInitialisationListener = this.f26240a;
        if (playtimeInitialisationListener != null) {
            playtimeInitialisationListener.onInitialisationError(exc);
        }
        k9.a();
    }

    @Override // io.adjoe.sdk.PlaytimeInitialisationListener
    public final void onInitialisationFinished() {
        PlaytimeInitialisationListener playtimeInitialisationListener = this.f26240a;
        if (playtimeInitialisationListener != null) {
            playtimeInitialisationListener.onInitialisationFinished();
        }
        k9.a();
    }
}
