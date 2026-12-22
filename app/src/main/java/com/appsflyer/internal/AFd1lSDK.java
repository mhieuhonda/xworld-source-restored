package com.appsflyer.internal;

import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public interface AFd1lSDK {
    boolean AFInAppEventParameterName(@NotNull String... strArr);

    int AFInAppEventType();

    String AFInAppEventType(@NotNull Throwable th2, @NotNull String str);

    void AFInAppEventType(int i10, int i11);

    boolean AFKeystoreWrapper();

    @NotNull
    List<AFd1qSDK> valueOf();
}
