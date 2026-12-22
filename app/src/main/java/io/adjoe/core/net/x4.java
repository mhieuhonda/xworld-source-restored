package io.adjoe.core.net;

import io.adjoe.sdk.custom.PlaytimeCPAConfig;
import io.adjoe.sdk.custom.PlaytimeInAppPurchaseRewardConfig;
import io.adjoe.sdk.internal.TimedRewardMultiplierConfig;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class x4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TimedRewardMultiplierConfig f26715a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final PlaytimeInAppPurchaseRewardConfig f26716b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f26717c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final PlaytimeCPAConfig f26718d;

    public x4(TimedRewardMultiplierConfig timedRewardMultiplierConfig, PlaytimeInAppPurchaseRewardConfig playtimeInAppPurchaseRewardConfig, Integer num, PlaytimeCPAConfig playtimeCPAConfig) {
        this.f26715a = timedRewardMultiplierConfig;
        this.f26716b = playtimeInAppPurchaseRewardConfig;
        this.f26717c = num;
        this.f26718d = playtimeCPAConfig;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x4)) {
            return false;
        }
        x4 x4Var = (x4) obj;
        return Intrinsics.areEqual(this.f26715a, x4Var.f26715a) && Intrinsics.areEqual(this.f26716b, x4Var.f26716b) && Intrinsics.areEqual(this.f26717c, x4Var.f26717c) && Intrinsics.areEqual(this.f26718d, x4Var.f26718d);
    }

    public final int hashCode() {
        TimedRewardMultiplierConfig timedRewardMultiplierConfig = this.f26715a;
        int iHashCode = (timedRewardMultiplierConfig == null ? 0 : timedRewardMultiplierConfig.hashCode()) * 31;
        PlaytimeInAppPurchaseRewardConfig playtimeInAppPurchaseRewardConfig = this.f26716b;
        int iHashCode2 = (iHashCode + (playtimeInAppPurchaseRewardConfig == null ? 0 : playtimeInAppPurchaseRewardConfig.hashCode())) * 31;
        Integer num = this.f26717c;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        PlaytimeCPAConfig playtimeCPAConfig = this.f26718d;
        return iHashCode3 + (playtimeCPAConfig != null ? playtimeCPAConfig.hashCode() : 0);
    }

    public final String toString() {
        return "EventConfigs(timedRewardMultiplierConfig=" + this.f26715a + ", inAppPurchaseRewardConfig=" + this.f26716b + ", secondsToNextLevel=" + this.f26717c + ", cpaConfig=" + this.f26718d + ')';
    }
}
