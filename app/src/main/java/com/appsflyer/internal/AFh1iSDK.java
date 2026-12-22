package com.appsflyer.internal;

import android.content.Context;
import com.appsflyer.AFLogger;
import com.appsflyer.internal.AFh1mSDK;
import com.miui.referrer.api.GetAppsReferrerClient;
import com.miui.referrer.api.GetAppsReferrerDetails;
import com.miui.referrer.api.GetAppsReferrerStateListener;
import com.tapjoy.TapjoyConstants;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class AFh1iSDK extends AFh1qSDK {
    public AFh1iSDK(AFd1vSDK aFd1vSDK, Runnable runnable) {
        super(TapjoyConstants.TJC_STORE, "xiaomi", aFd1vSDK, runnable);
    }

    private boolean valueOf() {
        if (!AFKeystoreWrapper()) {
            return false;
        }
        try {
            Class.forName("com.miui.referrer.api.GetAppsReferrerClient");
            AFLogger.afDebugLog("Xiaomi Install Referrer is allowed");
            return true;
        } catch (ClassNotFoundException unused) {
            StringBuilder sb2 = new StringBuilder("Class ");
            sb2.append("com.miui.referrer.api.GetAppsReferrerClient");
            sb2.append(" not found");
            AFLogger.afRDLog(sb2.toString());
            return false;
        } catch (Throwable th2) {
            AFLogger.afErrorLog("An error occurred while trying to access GetAppsReferrerClient", th2);
            return false;
        }
    }

    @Override // com.appsflyer.internal.AFh1mSDK
    public final void valueOf(final Context context) {
        if (valueOf()) {
            this.afRDLog = System.currentTimeMillis();
            this.afDebugLog = AFh1mSDK.AFa1ySDK.STARTED;
            addObserver(new AFh1mSDK.AnonymousClass5());
            final GetAppsReferrerClient getAppsReferrerClientBuild = GetAppsReferrerClient.Companion.newBuilder(context).build();
            getAppsReferrerClientBuild.startConnection(new GetAppsReferrerStateListener() { // from class: com.appsflyer.internal.AFh1iSDK.5
                public final void onGetAppsReferrerSetupFinished(int i10) {
                    AFh1iSDK.this.AFKeystoreWrapper.put("api_ver", Long.valueOf(AFb1rSDK.AFKeystoreWrapper(context, "com.xiaomi.mipicks")));
                    AFh1iSDK.this.AFKeystoreWrapper.put("api_ver_name", AFb1rSDK.values(context, "com.xiaomi.mipicks"));
                    if (i10 == -1) {
                        AFLogger.afWarnLog("XiaomiInstallReferrer SERVICE_DISCONNECTED");
                        AFh1iSDK.this.AFKeystoreWrapper.put("response", "SERVICE_DISCONNECTED");
                    } else if (i10 == 0) {
                        AFh1iSDK aFh1iSDK = AFh1iSDK.this;
                        GetAppsReferrerClient getAppsReferrerClient = getAppsReferrerClientBuild;
                        aFh1iSDK.AFKeystoreWrapper.put("response", "OK");
                        try {
                            AFLogger.afDebugLog("XiaomiInstallReferrer connected");
                            if (getAppsReferrerClient.isReady()) {
                                GetAppsReferrerDetails installReferrer = getAppsReferrerClient.getInstallReferrer();
                                String installReferrer2 = installReferrer.getInstallReferrer();
                                if (installReferrer2 != null) {
                                    aFh1iSDK.AFKeystoreWrapper.put(TapjoyConstants.TJC_REFERRER, installReferrer2);
                                }
                                aFh1iSDK.AFKeystoreWrapper.put("click_ts", Long.valueOf(installReferrer.getReferrerClickTimestampSeconds()));
                                aFh1iSDK.AFKeystoreWrapper.put("install_begin_ts", Long.valueOf(installReferrer.getInstallBeginTimestampSeconds()));
                                HashMap map = new HashMap();
                                map.put("click_server_ts", Long.valueOf(installReferrer.getReferrerClickTimestampServerSeconds()));
                                map.put("install_begin_server_ts", Long.valueOf(installReferrer.getInstallBeginTimestampServerSeconds()));
                                map.put("install_version", installReferrer.getInstallVersion());
                                aFh1iSDK.AFKeystoreWrapper.put("xiaomi_custom", map);
                            } else {
                                AFLogger.afWarnLog("XiaomiReferrerClient: XiaomiInstallReferrer is not ready");
                            }
                        } catch (Throwable th2) {
                            StringBuilder sb2 = new StringBuilder("Failed to get Xiaomi install referrer: ");
                            sb2.append(th2.getMessage());
                            AFLogger.afWarnLog(sb2.toString());
                        }
                    } else if (i10 == 1) {
                        AFh1iSDK.this.AFKeystoreWrapper.put("response", "SERVICE_UNAVAILABLE");
                        AFLogger.afWarnLog("XiaomiInstallReferrer not supported");
                    } else if (i10 == 2) {
                        AFLogger.afWarnLog("XiaomiInstallReferrer FEATURE_NOT_SUPPORTED");
                        AFh1iSDK.this.AFKeystoreWrapper.put("response", "FEATURE_NOT_SUPPORTED");
                    } else if (i10 == 3) {
                        AFLogger.afWarnLog("XiaomiInstallReferrer DEVELOPER_ERROR");
                        AFh1iSDK.this.AFKeystoreWrapper.put("response", "DEVELOPER_ERROR");
                    } else if (i10 != 4) {
                        AFLogger.afWarnLog("responseCode not found.");
                    } else {
                        AFLogger.afWarnLog("XiaomiInstallReferrer DEVELOPER_ERROR");
                        AFh1iSDK.this.AFKeystoreWrapper.put("response", "PERMISSION_ERROR");
                    }
                    AFLogger.afDebugLog("Xiaomi Install Referrer collected locally");
                    AFh1iSDK.this.AFInAppEventParameterName();
                    getAppsReferrerClientBuild.endConnection();
                }

                public final void onGetAppsServiceDisconnected() {
                }
            });
        }
    }
}
