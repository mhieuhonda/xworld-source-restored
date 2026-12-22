package com.appsflyer.share;

import android.content.Context;
import com.appsflyer.AFInAppEventParameterName;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerLib;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.CreateOneLinkHttpTask;
import com.appsflyer.internal.AFb1aSDK;
import com.appsflyer.internal.AFb1tSDK;
import com.appsflyer.internal.AFd1pSDK;
import com.appsflyer.internal.AFe1bSDK;
import com.appsflyer.internal.AFe1jSDK;
import com.appsflyer.internal.AFe1jSDK.AnonymousClass4;
import com.appsflyer.internal.AFi1uSDK;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import org.apache.http.HttpHost;

/* JADX INFO: loaded from: classes3.dex */
public class LinkGenerator {
    String AFInAppEventParameterName;
    private final String AFInAppEventType;
    private String AFKeystoreWrapper;
    private String AFLogger;
    private String AFLogger$LogLevel;
    private final Map<String, String> AFVersionDeclaration = new HashMap();
    private String afDebugLog;
    private String afErrorLog;
    private String afInfoLog;
    private String afRDLog;
    private String afWarnLog;
    private String valueOf;
    String values;

    public interface ResponseListener {
        void onResponse(String str);

        void onResponseError(String str);
    }

    public LinkGenerator(String str) {
        this.AFInAppEventType = str;
    }

