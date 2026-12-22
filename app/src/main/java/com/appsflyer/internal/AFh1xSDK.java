package com.appsflyer.internal;

import android.app.Activity;
import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.z;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class AFh1xSDK implements AFh1uSDK {
    private String AFKeystoreWrapper;

    private static String values(Activity activity) {
        Uri uriValues = AFc1eSDK.values(activity != null ? activity.getIntent() : null);
        String string = uriValues != null ? uriValues.toString() : null;
        if (string == null) {
            string = "";
        }
        if (AFInAppEventParameterName(string)) {
            return null;
        }
        return string;
    }

    @Override // com.appsflyer.internal.AFh1uSDK
    public final void AFInAppEventParameterName(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "");
        String str = this.AFKeystoreWrapper;
        if (str == null || str.length() == 0) {
            this.AFKeystoreWrapper = values(activity);
        }
    }

    @Override // com.appsflyer.internal.AFh1uSDK
    @NotNull
    public final String AFInAppEventType(Activity activity) {
        Uri referrer = (activity == null || activity.getIntent() == null) ? null : activity.getReferrer();
        String string = referrer != null ? referrer.toString() : null;
        return string == null ? "" : string;
    }

    @Override // com.appsflyer.internal.AFh1uSDK
    public final String valueOf(Activity activity) {
        String str = this.AFKeystoreWrapper;
        this.AFKeystoreWrapper = null;
        return (str == null || str.length() == 0) ? values(activity) : str;
    }

    private static boolean AFInAppEventParameterName(String str) {
        return z.startsWith$default(str, "android-app://", false, 2, null);
    }
}
