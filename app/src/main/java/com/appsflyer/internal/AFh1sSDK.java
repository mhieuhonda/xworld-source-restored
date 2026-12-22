package com.appsflyer.internal;

import com.appsflyer.internal.AFh1mSDK;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AFh1sSDK extends AFh1mSDK {
    public AFh1sSDK(String str, String str2, Runnable runnable) {
        super(str, str2, runnable);
    }

    public final void AFInAppEventParameterName(AFd1xSDK aFd1xSDK, AFc1hSDK<Map<String, Object>> aFc1hSDK) {
        if (AFb1tSDK.AFKeystoreWrapper().valueOf(aFd1xSDK, false) > 0 || !aFc1hSDK.AFInAppEventType()) {
            return;
        }
        aFc1hSDK.AFInAppEventType.AFInAppEventType().execute(aFc1hSDK.values);
        this.afRDLog = System.currentTimeMillis();
        this.afDebugLog = AFh1mSDK.AFa1ySDK.STARTED;
        addObserver(new AFh1mSDK.AnonymousClass5());
    }
}
