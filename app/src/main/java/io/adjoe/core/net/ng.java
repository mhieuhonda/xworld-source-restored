package io.adjoe.core.net;

import io.adjoe.storage.Storage;
import io.adjoe.utils.Time;
import io.adjoe.utils.TimeKt;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class ng {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final rg f26371a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b5 f26372b;

    public ng(rg viewTrackingTimeHolder, b5 executeEngagementConfigStateHolder) {
        Intrinsics.checkNotNullParameter(viewTrackingTimeHolder, "viewTrackingTimeHolder");
        Intrinsics.checkNotNullParameter(executeEngagementConfigStateHolder, "executeEngagementConfigStateHolder");
        this.f26371a = viewTrackingTimeHolder;
        this.f26372b = executeEngagementConfigStateHolder;
    }

    public final boolean a(String campaignAppId) {
        Intrinsics.checkNotNullParameter(campaignAppId, "campaignAppId");
        a();
        rg rgVar = this.f26371a;
        rgVar.getClass();
        Intrinsics.checkNotNullParameter(campaignAppId, "campaignAppId");
        Map map = rgVar.f26548b;
        Time time = map != null ? (Time) map.get(campaignAppId) : null;
        long minutes = time != null ? TimeKt.now().toMinutes() - time.toMinutes() : -1L;
        return minutes >= 0 && minutes < 30;
    }

    public final void a() {
        rg rgVar = this.f26371a;
        mg campaignIsValid = new mg(this);
        rgVar.getClass();
        Intrinsics.checkNotNullParameter(campaignIsValid, "campaignIsValid");
        Map mapEmptyMap = rgVar.f26548b;
        if (mapEmptyMap == null) {
            mapEmptyMap = kotlin.collections.c1.emptyMap();
        }
        HashMap map = new HashMap(mapEmptyMap);
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            Object next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            if (!((Boolean) campaignIsValid.invoke(((Map.Entry) next).getValue())).booleanValue()) {
                it.remove();
            }
        }
        Storage.trySetObjectMap$default(rgVar.f26547a, "viewedCampaigns", map, Time.class, false, 8, null);
        rgVar.f26548b = map;
    }
}
