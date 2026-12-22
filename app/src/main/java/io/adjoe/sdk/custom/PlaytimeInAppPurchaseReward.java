package io.adjoe.sdk.custom;

import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import io.adjoe.sdk.custom.PlaytimeInAppPurchaseRewardEvent;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u001f\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ,\u0010\r\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\f¨\u0006\u001f"}, d2 = {"Lio/adjoe/sdk/custom/PlaytimeInAppPurchaseReward;", "", "", "Lio/adjoe/sdk/custom/PlaytimeInAppPurchaseRewardEvent;", DbParams.TABLE_EVENTS, "", "totalCoins", "<init>", "(Ljava/util/List;Ljava/lang/Integer;)V", "component1", "()Ljava/util/List;", "component2", "()Ljava/lang/Integer;", "copy", "(Ljava/util/List;Ljava/lang/Integer;)Lio/adjoe/sdk/custom/PlaytimeInAppPurchaseReward;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "getEvents", "b", "Ljava/lang/Integer;", "getTotalCoins", "Companion", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class PlaytimeInAppPurchaseReward {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final List events;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public final Integer totalCoins;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lio/adjoe/sdk/custom/PlaytimeInAppPurchaseReward$Companion;", "", "()V", "fromJson", "Lio/adjoe/sdk/custom/PlaytimeInAppPurchaseReward;", "json", "Lorg/json/JSONObject;", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final PlaytimeInAppPurchaseReward fromJson(JSONObject json) throws JSONException {
            Integer numValueOf = null;
            if (json == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArrayOptJSONArray = json.optJSONArray("Events");
            if (jSONArrayOptJSONArray == null) {
                jSONArrayOptJSONArray = new JSONArray();
            }
            int length = jSONArrayOptJSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                JSONObject jSONObject = jSONArrayOptJSONArray.getJSONObject(i10);
                PlaytimeInAppPurchaseRewardEvent.Companion companion = PlaytimeInAppPurchaseRewardEvent.INSTANCE;
                Intrinsics.checkNotNull(jSONObject);
                arrayList.add(companion.fromJson(jSONObject));
            }
            Intrinsics.checkNotNullParameter(json, "<this>");
            Intrinsics.checkNotNullParameter("TotalCoins", v8.a.DID_METHOD_KEY);
            try {
                numValueOf = Integer.valueOf(json.getInt("TotalCoins"));
            } catch (Exception unused) {
            }
            return new PlaytimeInAppPurchaseReward(arrayList, numValueOf);
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public PlaytimeInAppPurchaseReward(@NotNull List<PlaytimeInAppPurchaseRewardEvent> events, Integer num) {
        Intrinsics.checkNotNullParameter(events, "events");
        this.events = events;
        this.totalCoins = num;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlaytimeInAppPurchaseReward copy$default(PlaytimeInAppPurchaseReward playtimeInAppPurchaseReward, List list, Integer num, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = playtimeInAppPurchaseReward.events;
        }
        if ((i10 & 2) != 0) {
            num = playtimeInAppPurchaseReward.totalCoins;
        }
        return playtimeInAppPurchaseReward.copy(list, num);
    }

    public static final PlaytimeInAppPurchaseReward fromJson(JSONObject jSONObject) {
        return INSTANCE.fromJson(jSONObject);
    }

    @NotNull
    public final List<PlaytimeInAppPurchaseRewardEvent> component1() {
        return this.events;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getTotalCoins() {
        return this.totalCoins;
    }

    @NotNull
    public final PlaytimeInAppPurchaseReward copy(@NotNull List<PlaytimeInAppPurchaseRewardEvent> events, Integer totalCoins) {
        Intrinsics.checkNotNullParameter(events, "events");
        return new PlaytimeInAppPurchaseReward(events, totalCoins);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlaytimeInAppPurchaseReward)) {
            return false;
        }
        PlaytimeInAppPurchaseReward playtimeInAppPurchaseReward = (PlaytimeInAppPurchaseReward) other;
        return Intrinsics.areEqual(this.events, playtimeInAppPurchaseReward.events) && Intrinsics.areEqual(this.totalCoins, playtimeInAppPurchaseReward.totalCoins);
    }

    @NotNull
    public final List<PlaytimeInAppPurchaseRewardEvent> getEvents() {
        return this.events;
    }

    public final Integer getTotalCoins() {
        return this.totalCoins;
    }

    public int hashCode() {
        int iHashCode = this.events.hashCode() * 31;
        Integer num = this.totalCoins;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    @NotNull
    public String toString() {
        return "PlaytimeInAppPurchaseReward(events=" + this.events + ", totalCoins=" + this.totalCoins + ')';
    }
}
