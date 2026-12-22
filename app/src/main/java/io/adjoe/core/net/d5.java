package io.adjoe.core.net;

import io.adjoe.sdk.studio.PlaytimeExecuteEngagementListener;
import io.adjoe.sdk.studio.PlaytimeResponseError;
import io.adjoe.storage.Storage;
import io.adjoe.utils.Time;
import io.adjoe.utils.TimeKt;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class d5 extends g1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PlaytimeExecuteEngagementListener f25981b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l5 f25982c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f25983d;

    public d5(PlaytimeExecuteEngagementListener playtimeExecuteEngagementListener, l5 l5Var, String str) {
        this.f25981b = playtimeExecuteEngagementListener;
        this.f25982c = l5Var;
        this.f25983d = str;
    }

    @Override // io.adjoe.core.net.g1
    public final void a(JSONObject jSONObject) {
        this.f25981b.onFinished();
        ng ngVar = this.f25982c.f26295c;
        String campaignAppId = this.f25983d;
        ngVar.getClass();
        Intrinsics.checkNotNullParameter(campaignAppId, "campaignAppId");
        if (ngVar.a(campaignAppId)) {
            return;
        }
        Time viewedAt = TimeKt.now();
        rg rgVar = ngVar.f26371a;
        rgVar.getClass();
        Intrinsics.checkNotNullParameter(campaignAppId, "campaignAppId");
        Intrinsics.checkNotNullParameter(viewedAt, "viewedAt");
        Map mapEmptyMap = rgVar.f26548b;
        if (mapEmptyMap == null) {
            mapEmptyMap = kotlin.collections.c1.emptyMap();
        }
        HashMap map = new HashMap(mapEmptyMap);
        map.put(campaignAppId, viewedAt);
        Storage.trySetObjectMap$default(rgVar.f26547a, "viewedCampaigns", map, Time.class, false, 8, null);
        rgVar.f26548b = map;
    }

    @Override // io.adjoe.core.net.g1
    public final void a(x5 error) {
        Intrinsics.checkNotNullParameter(error, "error");
        this.f25981b.onError(new PlaytimeResponseError(error));
    }
}
