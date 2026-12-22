package com.appsflyer.internal;

import com.appsflyer.AFLogger;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AFh1qSDK extends AFh1mSDK {
    private AFd1vSDK AFInAppEventParameterName;

    public AFh1qSDK(String str, String str2, AFd1vSDK aFd1vSDK, Runnable runnable) {
        super(str, str2, runnable);
        this.AFInAppEventParameterName = aFd1vSDK;
    }

    public final boolean AFKeystoreWrapper() {
        if (this.AFInAppEventParameterName.valueOf.AFKeystoreWrapper("appsFlyerCount", 0) <= 0) {
            return true;
        }
        AFLogger.afRDLog("Install referrer will not load, the counter > 1, ");
        return false;
    }
}
