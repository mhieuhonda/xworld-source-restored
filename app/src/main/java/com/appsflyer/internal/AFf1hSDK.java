package com.appsflyer.internal;

import android.util.Base64;
import com.appsflyer.AFLogger;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes3.dex */
public final class AFf1hSDK {
    public long AFInAppEventParameterName;
    public AFg1fSDK AFInAppEventType = AFInAppEventParameterName();
    public final AFd1xSDK AFKeystoreWrapper;
    public long valueOf;

    public AFf1hSDK(AFd1xSDK aFd1xSDK) {
        this.AFKeystoreWrapper = aFd1xSDK;
        this.valueOf = aFd1xSDK.AFInAppEventType("af_rc_timestamp", 0L);
        this.AFInAppEventParameterName = aFd1xSDK.AFInAppEventType("af_rc_max_age", 0L);
    }

    private AFg1fSDK AFInAppEventParameterName() {
        String strAFKeystoreWrapper = this.AFKeystoreWrapper.AFKeystoreWrapper("af_remote_config", (String) null);
        if (strAFKeystoreWrapper == null) {
            AFLogger.afDebugLog("CFG: No configuration found in cache");
            return null;
        }
        try {
            return new AFg1fSDK(new String(Base64.decode(strAFKeystoreWrapper, 2), Charset.defaultCharset()));
        } catch (Exception e10) {
            AFLogger.afErrorLog("CFG: Error reading malformed configuration from cache, requires fetching from remote again", e10, true);
            return null;
        }
    }
}
