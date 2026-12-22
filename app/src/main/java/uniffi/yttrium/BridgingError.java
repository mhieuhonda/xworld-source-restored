package uniffi.yttrium;

import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes8.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\n"}, d2 = {"Luniffi/yttrium/BridgingError;", "", "(Ljava/lang/String;I)V", "ASSET_NOT_SUPPORTED", "NO_ROUTES_AVAILABLE", "INSUFFICIENT_FUNDS", "INSUFFICIENT_GAS_FUNDS", "TRANSACTION_SIMULATION_FAILED", "UNKNOWN", "Companion", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class BridgingError {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ BridgingError[] $VALUES;
    public static final BridgingError ASSET_NOT_SUPPORTED = new BridgingError("ASSET_NOT_SUPPORTED", 0);
    public static final BridgingError NO_ROUTES_AVAILABLE = new BridgingError("NO_ROUTES_AVAILABLE", 1);
    public static final BridgingError INSUFFICIENT_FUNDS = new BridgingError("INSUFFICIENT_FUNDS", 2);
    public static final BridgingError INSUFFICIENT_GAS_FUNDS = new BridgingError("INSUFFICIENT_GAS_FUNDS", 3);
    public static final BridgingError TRANSACTION_SIMULATION_FAILED = new BridgingError("TRANSACTION_SIMULATION_FAILED", 4);
    public static final BridgingError UNKNOWN = new BridgingError("UNKNOWN", 5);

    private static final /* synthetic */ BridgingError[] $values() {
        return new BridgingError[]{ASSET_NOT_SUPPORTED, NO_ROUTES_AVAILABLE, INSUFFICIENT_FUNDS, INSUFFICIENT_GAS_FUNDS, TRANSACTION_SIMULATION_FAILED, UNKNOWN};
    }

    static {
        BridgingError[] bridgingErrorArr$values = $values();
        $VALUES = bridgingErrorArr$values;
        $ENTRIES = kotlin.enums.b.enumEntries(bridgingErrorArr$values);
        INSTANCE = new Companion(null);
    }

    private BridgingError(String str, int i10) {
    }

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static BridgingError valueOf(String str) {
        return (BridgingError) Enum.valueOf(BridgingError.class, str);
    }

    public static BridgingError[] values() {
        return (BridgingError[]) $VALUES.clone();
    }
}
