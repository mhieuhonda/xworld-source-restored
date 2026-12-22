package com.appsflyer.internal;

import android.content.pm.PackageItemInfo;
import android.os.Bundle;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;

/* JADX INFO: loaded from: classes3.dex */
public final class AFd1vSDK {
    private static String AFInAppEventParameterName = "275";
    private Bundle AFInAppEventType = null;
    public final AFd1tSDK AFKeystoreWrapper;
    public final AFd1xSDK valueOf;

    public AFd1vSDK(AFd1tSDK aFd1tSDK, AFd1xSDK aFd1xSDK) {
        this.AFKeystoreWrapper = aFd1tSDK;
        this.valueOf = aFd1xSDK;
    }

    public static String AFInAppEventParameterName() {
        StringBuilder sb2 = new StringBuilder("version: 6.12.5 (build ");
        sb2.append(AFInAppEventParameterName);
        sb2.append(")");
        return sb2.toString();
    }

    public static String AFInAppEventType() {
        return AppsFlyerProperties.getInstance().getString(AppsFlyerProperties.APP_USER_ID);
    }

    public final boolean AFKeystoreWrapper(String str) {
        String strValues = values(str);
        if (strValues != null) {
            return Boolean.parseBoolean(strValues);
        }
        return false;
    }

    public final String values(String str) {
        Object obj;
        try {
            if (this.AFInAppEventType == null) {
                this.AFInAppEventType = ((PackageItemInfo) this.AFKeystoreWrapper.AFInAppEventType.getPackageManager().getApplicationInfo(this.AFKeystoreWrapper.AFInAppEventType.getPackageName(), 128)).metaData;
            }
            Bundle bundle = this.AFInAppEventType;
            if (bundle == null || (obj = bundle.get(str)) == null) {
                return null;
            }
            return obj.toString();
        } catch (Throwable th2) {
            StringBuilder sb2 = new StringBuilder("Could not load manifest metadata!");
            sb2.append(th2.getMessage());
            AFLogger.afErrorLog(sb2.toString(), th2);
            return null;
        }
    }

    public final String AFKeystoreWrapper() {
        String string = AppsFlyerProperties.getInstance().getString(AppsFlyerProperties.CHANNEL);
        if (string == null) {
            string = values("CHANNEL");
        }
        if (string == null || !string.equals("")) {
            return string;
        }
        return null;
    }
}
