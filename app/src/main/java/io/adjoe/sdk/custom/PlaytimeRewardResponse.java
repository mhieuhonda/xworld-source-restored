package io.adjoe.sdk.custom;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u001f\b\u0010\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006B\u000f\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tR\u0010\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lio/adjoe/sdk/custom/PlaytimeRewardResponse;", "", "reward", "", "availablePayoutCoins", "alreadySpentCoins", "(III)V", "json", "Lorg/json/JSONObject;", "(Lorg/json/JSONObject;)V", "Companion", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class PlaytimeRewardResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final PlaytimeRewardResponse f27735a = new PlaytimeRewardResponse(0, 0, 0);
    public final int alreadySpentCoins;
    public final int availablePayoutCoins;
    public final int reward;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lio/adjoe/sdk/custom/PlaytimeRewardResponse$Companion;", "", "()V", "EMPTY", "Lio/adjoe/sdk/custom/PlaytimeRewardResponse;", "getEMPTY", "()Lio/adjoe/sdk/custom/PlaytimeRewardResponse;", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final PlaytimeRewardResponse getEMPTY() {
            return PlaytimeRewardResponse.f27735a;
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public PlaytimeRewardResponse(int i10, int i11, int i12) {
        this.reward = i10;
        this.availablePayoutCoins = i11;
        this.alreadySpentCoins = i12;
    }

    public PlaytimeRewardResponse(@NotNull JSONObject json) throws JSONException {
        Intrinsics.checkNotNullParameter(json, "json");
        this.reward = json.getInt("CoinsSum");
        this.availablePayoutCoins = json.getInt("AvailablePayoutCoins");
        this.alreadySpentCoins = json.getInt("AlreadySpentCoins");
    }
}
