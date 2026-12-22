package io.adjoe.core.net;

import io.adjoe.monitoring.AsyncTimer;
import io.adjoe.sdk.studio.PlaytimeDeeplinkListener;
import io.adjoe.sdk.studio.PlaytimeResponseError;

/* JADX INFO: loaded from: classes6.dex */
public final class m9 implements PlaytimeDeeplinkListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PlaytimeDeeplinkListener f26324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AsyncTimer f26325b;

    public m9(PlaytimeDeeplinkListener playtimeDeeplinkListener, AsyncTimer asyncTimer) {
        this.f26324a = playtimeDeeplinkListener;
        this.f26325b = asyncTimer;
    }

    @Override // io.adjoe.sdk.studio.PlaytimeDeeplinkListener
    public final void onError(PlaytimeResponseError playtimeResponseError) {
        this.f26324a.onError(playtimeResponseError);
        this.f26325b.finish(true);
    }

    @Override // io.adjoe.sdk.studio.PlaytimeDeeplinkListener
    public final void onOpened() {
        this.f26324a.onOpened();
        AsyncTimer.DefaultImpls.finish$default(this.f26325b, false, 1, null);
    }
}
