package uniffi.yttrium;

import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes8.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u0000 \u00062\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0006B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0007"}, d2 = {"Luniffi/yttrium/AssetType;", "", "(Ljava/lang/String;I)V", "NATIVE", "ERC20", "ERC721", "Companion", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AssetType {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ AssetType[] $VALUES;
    public static final AssetType NATIVE = new AssetType("NATIVE", 0);
    public static final AssetType ERC20 = new AssetType("ERC20", 1);
    public static final AssetType ERC721 = new AssetType("ERC721", 2);

    private static final /* synthetic */ AssetType[] $values() {
        return new AssetType[]{NATIVE, ERC20, ERC721};
    }

    static {
        AssetType[] assetTypeArr$values = $values();
        $VALUES = assetTypeArr$values;
        $ENTRIES = kotlin.enums.b.enumEntries(assetTypeArr$values);
        INSTANCE = new Companion(null);
    }

    private AssetType(String str, int i10) {
    }

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static AssetType valueOf(String str) {
        return (AssetType) Enum.valueOf(AssetType.class, str);
    }

    public static AssetType[] values() {
        return (AssetType[]) $VALUES.clone();
    }
}
