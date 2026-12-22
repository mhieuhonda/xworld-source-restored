package com.reown.android.internal.common.model;

import kotlin.Metadata;
import kotlin.enums.a;
import kotlin.enums.b;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/reown/android/internal/common/model/TransportType;", "", "<init>", "(Ljava/lang/String;I)V", "RELAY", "LINK_MODE", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TransportType {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ TransportType[] $VALUES;
    public static final TransportType RELAY = new TransportType("RELAY", 0);
    public static final TransportType LINK_MODE = new TransportType("LINK_MODE", 1);

    private static final /* synthetic */ TransportType[] $values() {
        return new TransportType[]{RELAY, LINK_MODE};
    }

    static {
        TransportType[] transportTypeArr$values = $values();
        $VALUES = transportTypeArr$values;
        $ENTRIES = b.enumEntries(transportTypeArr$values);
    }

    private TransportType(String str, int i10) {
    }

    @NotNull
    public static a getEntries() {
        return $ENTRIES;
    }

    public static TransportType valueOf(String str) {
        return (TransportType) Enum.valueOf(TransportType.class, str);
    }

    public static TransportType[] values() {
        return (TransportType[]) $VALUES.clone();
    }
}
