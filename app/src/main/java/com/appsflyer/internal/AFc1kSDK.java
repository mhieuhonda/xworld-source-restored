package com.appsflyer.internal;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.annotation.NonNull;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerConversionListener;
import com.appsflyer.deeplink.DeepLink;
import com.appsflyer.deeplink.DeepLinkListener;
import com.appsflyer.deeplink.DeepLinkResult;
import com.appsflyer.internal.AFe1jSDK.AnonymousClass4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class AFc1kSDK {
    public static Intent values;
    public DeepLinkListener AFInAppEventParameterName;
    public String AFInAppEventType;
    public long AFLogger;
    private final AFd1pSDK afDebugLog;
    public String[] afRDLog;
    public Map<String, String> valueOf;

    @NonNull
    public List<List<String>> AFKeystoreWrapper = new ArrayList();

    @NonNull
    public final List<String> afInfoLog = new ArrayList();

    public AFc1kSDK(@NonNull AFd1pSDK aFd1pSDK) {
        this.afDebugLog = aFd1pSDK;
    }

    private Uri AFInAppEventType(Object obj, Iterator<String> it) {
        while (obj != JSONObject.NULL) {
            if (!it.hasNext()) {
                Uri uri = Uri.parse(obj.toString());
                if (uri == null || uri.getScheme() == null || uri.getHost() == null) {
                    return null;
                }
                return uri;
            }
            try {
                obj = new JSONObject(obj.toString()).get(it.next());
            } catch (JSONException e10) {
                AFLogger.afErrorLogForExcManagerOnly("recursiveSearch error", e10);
                return null;
            }
        }
        return null;
    }

    public final void AFInAppEventParameterName(String str, DeepLinkResult.Error error) {
        if (this.AFInAppEventParameterName == null) {
            AFInAppEventType(str);
        } else {
            AFLogger.afDebugLog("[DDL] Error occurred: ".concat(String.valueOf(str)));
            valueOf(new DeepLinkResult(null, error));
        }
    }

    public final void valueOf(Map<String, Object> map, Intent intent, Context context) {
        AFd1rSDK aFd1rSDK = (AFd1rSDK) this.afDebugLog;
        if (context != null) {
            aFd1rSDK.AFInAppEventType.AFInAppEventType = context.getApplicationContext();
        }
        if (!values(intent, context, map) && this.AFInAppEventParameterName != null && this.afDebugLog.valueOf().valueOf.AFKeystoreWrapper("appsFlyerCount", 0) == 0 && !this.afDebugLog.values().AFKeystoreWrapper("ddl_sent")) {
            AFc1oSDK aFc1oSDK = new AFc1oSDK(this.afDebugLog);
            AFe1jSDK aFe1jSDKAfWarnLog = this.afDebugLog.afWarnLog();
            aFe1jSDKAfWarnLog.AFInAppEventParameterName.execute(aFe1jSDKAfWarnLog.new AnonymousClass4(new AFe1aSDK(aFc1oSDK)));
        }
        this.afDebugLog.values().valueOf("ddl_sent", true);
    }

    public final void values(Context context, Map<String, Object> map, Uri uri) {
        AFf1ySDK aFf1ySDK = new AFf1ySDK(context, map, uri, this.afInfoLog);
        AFb1tSDK.AFKeystoreWrapper().AFInAppEventType(context);
        AFe1jSDK aFe1jSDKAfWarnLog = this.afDebugLog.afWarnLog();
        aFe1jSDKAfWarnLog.AFInAppEventParameterName.execute(aFe1jSDKAfWarnLog.new AnonymousClass4(aFf1ySDK));
        values = null;
    }

    private static void values(Map<String, String> map) {
        AppsFlyerConversionListener appsFlyerConversionListener = AFb1tSDK.AFKeystoreWrapper().AFInAppEventParameterName;
        if (appsFlyerConversionListener != null) {
            try {
                StringBuilder sb2 = new StringBuilder("Calling onAppOpenAttribution with:\n");
                sb2.append(map.toString());
                AFLogger.afDebugLog(sb2.toString());
                appsFlyerConversionListener.onAppOpenAttribution(map);
            } catch (Throwable th2) {
                AFLogger.afErrorLog(th2.getLocalizedMessage(), th2);
            }
        }
    }

    private static void AFInAppEventType(String str) {
        AppsFlyerConversionListener appsFlyerConversionListener = AFb1tSDK.AFKeystoreWrapper().AFInAppEventParameterName;
        if (appsFlyerConversionListener != null) {
            try {
                AFLogger.afDebugLog("Calling onAppOpenAttributionFailure with: ".concat(String.valueOf(str)));
                appsFlyerConversionListener.onAttributionFailure(str);
            } catch (Throwable th2) {
                AFLogger.afErrorLog(th2.getLocalizedMessage(), th2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0074 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[LOOP:0: B:21:0x0046->B:63:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean values(android.content.Intent r10, android.content.Context r11, java.util.Map<java.lang.String, java.lang.Object> r12) {
        /*
            Method dump skipped, instruction units count: 310
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFc1kSDK.values(android.content.Intent, android.content.Context, java.util.Map):boolean");
    }

    public final void valueOf(Map<String, String> map) {
        DeepLinkResult deepLinkResult;
        if (this.AFInAppEventParameterName != null) {
            try {
                try {
                    DeepLink deepLinkAFKeystoreWrapper = DeepLink.AFKeystoreWrapper(map);
                    deepLinkAFKeystoreWrapper.AFInAppEventParameterName.put("is_deferred", false);
                    deepLinkResult = new DeepLinkResult(deepLinkAFKeystoreWrapper, null);
                } catch (JSONException e10) {
                    AFLogger.afErrorLog("[DDL] Error occurred", e10, true);
                    deepLinkResult = new DeepLinkResult(null, DeepLinkResult.Error.UNEXPECTED);
                }
                valueOf(deepLinkResult);
                return;
            } catch (Throwable th2) {
                valueOf(new DeepLinkResult(null, null));
                throw th2;
            }
        }
        values(map);
    }

    public final void valueOf(DeepLinkResult deepLinkResult) {
        if (this.AFInAppEventParameterName != null) {
            StringBuilder sb2 = new StringBuilder("[DDL] Calling onDeepLinking with:\n");
            sb2.append(deepLinkResult.toString());
            AFLogger.afDebugLog(sb2.toString());
            try {
                this.AFInAppEventParameterName.onDeepLinking(deepLinkResult);
                return;
            } catch (Throwable th2) {
                AFLogger.afErrorLog(th2.getLocalizedMessage(), th2);
                return;
            }
        }
        AFLogger.afDebugLog("[DDL] skipping, no callback registered");
    }
}
