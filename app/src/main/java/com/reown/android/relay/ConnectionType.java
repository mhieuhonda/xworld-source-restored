package com.reown.android.relay;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/reown/android/relay/ConnectionType;", "", "<init>", "(Ljava/lang/String;I)V", "AUTOMATIC", "MANUAL", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ConnectionType {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ ConnectionType[] $VALUES;
    public static final ConnectionType AUTOMATIC = new ConnectionType("AUTOMATIC", 0);
    public static final ConnectionType MANUAL = new ConnectionType("MANUAL", 1);

    private static final /* synthetic */ ConnectionType[] $values() {
        return new ConnectionType[]{AUTOMATIC, MANUAL};
    }

    static {
        ConnectionType[] connectionTypeArr$values = $values();
        $VALUES = connectionTypeArr$values;
        $ENTRIES = kotlin.enums.b.enumEntries(connectionTypeArr$values);
    }

    private ConnectionType(String str, int i10) {
    }

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static ConnectionType valueOf(String str) {
        return (ConnectionType) Enum.valueOf(ConnectionType.class, str);
    }

    public static ConnectionType[] values() {
        return (ConnectionType[]) $VALUES.clone();
    }
}
