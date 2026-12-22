package io.adjoe.sdk;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lio/adjoe/sdk/PlaytimeCampaignsState;", "", "READY", "BLOCKED", "VPN_DETECTED", "GEO_MISMATCH", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class PlaytimeCampaignsState {
    public static final PlaytimeCampaignsState BLOCKED;
    public static final PlaytimeCampaignsState GEO_MISMATCH;
    public static final PlaytimeCampaignsState READY;
    public static final PlaytimeCampaignsState VPN_DETECTED;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ PlaytimeCampaignsState[] f27609a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ kotlin.enums.a f27610b;

    static {
        PlaytimeCampaignsState playtimeCampaignsState = new PlaytimeCampaignsState("READY", 0);
        READY = playtimeCampaignsState;
        PlaytimeCampaignsState playtimeCampaignsState2 = new PlaytimeCampaignsState("BLOCKED", 1);
        BLOCKED = playtimeCampaignsState2;
        PlaytimeCampaignsState playtimeCampaignsState3 = new PlaytimeCampaignsState("VPN_DETECTED", 2);
        VPN_DETECTED = playtimeCampaignsState3;
        PlaytimeCampaignsState playtimeCampaignsState4 = new PlaytimeCampaignsState("GEO_MISMATCH", 3);
        GEO_MISMATCH = playtimeCampaignsState4;
        PlaytimeCampaignsState[] playtimeCampaignsStateArr = {playtimeCampaignsState, playtimeCampaignsState2, playtimeCampaignsState3, playtimeCampaignsState4};
        f27609a = playtimeCampaignsStateArr;
        f27610b = kotlin.enums.b.enumEntries(playtimeCampaignsStateArr);
    }

    public PlaytimeCampaignsState(String str, int i10) {
    }

    @NotNull
    public static kotlin.enums.a getEntries() {
        return f27610b;
    }

    public static PlaytimeCampaignsState valueOf(String str) {
        return (PlaytimeCampaignsState) Enum.valueOf(PlaytimeCampaignsState.class, str);
    }

    public static PlaytimeCampaignsState[] values() {
        return (PlaytimeCampaignsState[]) f27609a.clone();
    }
}
