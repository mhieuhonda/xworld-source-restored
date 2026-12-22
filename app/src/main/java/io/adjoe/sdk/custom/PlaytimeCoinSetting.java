package io.adjoe.sdk.custom;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u000e\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\f\u0010\b\u001a\u0004\b\r\u0010\n¨\u0006\u000f"}, d2 = {"Lio/adjoe/sdk/custom/PlaytimeCoinSetting;", "", "Lorg/json/JSONObject;", "json", "<init>", "(Lorg/json/JSONObject;)V", "", "a", "I", "getDay", "()I", "day", "b", "getCoins", "coins", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class PlaytimeCoinSetting {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final int day;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public final int coins;

    public PlaytimeCoinSetting(@NotNull JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        this.day = json.getInt("Day");
        this.coins = json.getInt("Coins");
    }

    public final int getCoins() {
        return this.coins;
    }

    public final int getDay() {
        return this.day;
    }
}
