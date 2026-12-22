package com.appsflyer.internal;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class AFg1aSDK {
    public AFh1ySDK AFInAppEventParameterName;

    @NotNull
    public final Context AFKeystoreWrapper;

    public AFg1aSDK(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "");
        this.AFKeystoreWrapper = context;
    }
}
