package com.appsflyer.internal;

import java.util.Map;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public interface AFf1eSDK {
    void AFInAppEventParameterName(@NotNull Map<String, Object> map, String str);

    void AFInAppEventType(@NotNull AFa1oSDK aFa1oSDK);

    void AFKeystoreWrapper(@NotNull AFa1oSDK aFa1oSDK, int i10, String str);

    void AFKeystoreWrapper(@NotNull Map<String, Object> map, int i10, int i11);

    void AFKeystoreWrapper(@NotNull Map<String, Object> map, AFc1bSDK aFc1bSDK);

    long valueOf();

    void valueOf(@NotNull AFa1oSDK aFa1oSDK, String str, AFc1aSDK aFc1aSDK);

    void valueOf(@NotNull Map<String, Object> map);

    void values(@NotNull Map<String, Object> map);

    void values(@NotNull Map<String, Object> map, boolean z10, @NotNull Function0<String> function0);
}
