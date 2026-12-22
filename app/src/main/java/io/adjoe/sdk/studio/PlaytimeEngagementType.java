package io.adjoe.sdk.studio;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003¨\u0006\u0004"}, d2 = {"Lio/adjoe/sdk/studio/PlaytimeEngagementType;", "", "DEFAULT", "ENGAGED", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class PlaytimeEngagementType {
    public static final PlaytimeEngagementType DEFAULT;
    public static final PlaytimeEngagementType ENGAGED;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ PlaytimeEngagementType[] f27979a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ kotlin.enums.a f27980b;

    static {
        PlaytimeEngagementType playtimeEngagementType = new PlaytimeEngagementType("DEFAULT", 0);
        DEFAULT = playtimeEngagementType;
        PlaytimeEngagementType playtimeEngagementType2 = new PlaytimeEngagementType("ENGAGED", 1);
        ENGAGED = playtimeEngagementType2;
        PlaytimeEngagementType[] playtimeEngagementTypeArr = {playtimeEngagementType, playtimeEngagementType2};
        f27979a = playtimeEngagementTypeArr;
        f27980b = kotlin.enums.b.enumEntries(playtimeEngagementTypeArr);
    }

    public PlaytimeEngagementType(String str, int i10) {
    }

    @NotNull
    public static kotlin.enums.a getEntries() {
        return f27980b;
    }

    public static PlaytimeEngagementType valueOf(String str) {
        return (PlaytimeEngagementType) Enum.valueOf(PlaytimeEngagementType.class, str);
    }

    public static PlaytimeEngagementType[] values() {
        return (PlaytimeEngagementType[]) f27979a.clone();
    }
}
