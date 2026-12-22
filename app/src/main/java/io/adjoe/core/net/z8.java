package io.adjoe.core.net;

import io.adjoe.logger.JoeLogger;
import io.adjoe.sdk.custom.PlaytimeCampaignListener;
import io.adjoe.sdk.custom.PlaytimeCampaignResponseError;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class z8 extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PlaytimeCampaignListener f26838a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z8(PlaytimeCampaignListener playtimeCampaignListener) {
        super(1);
        this.f26838a = playtimeCampaignListener;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Exception exc = (Exception) obj;
        String message = exc != null ? exc.getMessage() : null;
        ((JoeLogger) e7.f26033a.getValue()).info("An error occurred while fetching campaigns (7).").withTag(f7.f26059a).log();
        this.f26838a.onCampaignsReceivedError(new PlaytimeCampaignResponseError(new cb(exc, message)));
        return Unit.INSTANCE;
    }
}
