package com.reown.sign.client;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"com/reown/sign/client/Sign$ConnectionType", "", "Lcom/reown/sign/client/Sign$ConnectionType;", "<init>", "(Ljava/lang/String;I)V", "AUTOMATIC", "MANUAL", "sign_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Sign$ConnectionType {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ Sign$ConnectionType[] $VALUES;
    public static final Sign$ConnectionType AUTOMATIC = new Sign$ConnectionType("AUTOMATIC", 0);
    public static final Sign$ConnectionType MANUAL = new Sign$ConnectionType("MANUAL", 1);

    private static final /* synthetic */ Sign$ConnectionType[] $values() {
        return new Sign$ConnectionType[]{AUTOMATIC, MANUAL};
    }

    static {
        Sign$ConnectionType[] sign$ConnectionTypeArr$values = $values();
        $VALUES = sign$ConnectionTypeArr$values;
        $ENTRIES = kotlin.enums.b.enumEntries(sign$ConnectionTypeArr$values);
    }

    private Sign$ConnectionType(String str, int i10) {
    }

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static Sign$ConnectionType valueOf(String str) {
        return (Sign$ConnectionType) Enum.valueOf(Sign$ConnectionType.class, str);
    }

    public static Sign$ConnectionType[] values() {
        return (Sign$ConnectionType[]) $VALUES.clone();
    }
}
