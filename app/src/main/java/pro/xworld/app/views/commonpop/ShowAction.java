package pro.xworld.app.views.commonpop;

import com.tapjoy.TJAdUnitConstants;
import kotlin.Metadata;
import kotlin.enums.b;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lpro/xworld/app/views/commonpop/ShowAction;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "APPEAR", "SWITCH", "CLOSE", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ShowAction {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ ShowAction[] $VALUES;

    @NotNull
    private final String value;
    public static final ShowAction APPEAR = new ShowAction("APPEAR", 0, "appear");
    public static final ShowAction SWITCH = new ShowAction("SWITCH", 1, "switch");
    public static final ShowAction CLOSE = new ShowAction("CLOSE", 2, TJAdUnitConstants.String.CLOSE);

    private static final /* synthetic */ ShowAction[] $values() {
        return new ShowAction[]{APPEAR, SWITCH, CLOSE};
    }

    static {
        ShowAction[] showActionArr$values = $values();
        $VALUES = showActionArr$values;
        $ENTRIES = b.enumEntries(showActionArr$values);
    }

    private ShowAction(String str, int i10, String str2) {
        this.value = str2;
    }

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static ShowAction valueOf(String str) {
        return (ShowAction) Enum.valueOf(ShowAction.class, str);
    }

    public static ShowAction[] values() {
        return (ShowAction[]) $VALUES.clone();
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }
}
