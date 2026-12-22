package com.appsflyer.internal;

import android.content.pm.PackageManager;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public interface AFb1hSDK {
    void AFInAppEventParameterName();

    void AFInAppEventParameterName(@NotNull String str, @NotNull String... strArr);

    void AFInAppEventType();

    void AFInAppEventType(@NotNull String str, int i10, @NotNull String str2);

    void AFInAppEventType(@NotNull Throwable th2);

    void AFKeystoreWrapper();

    void AFKeystoreWrapper(@NotNull String str, @NotNull String str2);

    boolean afRDLog();

    void valueOf();

    void values();

    void values(String str);

    void values(String str, PackageManager packageManager, AFd1pSDK aFd1pSDK);

    void values(@NotNull String str, @NotNull String str2);
}
