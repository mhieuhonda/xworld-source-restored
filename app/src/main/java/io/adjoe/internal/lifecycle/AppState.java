package io.adjoe.internal.lifecycle;

import kotlin.Metadata;
import kotlin.enums.a;
import kotlin.enums.b;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lio/adjoe/internal/lifecycle/AppState;", "", "(Ljava/lang/String;I)V", "FOREGROUND", "BACKGROUND", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AppState {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ AppState[] $VALUES;
    public static final AppState FOREGROUND = new AppState("FOREGROUND", 0);
    public static final AppState BACKGROUND = new AppState("BACKGROUND", 1);

    private static final /* synthetic */ AppState[] $values() {
        return new AppState[]{FOREGROUND, BACKGROUND};
    }

    static {
        AppState[] appStateArr$values = $values();
        $VALUES = appStateArr$values;
        $ENTRIES = b.enumEntries(appStateArr$values);
    }

    private AppState(String str, int i10) {
    }

    @NotNull
    public static a getEntries() {
        return $ENTRIES;
    }

    public static AppState valueOf(String str) {
        return (AppState) Enum.valueOf(AppState.class, str);
    }

    public static AppState[] values() {
        return (AppState[]) $VALUES.clone();
    }
}
