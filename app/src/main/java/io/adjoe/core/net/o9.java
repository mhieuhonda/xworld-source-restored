package io.adjoe.core.net;

import io.adjoe.monitoring.AsyncTimer;
import io.adjoe.sdk.studio.PlaytimeOpenInstalledCampaignListener;
import io.adjoe.sdk.studio.PlaytimeResponseError;

/* JADX INFO: loaded from: classes6.dex */
public final class o9 implements PlaytimeOpenInstalledCampaignListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AsyncTimer f26386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PlaytimeOpenInstalledCampaignListener f26387b;

    public o9(AsyncTimer asyncTimer, PlaytimeOpenInstalledCampaignListener playtimeOpenInstalledCampaignListener) {
        this.f26386a = asyncTimer;
        this.f26387b = playtimeOpenInstalledCampaignListener;
    }

    @Override // io.adjoe.sdk.studio.PlaytimeOpenInstalledCampaignListener
    public final void onError(PlaytimeResponseError playtimeResponseError) {
        this.f26386a.finish(true);
        this.f26387b.onError(playtimeResponseError);
    }

    @Override // io.adjoe.sdk.studio.PlaytimeOpenInstalledCampaignListener
    public final void onOpened() {
        AsyncTimer.DefaultImpls.finish$default(this.f26386a, false, 1, null);
        this.f26387b.onOpened();
    }
}
