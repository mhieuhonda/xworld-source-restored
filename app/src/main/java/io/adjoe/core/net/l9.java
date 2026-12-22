package io.adjoe.core.net;

import io.adjoe.monitoring.AsyncTimer;
import io.adjoe.sdk.studio.PlaytimeCampaignsListener;
import io.adjoe.sdk.studio.PlaytimeCampaignsResponse;
import io.adjoe.sdk.studio.PlaytimeResponseError;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class l9 implements PlaytimeCampaignsListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PlaytimeCampaignsListener f26300a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AsyncTimer f26301b;

    public l9(PlaytimeCampaignsListener playtimeCampaignsListener, AsyncTimer asyncTimer) {
        this.f26300a = playtimeCampaignsListener;
        this.f26301b = asyncTimer;
    }

    @Override // io.adjoe.sdk.studio.PlaytimeCampaignsListener
    public final void onError(PlaytimeResponseError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        this.f26300a.onError(error);
        this.f26301b.finish(true);
    }

    @Override // io.adjoe.sdk.studio.PlaytimeCampaignsListener
    public final void onReceived(PlaytimeCampaignsResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        this.f26300a.onReceived(response);
        AsyncTimer.DefaultImpls.finish$default(this.f26301b, false, 1, null);
    }
}
