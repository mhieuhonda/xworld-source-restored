package com.reown.foundation.di;

import kotlin.Metadata;
import kotlin.enums.a;
import kotlin.enums.b;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/reown/foundation/di/FoundationDITags;", "", "<init>", "(Ljava/lang/String;I)V", "MOSHI", "INTERCEPTOR", "OK_HTTP", "RELAY_SERVICE", "SCARLET", "MSG_ADAPTER", "MANUAL_CONNECTION_CONTROLLER", "MANUAL_LIFECYCLE", "foundation"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FoundationDITags {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ FoundationDITags[] $VALUES;
    public static final FoundationDITags MOSHI = new FoundationDITags("MOSHI", 0);
    public static final FoundationDITags INTERCEPTOR = new FoundationDITags("INTERCEPTOR", 1);
    public static final FoundationDITags OK_HTTP = new FoundationDITags("OK_HTTP", 2);
    public static final FoundationDITags RELAY_SERVICE = new FoundationDITags("RELAY_SERVICE", 3);
    public static final FoundationDITags SCARLET = new FoundationDITags("SCARLET", 4);
    public static final FoundationDITags MSG_ADAPTER = new FoundationDITags("MSG_ADAPTER", 5);
    public static final FoundationDITags MANUAL_CONNECTION_CONTROLLER = new FoundationDITags("MANUAL_CONNECTION_CONTROLLER", 6);
    public static final FoundationDITags MANUAL_LIFECYCLE = new FoundationDITags("MANUAL_LIFECYCLE", 7);

    private static final /* synthetic */ FoundationDITags[] $values() {
        return new FoundationDITags[]{MOSHI, INTERCEPTOR, OK_HTTP, RELAY_SERVICE, SCARLET, MSG_ADAPTER, MANUAL_CONNECTION_CONTROLLER, MANUAL_LIFECYCLE};
    }

    static {
        FoundationDITags[] foundationDITagsArr$values = $values();
        $VALUES = foundationDITagsArr$values;
        $ENTRIES = b.enumEntries(foundationDITagsArr$values);
    }

    private FoundationDITags(String str, int i10) {
    }

    @NotNull
    public static a getEntries() {
        return $ENTRIES;
    }

    public static FoundationDITags valueOf(String str) {
        return (FoundationDITags) Enum.valueOf(FoundationDITags.class, str);
    }

    public static FoundationDITags[] values() {
        return (FoundationDITags[]) $VALUES.clone();
    }
}
