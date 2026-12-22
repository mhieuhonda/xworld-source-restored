package pro.xworld.usagewindow;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lpro/xworld/usagewindow/Status;", "", "<init>", "(Ljava/lang/String;I)V", "HOME_CHECK_BACKGROUND", "HOME_CHECK_FOREROUND", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Status {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ Status[] $VALUES;
    public static final Status HOME_CHECK_BACKGROUND = new Status("HOME_CHECK_BACKGROUND", 0);
    public static final Status HOME_CHECK_FOREROUND = new Status("HOME_CHECK_FOREROUND", 1);

    private static final /* synthetic */ Status[] $values() {
        return new Status[]{HOME_CHECK_BACKGROUND, HOME_CHECK_FOREROUND};
    }

    static {
        Status[] statusArr$values = $values();
        $VALUES = statusArr$values;
        $ENTRIES = kotlin.enums.b.enumEntries(statusArr$values);
    }

    private Status(String str, int i10) {
    }

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static Status valueOf(String str) {
        return (Status) Enum.valueOf(Status.class, str);
    }

    public static Status[] values() {
        return (Status[]) $VALUES.clone();
    }
}
