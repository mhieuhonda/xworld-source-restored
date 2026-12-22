package io.adjoe.sdk.custom;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\bH&¨\u0006\t"}, d2 = {"Lio/adjoe/sdk/custom/PlaytimeCampaignListener;", "", "onCampaignsReceived", "", "response", "Lio/adjoe/sdk/custom/PlaytimeCampaignResponse;", "onCampaignsReceivedError", "error", "Lio/adjoe/sdk/custom/PlaytimeCampaignResponseError;", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface PlaytimeCampaignListener {
    void onCampaignsReceived(PlaytimeCampaignResponse response);

    void onCampaignsReceivedError(PlaytimeCampaignResponseError error);
}
