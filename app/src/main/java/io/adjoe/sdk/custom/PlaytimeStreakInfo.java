package io.adjoe.sdk.custom;

import com.facebook.internal.AnalyticsEvents;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u000f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0013\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lio/adjoe/sdk/custom/PlaytimeStreakInfo;", "", "Lorg/json/JSONObject;", "json", "<init>", "(Lorg/json/JSONObject;)V", "", "Lio/adjoe/sdk/custom/PlaytimeCoinSetting;", "getCoinSettings", "()Ljava/util/List;", "", "a", "I", "getLastAchievedDay", "()I", "lastAchievedDay", "", "b", "Z", "isFailed", "()Z", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class PlaytimeStreakInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final int lastAchievedDay;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public final boolean isFailed;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f27738c;

    public PlaytimeStreakInfo(@NotNull JSONObject json) throws JSONException {
        Intrinsics.checkNotNullParameter(json, "json");
        this.lastAchievedDay = json.getInt("LastAchievedDay");
        this.isFailed = json.getBoolean(AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_FAILED);
        this.f27738c = new ArrayList();
        JSONArray jSONArray = json.getJSONArray("CoinSettings");
        int length = jSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i10);
            Intrinsics.checkNotNull(jSONObject);
            this.f27738c.add(new PlaytimeCoinSetting(jSONObject));
        }
    }

    @NotNull
    public final List<PlaytimeCoinSetting> getCoinSettings() {
        return this.f27738c;
    }

    public final int getLastAchievedDay() {
        return this.lastAchievedDay;
    }

    /* JADX INFO: renamed from: isFailed, reason: from getter */
    public final boolean getIsFailed() {
        return this.isFailed;
    }
}
