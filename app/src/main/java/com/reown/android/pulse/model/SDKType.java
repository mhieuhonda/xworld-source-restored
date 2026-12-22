package com.reown.android.pulse.model;

import kotlin.Metadata;
import kotlin.enums.a;
import kotlin.enums.b;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/reown/android/pulse/model/SDKType;", "", "type", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getType", "()Ljava/lang/String;", "APPKIT", "EVENTS", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SDKType {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ SDKType[] $VALUES;
    public static final SDKType APPKIT = new SDKType("APPKIT", 0, "appkit");
    public static final SDKType EVENTS = new SDKType("EVENTS", 1, "events_sdk");

    @NotNull
    private final String type;

    private static final /* synthetic */ SDKType[] $values() {
        return new SDKType[]{APPKIT, EVENTS};
    }

    static {
        SDKType[] sDKTypeArr$values = $values();
        $VALUES = sDKTypeArr$values;
        $ENTRIES = b.enumEntries(sDKTypeArr$values);
    }

    private SDKType(String str, int i10, String str2) {
        this.type = str2;
    }

    @NotNull
    public static a getEntries() {
        return $ENTRIES;
    }

    public static SDKType valueOf(String str) {
        return (SDKType) Enum.valueOf(SDKType.class, str);
    }

    public static SDKType[] values() {
        return (SDKType[]) $VALUES.clone();
    }

    @NotNull
    public final String getType() {
        return this.type;
    }
}
