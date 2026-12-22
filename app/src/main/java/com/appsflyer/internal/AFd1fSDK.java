package com.appsflyer.internal;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class AFd1fSDK implements AFd1nSDK {

    @NotNull
    private final AFd1lSDK AFKeystoreWrapper;

    public AFd1fSDK(@NotNull AFd1lSDK aFd1lSDK) {
        Intrinsics.checkNotNullParameter(aFd1lSDK, "");
        this.AFKeystoreWrapper = aFd1lSDK;
    }

    @Override // com.appsflyer.internal.AFd1nSDK
    public final void AFInAppEventType(@NotNull byte[] bArr, Map<String, String> map, int i10) {
        Intrinsics.checkNotNullParameter(bArr, "");
        Intrinsics.checkNotNullParameter(bArr, "");
        if (new AFd1gSDK(bArr, map, androidx.credentials.o.PRIORITY_DEFAULT).values()) {
            this.AFKeystoreWrapper.AFKeystoreWrapper();
        }
    }
}