    private Map<String, String> values() {
        HashMap map = new HashMap();
        map.put("pid", this.AFInAppEventType);
        String str = this.afDebugLog;
        if (str != null) {
            map.put("af_referrer_uid", str);
        }
        String str2 = this.valueOf;
        if (str2 != null) {
            map.put(AFInAppEventParameterName.AF_CHANNEL, str2);
        }
        String str3 = this.afErrorLog;
        if (str3 != null) {
            map.put("af_referrer_customer_id", str3);
        }
        String str4 = this.AFKeystoreWrapper;
        if (str4 != null) {
            map.put("c", str4);
        }
        String str5 = this.AFLogger;
        if (str5 != null) {
            map.put("af_referrer_name", str5);
        }
        String str6 = this.afInfoLog;
        if (str6 != null) {
            map.put("af_referrer_image_url", str6);
        }
        if (this.AFLogger$LogLevel != null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.AFLogger$LogLevel);
            String str7 = this.afRDLog;
            if (str7 != null) {
                this.afRDLog = str7.replaceFirst("^[/]", "");
                sb2.append(this.AFLogger$LogLevel.endsWith("/") ? "" : "/");
                sb2.append(this.afRDLog);
            }
            map.put("af_dp", sb2.toString());
        }
        for (Map.Entry<String, String> entry : this.AFVersionDeclaration.entrySet()) {
            map.put(entry.getKey(), entry.getValue());
        }
        return AFb1aSDK.values(map);
    }

    public LinkGenerator addParameter(String str, String str2) {
        this.AFVersionDeclaration.put(str, str2);
        return this;
    }

    public LinkGenerator addParameters(Map<String, String> map) {
        if (map != null) {
            this.AFVersionDeclaration.putAll(map);
        }
        return this;
    }

    public String generateLink() {
        StringBuilder sb2 = new StringBuilder();
        String str = this.AFInAppEventParameterName;
        if (str == null || !str.startsWith(HttpHost.DEFAULT_SCHEME_NAME)) {
            sb2.append(String.format(AFi1uSDK.valueOf, AppsFlyerLib.getInstance().getHostPrefix(), AFb1tSDK.AFKeystoreWrapper().getHostName()));
        } else {
            sb2.append(this.AFInAppEventParameterName);
        }
        if (this.values != null) {
            sb2.append('/');
            sb2.append(this.values);
        }
        Map<String, String> mapValues = values();
        StringBuilder sb3 = new StringBuilder();
        for (Map.Entry<String, String> entry : mapValues.entrySet()) {
            if (sb3.length() == 0) {
                sb3.append('?');
            } else {
                sb3.append('&');
            }
            sb3.append(entry.getKey());
            sb3.append('=');
            sb3.append(entry.getValue());
        }
        sb2.append(sb3.toString());
        return sb2.toString();
    }

    public String getBrandDomain() {
        return this.afWarnLog;
    }

    public String getCampaign() {
        return this.AFKeystoreWrapper;
    }

    public String getChannel() {
        return this.valueOf;
    }

    public String getMediaSource() {
        return this.AFInAppEventType;
    }

    public Map<String, String> getUserParams() {
        return new HashMap(this.AFVersionDeclaration);
    }

    public LinkGenerator setBaseDeeplink(String str) {
        this.AFLogger$LogLevel = str;
        return this;
    }

    public LinkGenerator setBaseURL(String str, String str2, String str3) {
        if (str == null || str.length() <= 0) {
            this.AFInAppEventParameterName = String.format("https://%s/%s", String.format("%sapp.%s", AppsFlyerLib.getInstance().getHostPrefix(), AFb1tSDK.AFKeystoreWrapper().getHostName()), str3);
            return this;
        }
        if (str2 == null || str2.length() < 5) {
            str2 = "go.onelink.me";
        }
        this.AFInAppEventParameterName = String.format("https://%s/%s", str2, str);
        return this;
    }

    public LinkGenerator setBrandDomain(String str) {
        this.afWarnLog = str;
        return this;
    }

    public LinkGenerator setCampaign(String str) {
        this.AFKeystoreWrapper = str;
        return this;
    }

    public LinkGenerator setChannel(String str) {
        this.valueOf = str;
        return this;
    }

    public LinkGenerator setDeeplinkPath(String str) {
        this.afRDLog = str;
        return this;
    }

    public LinkGenerator setReferrerCustomerId(String str) {
        this.afErrorLog = str;
        return this;
    }

    public LinkGenerator setReferrerImageURL(String str) {
        this.afInfoLog = str;
        return this;
    }

    public LinkGenerator setReferrerName(String str) {
        this.AFLogger = str;
        return this;
    }

    public LinkGenerator setReferrerUID(String str) {
        this.afDebugLog = str;
        return this;
    }

    public void generateLink(Context context, ResponseListener responseListener) {
        String string = AppsFlyerProperties.getInstance().getString(AppsFlyerProperties.ONELINK_ID);
        String str = this.afWarnLog;
        Map<String, String> mapValues = values();
        if (AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.AF_WAITFOR_CUSTOMERID, false)) {
            AFLogger.afInfoLog("CustomerUserId not set, generate User Invite Link is disabled", true);
            return;
        }
        AFb1tSDK.AFKeystoreWrapper().AFInAppEventType(context);
        AFd1pSDK aFd1pSDKValues = AFb1tSDK.AFKeystoreWrapper().values();
        AFe1bSDK aFe1bSDK = new AFe1bSDK(aFd1pSDKValues, UUID.randomUUID(), string, mapValues, str, responseListener, this);
        AFe1jSDK aFe1jSDKAfWarnLog = aFd1pSDKValues.afWarnLog();
        aFe1jSDKAfWarnLog.AFInAppEventParameterName.execute(aFe1jSDKAfWarnLog.new AnonymousClass4(aFe1bSDK));
    }

    @Deprecated
    public void generateLink(Context context, final CreateOneLinkHttpTask.ResponseListener responseListener) {
        generateLink(context, new ResponseListener() { // from class: com.appsflyer.share.LinkGenerator.3
            @Override // com.appsflyer.share.LinkGenerator.ResponseListener
            public final void onResponse(String str) {
                responseListener.onResponse(str);
            }

            @Override // com.appsflyer.share.LinkGenerator.ResponseListener
            public final void onResponseError(String str) {
                responseListener.onResponseError(str);
            }
        });
    }
}
