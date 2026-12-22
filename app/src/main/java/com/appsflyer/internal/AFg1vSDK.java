package com.appsflyer.internal;

import android.app.Activity;
import android.content.Intent;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class AFg1vSDK {

    @NotNull
    public final String AFKeystoreWrapper;
    public final Intent valueOf;
    public final String values;

    public AFg1vSDK(@NotNull Activity activity, @NotNull AFh1uSDK aFh1uSDK) {
        Intrinsics.checkNotNullParameter(activity, "");
        Intrinsics.checkNotNullParameter(aFh1uSDK, "");
        this.valueOf = activity.getIntent();
        this.AFKeystoreWrapper = aFh1uSDK.AFInAppEventType(activity);
        this.values = aFh1uSDK.valueOf(activity);
    }
}
