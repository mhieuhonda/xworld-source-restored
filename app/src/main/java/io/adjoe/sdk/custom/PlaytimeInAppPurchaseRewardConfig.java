package io.adjoe.sdk.custom;

import androidx.compose.animation.f;
import io.adjoe.core.net.ff;
import io.adjoe.core.net.l6;
import io.adjoe.sdk.custom.PlaytimeInAppPurchaseReward;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0019\b\u0086\b\u0018\u0000 62\u00020\u0001:\u00016BK\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0013\u001a\u00020\u0004HÀ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0015J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0015J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0019Jb\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u0010J\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010\"\u001a\u00020\u00042\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010\u0012R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010\u0015R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b-\u0010+\u001a\u0004\b.\u0010\u0015R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b/\u0010+\u001a\u0004\b0\u0010\u0015R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u0010\u0019R\u0019\u0010\f\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b4\u00102\u001a\u0004\b5\u0010\u0019¨\u00067"}, d2 = {"Lio/adjoe/sdk/custom/PlaytimeInAppPurchaseRewardConfig;", "", "", "description", "", "isEnabled", "", "exchangeRate", "maxLimitPerCampaignUSD", "maxLimitPerCampaignCoins", "Lio/adjoe/sdk/custom/PlaytimeInAppPurchaseReward;", "completedRewards", "pendingRewards", "<init>", "(Ljava/lang/String;ZLjava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Lio/adjoe/sdk/custom/PlaytimeInAppPurchaseReward;Lio/adjoe/sdk/custom/PlaytimeInAppPurchaseReward;)V", "component1", "()Ljava/lang/String;", "component2$playtime_productionRelease", "()Z", "component2", "component3", "()Ljava/lang/Float;", "component4", "component5", "component6", "()Lio/adjoe/sdk/custom/PlaytimeInAppPurchaseReward;", "component7", "copy", "(Ljava/lang/String;ZLjava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Lio/adjoe/sdk/custom/PlaytimeInAppPurchaseReward;Lio/adjoe/sdk/custom/PlaytimeInAppPurchaseReward;)Lio/adjoe/sdk/custom/PlaytimeInAppPurchaseRewardConfig;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getDescription", "b", "Z", "isEnabled$playtime_productionRelease", "c", "Ljava/lang/Float;", "getExchangeRate", "d", "getMaxLimitPerCampaignUSD", "e", "getMaxLimitPerCampaignCoins", "f", "Lio/adjoe/sdk/custom/PlaytimeInAppPurchaseReward;", "getCompletedRewards", "g", "getPendingRewards", "Companion", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class PlaytimeInAppPurchaseRewardConfig {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final String description;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public final boolean isEnabled;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public final Float exchangeRate;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final Float maxLimitPerCampaignUSD;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final Float maxLimitPerCampaignCoins;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public final PlaytimeInAppPurchaseReward completedRewards;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public final PlaytimeInAppPurchaseReward pendingRewards;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lio/adjoe/sdk/custom/PlaytimeInAppPurchaseRewardConfig$Companion;", "", "()V", "fromJson", "Lio/adjoe/sdk/custom/PlaytimeInAppPurchaseRewardConfig;", "json", "Lorg/json/JSONObject;", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final PlaytimeInAppPurchaseRewardConfig fromJson(JSONObject json) {
            Float fValueOf = null;
            if (json == null) {
                return null;
            }
            Float fA = l6.a(json, "MaxLimitPerCampaignCoins");
            Float fA2 = l6.a(json, "ExchangeRate");
            Float fA3 = l6.a(json, "MaxLimitPerCampaignUSD");
            if (fA == null && fA3 != null && fA2 != null) {
                fValueOf = Float.valueOf(fA2.floatValue() * fA3.floatValue());
            }
            boolean zOptBoolean = json.optBoolean("IsEnabled", false);
            Float f10 = fA == null ? fValueOf : fA;
            String strA = ff.a(json.optString("Description"));
            PlaytimeInAppPurchaseReward.Companion companion = PlaytimeInAppPurchaseReward.INSTANCE;
            return new PlaytimeInAppPurchaseRewardConfig(strA, zOptBoolean, fA2, fA3, f10, companion.fromJson(json.optJSONObject("CompletedRewards")), companion.fromJson(json.optJSONObject("PendingRewards")));
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public PlaytimeInAppPurchaseRewardConfig(String str, boolean z10, Float f10, Float f11, Float f12, PlaytimeInAppPurchaseReward playtimeInAppPurchaseReward, PlaytimeInAppPurchaseReward playtimeInAppPurchaseReward2) {
        this.description = str;
        this.isEnabled = z10;
        this.exchangeRate = f10;
        this.maxLimitPerCampaignUSD = f11;
        this.maxLimitPerCampaignCoins = f12;
        this.completedRewards = playtimeInAppPurchaseReward;
        this.pendingRewards = playtimeInAppPurchaseReward2;
    }

    public static /* synthetic */ PlaytimeInAppPurchaseRewardConfig copy$default(PlaytimeInAppPurchaseRewardConfig playtimeInAppPurchaseRewardConfig, String str, boolean z10, Float f10, Float f11, Float f12, PlaytimeInAppPurchaseReward playtimeInAppPurchaseReward, PlaytimeInAppPurchaseReward playtimeInAppPurchaseReward2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = playtimeInAppPurchaseRewardConfig.description;
        }
        if ((i10 & 2) != 0) {
            z10 = playtimeInAppPurchaseRewardConfig.isEnabled;
        }
        if ((i10 & 4) != 0) {
            f10 = playtimeInAppPurchaseRewardConfig.exchangeRate;
        }
        if ((i10 & 8) != 0) {
            f11 = playtimeInAppPurchaseRewardConfig.maxLimitPerCampaignUSD;
        }
        if ((i10 & 16) != 0) {
            f12 = playtimeInAppPurchaseRewardConfig.maxLimitPerCampaignCoins;
        }
        if ((i10 & 32) != 0) {
            playtimeInAppPurchaseReward = playtimeInAppPurchaseRewardConfig.completedRewards;
        }
        if ((i10 & 64) != 0) {
            playtimeInAppPurchaseReward2 = playtimeInAppPurchaseRewardConfig.pendingRewards;
        }
        PlaytimeInAppPurchaseReward playtimeInAppPurchaseReward3 = playtimeInAppPurchaseReward;
        PlaytimeInAppPurchaseReward playtimeInAppPurchaseReward4 = playtimeInAppPurchaseReward2;
        Float f13 = f12;
        Float f14 = f10;
        return playtimeInAppPurchaseRewardConfig.copy(str, z10, f14, f11, f13, playtimeInAppPurchaseReward3, playtimeInAppPurchaseReward4);
    }

    public static final PlaytimeInAppPurchaseRewardConfig fromJson(JSONObject jSONObject) {
        return INSTANCE.fromJson(jSONObject);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component2$playtime_productionRelease, reason: from getter */
    public final boolean getIsEnabled() {
        return this.isEnabled;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Float getExchangeRate() {
        return this.exchangeRate;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Float getMaxLimitPerCampaignUSD() {
        return this.maxLimitPerCampaignUSD;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Float getMaxLimitPerCampaignCoins() {
        return this.maxLimitPerCampaignCoins;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final PlaytimeInAppPurchaseReward getCompletedRewards() {
        return this.completedRewards;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final PlaytimeInAppPurchaseReward getPendingRewards() {
        return this.pendingRewards;
    }

    @NotNull
    public final PlaytimeInAppPurchaseRewardConfig copy(String description, boolean isEnabled, Float exchangeRate, Float maxLimitPerCampaignUSD, Float maxLimitPerCampaignCoins, PlaytimeInAppPurchaseReward completedRewards, PlaytimeInAppPurchaseReward pendingRewards) {
        return new PlaytimeInAppPurchaseRewardConfig(description, isEnabled, exchangeRate, maxLimitPerCampaignUSD, maxLimitPerCampaignCoins, completedRewards, pendingRewards);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlaytimeInAppPurchaseRewardConfig)) {
            return false;
        }
        PlaytimeInAppPurchaseRewardConfig playtimeInAppPurchaseRewardConfig = (PlaytimeInAppPurchaseRewardConfig) other;
        return Intrinsics.areEqual(this.description, playtimeInAppPurchaseRewardConfig.description) && this.isEnabled == playtimeInAppPurchaseRewardConfig.isEnabled && Intrinsics.areEqual((Object) this.exchangeRate, (Object) playtimeInAppPurchaseRewardConfig.exchangeRate) && Intrinsics.areEqual((Object) this.maxLimitPerCampaignUSD, (Object) playtimeInAppPurchaseRewardConfig.maxLimitPerCampaignUSD) && Intrinsics.areEqual((Object) this.maxLimitPerCampaignCoins, (Object) playtimeInAppPurchaseRewardConfig.maxLimitPerCampaignCoins) && Intrinsics.areEqual(this.completedRewards, playtimeInAppPurchaseRewardConfig.completedRewards) && Intrinsics.areEqual(this.pendingRewards, playtimeInAppPurchaseRewardConfig.pendingRewards);
    }

    public final PlaytimeInAppPurchaseReward getCompletedRewards() {
        return this.completedRewards;
    }

    public final String getDescription() {
        return this.description;
    }

    public final Float getExchangeRate() {
        return this.exchangeRate;
    }

    public final Float getMaxLimitPerCampaignCoins() {
        return this.maxLimitPerCampaignCoins;
    }

    public final Float getMaxLimitPerCampaignUSD() {
        return this.maxLimitPerCampaignUSD;
    }

    public final PlaytimeInAppPurchaseReward getPendingRewards() {
        return this.pendingRewards;
    }

    public int hashCode() {
        String str = this.description;
        int iA = (f.a(this.isEnabled) + ((str == null ? 0 : str.hashCode()) * 31)) * 31;
        Float f10 = this.exchangeRate;
        int iHashCode = (iA + (f10 == null ? 0 : f10.hashCode())) * 31;
        Float f11 = this.maxLimitPerCampaignUSD;
        int iHashCode2 = (iHashCode + (f11 == null ? 0 : f11.hashCode())) * 31;
        Float f12 = this.maxLimitPerCampaignCoins;
        int iHashCode3 = (iHashCode2 + (f12 == null ? 0 : f12.hashCode())) * 31;
        PlaytimeInAppPurchaseReward playtimeInAppPurchaseReward = this.completedRewards;
        int iHashCode4 = (iHashCode3 + (playtimeInAppPurchaseReward == null ? 0 : playtimeInAppPurchaseReward.hashCode())) * 31;
        PlaytimeInAppPurchaseReward playtimeInAppPurchaseReward2 = this.pendingRewards;
        return iHashCode4 + (playtimeInAppPurchaseReward2 != null ? playtimeInAppPurchaseReward2.hashCode() : 0);
    }

    public final boolean isEnabled$playtime_productionRelease() {
        return this.isEnabled;
    }

    @NotNull
    public String toString() {
        return "PlaytimeInAppPurchaseRewardConfig(description=" + this.description + ", isEnabled=" + this.isEnabled + ", exchangeRate=" + this.exchangeRate + ", maxLimitPerCampaignUSD=" + this.maxLimitPerCampaignUSD + ", maxLimitPerCampaignCoins=" + this.maxLimitPerCampaignCoins + ", completedRewards=" + this.completedRewards + ", pendingRewards=" + this.pendingRewards + ')';
    }
}
