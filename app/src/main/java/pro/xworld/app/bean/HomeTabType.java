package pro.xworld.app.bean;

import kotlin.Metadata;
import kotlin.enums.a;
import kotlin.enums.b;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u000b"}, d2 = {"Lpro/xworld/app/bean/HomeTabType;", "", "identifier", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getIdentifier", "()Ljava/lang/String;", "XWORLD", "WEB", "Companion", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class HomeTabType {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ HomeTabType[] $VALUES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    @NotNull
    private final String identifier;
    public static final HomeTabType XWORLD = new HomeTabType("XWORLD", 0, "xworld");
    public static final HomeTabType WEB = new HomeTabType("WEB", 1, "web");

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lpro/xworld/app/bean/HomeTabType$Companion;", "", "<init>", "()V", "fromOrdinal", "Lpro/xworld/app/bean/HomeTabType;", "ordinal", "", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final HomeTabType fromOrdinal(int ordinal) {
            if (ordinal < 0 || ordinal >= HomeTabType.values().length) {
                return null;
            }
            return HomeTabType.values()[ordinal];
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ HomeTabType[] $values() {
        return new HomeTabType[]{XWORLD, WEB};
    }

    static {
        HomeTabType[] homeTabTypeArr$values = $values();
        $VALUES = homeTabTypeArr$values;
        $ENTRIES = b.enumEntries(homeTabTypeArr$values);
        INSTANCE = new Companion(null);
    }

    private HomeTabType(String str, int i10, String str2) {
        this.identifier = str2;
    }

    @NotNull
    public static a getEntries() {
        return $ENTRIES;
    }

    public static HomeTabType valueOf(String str) {
        return (HomeTabType) Enum.valueOf(HomeTabType.class, str);
    }

    public static HomeTabType[] values() {
        return (HomeTabType[]) $VALUES.clone();
    }

    @NotNull
    public final String getIdentifier() {
        return this.identifier;
    }
}
