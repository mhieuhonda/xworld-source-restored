package io.adjoe.sdk;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lio/adjoe/sdk/PlaytimeGender;", "", "MALE", "FEMALE", "UNKNOWN", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class PlaytimeGender {
    public static final PlaytimeGender FEMALE;
    public static final PlaytimeGender MALE;
    public static final PlaytimeGender UNKNOWN;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ PlaytimeGender[] f27631a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ kotlin.enums.a f27632b;

    static {
        PlaytimeGender playtimeGender = new PlaytimeGender("MALE", 0);
        MALE = playtimeGender;
        PlaytimeGender playtimeGender2 = new PlaytimeGender("FEMALE", 1);
        FEMALE = playtimeGender2;
        PlaytimeGender playtimeGender3 = new PlaytimeGender("UNKNOWN", 2);
        UNKNOWN = playtimeGender3;
        PlaytimeGender[] playtimeGenderArr = {playtimeGender, playtimeGender2, playtimeGender3};
        f27631a = playtimeGenderArr;
        f27632b = kotlin.enums.b.enumEntries(playtimeGenderArr);
    }

    public PlaytimeGender(String str, int i10) {
    }

    @NotNull
    public static kotlin.enums.a getEntries() {
        return f27632b;
    }

    public static PlaytimeGender valueOf(String str) {
        return (PlaytimeGender) Enum.valueOf(PlaytimeGender.class, str);
    }

    public static PlaytimeGender[] values() {
        return (PlaytimeGender[]) f27631a.clone();
    }
}
