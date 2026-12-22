package com.appsflyer.internal;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class AFg1cSDK {
    public final String AFInAppEventType;
    public final String AFKeystoreWrapper;

    @NotNull
    public final String valueOf;
    private final boolean values;

    public AFg1cSDK(@NotNull String str, String str2, String str3, boolean z10) {
        Intrinsics.checkNotNullParameter(str, "");
        this.valueOf = str;
        this.AFInAppEventType = str2;
        this.AFKeystoreWrapper = str3;
        this.values = z10;
    }

    public final boolean values() {
        return this.values;
    }
}
