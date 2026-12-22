package io.adjoe.sdk.custom;

import io.adjoe.sdk.internal.o;
import java.util.Calendar;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\r\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0012\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u000eR\u0017\u0010\u0015\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0014\u0010\u000eR\u0017\u0010\u001b\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u001e\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001d\u0010\u001aR\u0017\u0010!\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0018\u001a\u0004\b \u0010\u001aR\u0017\u0010$\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\"\u0010\u0010\u001a\u0004\b#\u0010\u000eR\u0017\u0010(\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010\bR\u0017\u0010+\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b)\u0010\u0018\u001a\u0004\b*\u0010\u001aR\u0017\u0010.\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b,\u0010\u0018\u001a\u0004\b-\u0010\u001aR\u0017\u00101\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b/\u0010\u0018\u001a\u0004\b0\u0010\u001aR\u0017\u00105\u001a\u0002028\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u0017\u00108\u001a\u0002028\u0006¢\u0006\f\n\u0004\b7\u00104\u001a\u0004\b8\u00106R\u0017\u0010;\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b9\u0010\u0010\u001a\u0004\b:\u0010\u000eR\u0017\u0010>\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b<\u0010\u0010\u001a\u0004\b=\u0010\u000e¨\u0006?"}, d2 = {"Lio/adjoe/sdk/custom/PlaytimeAdvancePlusEvent;", "", "Lorg/json/JSONObject;", "json", "<init>", "(Lorg/json/JSONObject;)V", "", "getTimedCoinsDurationInMillis", "()J", "", "installedAt", "calculateBoosterExpiresAt", "(Ljava/lang/String;)Ljava/lang/String;", "toString", "()Ljava/lang/String;", "a", "Ljava/lang/String;", "getName", "name", "b", "getDescription", "description", "", "c", "I", "getCoins", "()I", "coins", "d", "getCoinsWithoutPromotion", "coinsWithoutPromotion", "e", "getType", "type", "f", "getRewardedAt", "rewardedAt", "g", "J", "getTimedCoinsDuration", "timedCoinsDuration", "h", "getTimedCoins", "timedCoins", "i", "getRewardsCount", "rewardsCount", "j", "getCompletedRewards", "completedRewards", "", "k", "Z", "isRewardedForPromotion", "()Z", "l", "isTimed", "m", "getProcessAt", "processAt", "n", "getReceivedAt", "receivedAt", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPlaytimeAdvancePlusEvent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlaytimeAdvancePlusEvent.kt\nio/adjoe/sdk/custom/PlaytimeAdvancePlusEvent\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,85:1\n1#2:86\n*E\n"})
public final class PlaytimeAdvancePlusEvent {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final String name;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public final String description;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public final int coins;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final int coinsWithoutPromotion;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final int type;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public final String rewardedAt;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public final long timedCoinsDuration;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public final int timedCoins;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public final int rewardsCount;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    public final int completedRewards;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    public final boolean isRewardedForPromotion;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    public final boolean isTimed;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    public final String processAt;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    public final String receivedAt;

    public PlaytimeAdvancePlusEvent(@NotNull JSONObject json) throws JSONException {
        Intrinsics.checkNotNullParameter(json, "json");
        String string = json.getString("Name");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.name = string;
        String string2 = json.getString("Description");
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        this.description = string2;
        int i10 = json.getInt("Coins");
        this.coins = i10;
        this.coinsWithoutPromotion = json.optInt("CoinsWithoutPromotion", i10);
        this.type = json.optInt("Type");
        String strOptString = json.optString("RewardedAt");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        this.rewardedAt = strOptString;
        this.timedCoinsDuration = json.optLong("TimedCoinsDuration");
        this.timedCoins = json.optInt("TimedCoins");
        this.rewardsCount = json.optInt("RewardsCount");
        this.completedRewards = json.optInt("CompletedRewards");
        this.isRewardedForPromotion = json.optBoolean("IsRewardedForPromotion");
        this.isTimed = json.optBoolean("IsTimed");
        String strOptString2 = json.optString("ProcessAt");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        this.processAt = strOptString2;
        String strOptString3 = json.optString("ReceivedAt");
        Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
        this.receivedAt = strOptString3;
    }

    public final String calculateBoosterExpiresAt(String installedAt) {
        Date dateG;
        if (installedAt == null || (dateG = o.g(installedAt)) == null || this.timedCoinsDuration == 0) {
            return null;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(dateG);
        calendar.add(12, (int) this.timedCoinsDuration);
        return o.a(calendar.getTime());
    }

    public final int getCoins() {
        return this.coins;
    }

    public final int getCoinsWithoutPromotion() {
        return this.coinsWithoutPromotion;
    }

    public final int getCompletedRewards() {
        return this.completedRewards;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String getProcessAt() {
        return this.processAt;
    }

    @NotNull
    public final String getReceivedAt() {
        return this.receivedAt;
    }

    @NotNull
    public final String getRewardedAt() {
        return this.rewardedAt;
    }

    public final int getRewardsCount() {
        return this.rewardsCount;
    }

    public final int getTimedCoins() {
        return this.timedCoins;
    }

    public final long getTimedCoinsDuration() {
        return this.timedCoinsDuration;
    }

    public final long getTimedCoinsDurationInMillis() {
        return this.timedCoinsDuration * ((long) 60) * ((long) 1000);
    }

    public final int getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: isRewardedForPromotion, reason: from getter */
    public final boolean getIsRewardedForPromotion() {
        return this.isRewardedForPromotion;
    }

    /* JADX INFO: renamed from: isTimed, reason: from getter */
    public final boolean getIsTimed() {
        return this.isTimed;
    }

    @NotNull
    public String toString() {
        return "PlaytimeAdvancePlusEvent{name='" + this.name + "', description='" + this.description + "', coins=" + this.coins + ", type=" + this.type + ", rewardedAt='" + this.rewardedAt + "', timedCoinsDuration='" + this.timedCoinsDuration + "', timedCoins='" + this.timedCoins + "'rewardsCount='" + this.rewardsCount + "', completedRewards='" + this.completedRewards + "', isRewardedForPromotion='" + this.isRewardedForPromotion + "', isTimed='" + this.isTimed + "', processAt='" + this.processAt + "', receivedAt='" + this.receivedAt + "', coinsWithoutPromotion='" + this.coinsWithoutPromotion + "'}";
    }
}
