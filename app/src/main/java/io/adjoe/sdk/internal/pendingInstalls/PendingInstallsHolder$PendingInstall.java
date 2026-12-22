package io.adjoe.sdk.internal.pendingInstalls;

import io.adjoe.joshi.JsonClass;
import io.adjoe.sdk.studio.PlaytimeCampaign;
import io.adjoe.utils.Time;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@JsonClass
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0000\n\u0000\b\u0001\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"io/adjoe/sdk/internal/pendingInstalls/PendingInstallsHolder$PendingInstall", "", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class PendingInstallsHolder$PendingInstall {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Time f27855a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public PlaytimeCampaign f27856b;

    public PendingInstallsHolder$PendingInstall(Time time, PlaytimeCampaign campaign) {
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(campaign, "campaign");
        this.f27855a = time;
        this.f27856b = campaign;
    }
}
