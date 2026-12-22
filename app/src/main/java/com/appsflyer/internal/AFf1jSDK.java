package com.appsflyer.internal;

import com.appsflyer.AFLogger;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class AFf1jSDK {
    private static final long values = TimeUnit.HOURS.toSeconds(24);
    private final AFd1vSDK AFInAppEventParameterName;
    private final AFf1hSDK valueOf;

    public AFf1jSDK(AFd1vSDK aFd1vSDK, AFf1hSDK aFf1hSDK) {
        this.AFInAppEventParameterName = aFd1vSDK;
        this.valueOf = aFf1hSDK;
    }

    public final boolean AFInAppEventType() {
        return Boolean.parseBoolean(this.AFInAppEventParameterName.values("com.appsflyer.rc.staging"));
    }

    public final boolean AFKeystoreWrapper() {
        if (this.valueOf.AFInAppEventType == null) {
            AFLogger.afInfoLog("CFG: active config is missing - fetching from CDN");
            return true;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        AFf1hSDK aFf1hSDK = this.valueOf;
        return jCurrentTimeMillis - aFf1hSDK.valueOf > TimeUnit.SECONDS.toMillis(aFf1hSDK.AFInAppEventParameterName);
    }

    public final boolean valueOf() {
        return Boolean.parseBoolean(this.AFInAppEventParameterName.values("com.appsflyer.rc.sandbox"));
    }

    public final long values() {
        String strValues = this.AFInAppEventParameterName.values("com.appsflyer.rc.cache.max-age-fallback");
        if (strValues == null) {
            return values;
        }
        try {
            return Long.parseLong(strValues);
        } catch (NumberFormatException e10) {
            StringBuilder sb2 = new StringBuilder("Can't read maxAgeFallback from Manifest: ");
            sb2.append(e10.getMessage());
            AFLogger.afErrorLog(sb2.toString(), e10);
            return values;
        }
    }
}
