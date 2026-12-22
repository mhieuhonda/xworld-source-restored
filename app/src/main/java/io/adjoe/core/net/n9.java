package io.adjoe.core.net;

import io.adjoe.monitoring.AsyncTimer;
import io.adjoe.sdk.studio.PlaytimeOpenStoreListener;
import io.adjoe.sdk.studio.PlaytimeResponseError;

/* JADX INFO: loaded from: classes6.dex */
public final class n9 implements PlaytimeOpenStoreListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PlaytimeOpenStoreListener f26362a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AsyncTimer f26363b;

    public n9(PlaytimeOpenStoreListener playtimeOpenStoreListener, AsyncTimer asyncTimer) {
        this.f26362a = playtimeOpenStoreListener;
        this.f26363b = asyncTimer;
    }

    @Override // io.adjoe.sdk.studio.PlaytimeOpenStoreListener
    public final void onAlreadyClicking() {
        this.f26362a.onAlreadyClicking();
        this.f26363b.finish(true);
    }

    @Override // io.adjoe.sdk.studio.PlaytimeOpenStoreListener
    public final void onError(PlaytimeResponseError playtimeResponseError) {
        this.f26362a.onError(playtimeResponseError);
        this.f26363b.finish(true);
    }

    @Override // io.adjoe.sdk.studio.PlaytimeOpenStoreListener
    public final void onFinished() {
        this.f26362a.onFinished();
        AsyncTimer.DefaultImpls.finish$default(this.f26363b, false, 1, null);
    }
}
