package io.adjoe.sdk.custom;

import io.adjoe.core.net.ff;
import io.adjoe.sdk.internal.o;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u0000 !2\u00020\u0001:\u0001!B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ4\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\nR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b \u0010\f¨\u0006\""}, d2 = {"Lio/adjoe/sdk/custom/PlaytimeInAppPurchaseRewardEvent;", "", "", "coins", "Ljava/util/Date;", "processAt", "receivedAt", "<init>", "(Ljava/lang/Integer;Ljava/util/Date;Ljava/util/Date;)V", "component1", "()Ljava/lang/Integer;", "component2", "()Ljava/util/Date;", "component3", "copy", "(Ljava/lang/Integer;Ljava/util/Date;Ljava/util/Date;)Lio/adjoe/sdk/custom/PlaytimeInAppPurchaseRewardEvent;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Integer;", "getCoins", "b", "Ljava/util/Date;", "getProcessAt", "c", "getReceivedAt", "Companion", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class PlaytimeInAppPurchaseRewardEvent {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final Integer coins;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public final Date processAt;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public final Date receivedAt;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lio/adjoe/sdk/custom/PlaytimeInAppPurchaseRewardEvent$Companion;", "", "()V", "fromJson", "Lio/adjoe/sdk/custom/PlaytimeInAppPurchaseRewardEvent;", "json", "Lorg/json/JSONObject;", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final PlaytimeInAppPurchaseRewardEvent fromJson(@NotNull JSONObject json) {
            Integer numValueOf;
            Intrinsics.checkNotNullParameter(json, "json");
            Intrinsics.checkNotNullParameter(json, "<this>");
            Intrinsics.checkNotNullParameter("Coins", v8.a.DID_METHOD_KEY);
            try {
                numValueOf = Integer.valueOf(json.getInt("Coins"));
            } catch (Exception unused) {
                numValueOf = null;
            }
            return new PlaytimeInAppPurchaseRewardEvent(numValueOf, o.g(ff.a(json.optString("ProcessAt"))), o.g(ff.a(json.optString("ReceivedAt"))));
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public PlaytimeInAppPurchaseRewardEvent(Integer num, Date date, Date date2) {
        this.coins = num;
        this.processAt = date;
        this.receivedAt = date2;
    }

    public static /* synthetic */ PlaytimeInAppPurchaseRewardEvent copy$default(PlaytimeInAppPurchaseRewardEvent playtimeInAppPurchaseRewardEvent, Integer num, Date date, Date date2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = playtimeInAppPurchaseRewardEvent.coins;
        }
        if ((i10 & 2) != 0) {
            date = playtimeInAppPurchaseRewardEvent.processAt;
        }
        if ((i10 & 4) != 0) {
            date2 = playtimeInAppPurchaseRewardEvent.receivedAt;
        }
        return playtimeInAppPurchaseRewardEvent.copy(num, date, date2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getCoins() {
        return this.coins;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Date getProcessAt() {
        return this.processAt;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Date getReceivedAt() {
        return this.receivedAt;
    }

    @NotNull
    public final PlaytimeInAppPurchaseRewardEvent copy(Integer coins, Date processAt, Date receivedAt) {
        return new PlaytimeInAppPurchaseRewardEvent(coins, processAt, receivedAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlaytimeInAppPurchaseRewardEvent)) {
            return false;
        }
        PlaytimeInAppPurchaseRewardEvent playtimeInAppPurchaseRewardEvent = (PlaytimeInAppPurchaseRewardEvent) other;
        return Intrinsics.areEqual(this.coins, playtimeInAppPurchaseRewardEvent.coins) && Intrinsics.areEqual(this.processAt, playtimeInAppPurchaseRewardEvent.processAt) && Intrinsics.areEqual(this.receivedAt, playtimeInAppPurchaseRewardEvent.receivedAt);
    }

    public final Integer getCoins() {
        return this.coins;
    }

    public final Date getProcessAt() {
        return this.processAt;
    }

    public final Date getReceivedAt() {
        return this.receivedAt;
    }

    public int hashCode() {
        Integer num = this.coins;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Date date = this.processAt;
        int iHashCode2 = (iHashCode + (date == null ? 0 : date.hashCode())) * 31;
        Date date2 = this.receivedAt;
        return iHashCode2 + (date2 != null ? date2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PlaytimeInAppPurchaseRewardEvent(coins=" + this.coins + ", processAt=" + this.processAt + ", receivedAt=" + this.receivedAt + ')';
    }
}
